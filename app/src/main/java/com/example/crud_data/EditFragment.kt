package com.example.crud_data

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.crud_data.php.RetrofitClient
import com.example.crud_data.php.MsgResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class EditFragment : Fragment() {

    private var userId: Int = -1
    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText

    private lateinit var etPassword: EditText
    private lateinit var btnUpdate: Button

    //override fun onCreate(savedInstanceState: Bundle?) {
    //    super.onCreate(savedInstanceState)
    //    arguments?.let {
    //        userId = it.getInt("userid",-1)
    //    }
    //}

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_edit, container, false)

        etUsername = view.findViewById(R.id.etUsername)
        etEmail = view.findViewById(R.id.etEmail)
        etPassword = view.findViewById(R.id.etPassword)
        btnUpdate = view.findViewById(R.id.btnUpdate)

        // Pre-fill data from arguments
        etUsername.setText(arguments?.getString("userName"))
        etEmail.setText(arguments?.getString("email"))
        etPassword.setText(arguments?.getString("password"))

        btnUpdate.setOnClickListener {
            val currentId = arguments?.getInt("userId") ?: -1

            val name = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (currentId == -1 || currentId == 0) {
                Toast.makeText(context, "Gagal bawa ID dari Home!", Toast.LENGTH_LONG).show()
                return@setOnClickListener // Hentikan proses jika ID ga ada
            }

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                updateUser(currentId, name, email, password) // Gunakan currentId
            } else {
                Toast.makeText(context, "Field tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.buttonEdit).setOnClickListener {
            findNavController().navigate(R.id.action_editFragment_to_homeFragment)
        }
    }

    private fun updateUser(id: Int, username: String, email: String, password: String) {
        android.util.Log.d("CEK_DATA", "Kirim ID: $id, User: $username, Email: $email")
        if (id == -1) {
            Toast.makeText(context, "ID User tidak valid (ID is -1)", Toast.LENGTH_SHORT).show()
            return
        }
        // ... rest of code

        RetrofitClient.instance.updateUser(id, username, email, password).enqueue(object : Callback<MsgResponse> {
            override fun onResponse(call: Call<MsgResponse>, response: Response<MsgResponse>) {
                val msgResponse = response.body()
                if (response.isSuccessful && msgResponse != null) {
                    if (msgResponse.status == "success" || msgResponse.status == "1") {
                        Toast.makeText(context, msgResponse.message ?: "User berhasil diupdate", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        Toast.makeText(context, "Gagal: ${msgResponse.message}", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "Gagal update user (Server Error)", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<MsgResponse>, t: Throwable) {
                Toast.makeText(context, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    companion object {
        @JvmStatic
        fun newInstance(id: Int, username: String, email: String, password: String) =
            EditFragment().apply {
                arguments = Bundle().apply {
                    putInt("userId", id)
                    putString("userName", username)
                    putString("email", email)
                    putString("password", password)
                }
            }
    }
}
