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

class RegistrasiFragment : Fragment() {

    private lateinit var etUsername: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnRegister: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_registrasi, container, false)

        etUsername = view.findViewById(R.id.etUsername)
        etEmail = view.findViewById(R.id.etEmail)
        etPassword = view.findViewById(R.id.etPassword)
        btnRegister = view.findViewById(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val name = etUsername.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                if (cekemail(email)) {
                    registerUser(name, email, password)
                } else {
                    etEmail.error = "Format email tidak valid"
                    Toast.makeText(context, "Format email tidak valid", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.buttonRegistrasi).setOnClickListener {
            findNavController().navigate(R.id.action_registrasiFragment_to_homeFragment)
        }
    }

    private fun cekemail(emailInput: String): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        return Regex(emailPattern).matches(emailInput)
    }

    private fun registerUser(name: String, email: String, pass: String) {
        RetrofitClient.instance.createUser(name, email, pass).enqueue(object : Callback<MsgResponse> {
            override fun onResponse(call: Call<MsgResponse>, response: Response<MsgResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(context, "Registrasi berhasil", Toast.LENGTH_SHORT).show()
                    findNavController().navigateUp()
                } else {
                    val errorMsg = "Registrasi gagal: ${response.code()} ${response.message()}"
                    Toast.makeText(context, errorMsg, Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<MsgResponse>, t: Throwable) {
                Toast.makeText(context, "Error Koneksi: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }
}
