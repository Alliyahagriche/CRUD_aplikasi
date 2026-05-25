package com.example.crud_data

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.crud_data.php.RetrofitClient
import com.example.crud_data.php.User
import com.example.crud_data.php.MsgResponse
import com.example.crud_data.ui.UserAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private lateinit var rvUser: RecyclerView

//    Private lateinit  var adapter: androidx.recyclerview.widget.ListAdapter
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        rvUser = view.findViewById(R.id.rvUser)
        fabAdd = view.findViewById(R.id.fabAdd)
        
        rvUser.layoutManager = LinearLayoutManager(context)
        rvUser.adapter = UserAdapter(emptyList())

        loadData()

        fabAdd.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_registrasiFragment)
        }

        return view
    }

    private fun loadData() {
        RetrofitClient.instance.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    val listUser = response.body() ?: emptyList()

                    // Pasang adapter dan isi lambda onDeleteClick
                    val adapter = UserAdapter(
                        list = listUser,
                        onEditClick = { user ->
                            // LIHAT DI LOGCAT: Apakah ID-nya muncul angkanya?
                            Log.d("CEK_KIRIM", "Mengirim ID: ${user.id}")

                            val bundle = Bundle().apply {
                                putInt("userId", user.id)
                                putString("userName", user.username)
                                putString("email", user.email)
                                putString("password", user.password)
                            }
                            findNavController().navigate(R.id.action_homeFragment_to_editFragment, bundle)
                        },
                        onDeleteClick = { user ->
                            showDeleteDialog(user)
                        }
                    )

                    // Hubungkan ke RecyclerView yang ada di layout HomeFragment
                    rvUser.adapter = adapter
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Log.e("API_ERROR", "Network failure: ${t.message}", t)
                Toast.makeText(context, "Error Koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun showDeleteDialog(user: User) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus User")
            .setMessage("Apakah Anda yakin ingin menghapus ${user.username}?")
            .setPositiveButton("Hapus") { _, _ ->
                deleteUser(user.id)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deleteUser(id: Int) {
        RetrofitClient.instance.deleteUser(id).enqueue(object : Callback<MsgResponse> {
            override fun onResponse(call: Call<MsgResponse>, response: Response<MsgResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(context, "User berhasil dihapus", Toast.LENGTH_SHORT).show()
                    // PENTING: Panggil loadData() lagi supaya list di layar langsung update
                    loadData()
                }
            }

            override fun onFailure(call: Call<MsgResponse>, t: Throwable) {
                Toast.makeText(context, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
