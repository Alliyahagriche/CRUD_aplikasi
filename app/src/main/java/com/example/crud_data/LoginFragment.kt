package com.example.crud_data

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.lifecycle.findViewTreeViewModelStoreOwner
import androidx.lifecycle.setViewTreeViewModelStoreOwner
import androidx.savedstate.findViewTreeSavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.crud_data.php.RetrofitClient
import com.example.crud_data.php.User
import com.example.crud_data.ui.LoginScreen
import com.example.crud_data.ui.theme.CRUD_dataTheme
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            // Set the ViewCompositionStrategy to DisposeOnViewTreeLifecycleDestroyed
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)

            // Ensure the ViewTree owners are set. This is a common fix for "ViewTreeLifecycleOwner not found"
            // especially when returning a ComposeView directly from onCreateView.
            if (findViewTreeLifecycleOwner() == null) {
                setViewTreeLifecycleOwner(viewLifecycleOwner)
            }
            if (findViewTreeViewModelStoreOwner() == null) {
                setViewTreeViewModelStoreOwner(this@LoginFragment)
            }
            if (findViewTreeSavedStateRegistryOwner() == null) {
                setViewTreeSavedStateRegistryOwner(this@LoginFragment)
            }

            setContent {
                CRUD_dataTheme {
                    LoginScreen(onLoginClick = { email, password ->
                        performLogin(email, password)
                    })
                }
            }
        }
    }

    private fun performLogin(email: String, password: String) {
        RetrofitClient.instance.login(email, password).enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful && response.body() != null && response.body()!!.isNotEmpty()) {
                    val user = response.body()!![0]
                    Toast.makeText(context, "Login Berhasil: ${user.username}", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
                } else {
                    val errorMsg = if (response.code() == 404) "Email atau Password Salah" else "Login Gagal: ${response.code()}"
                    Toast.makeText(context, errorMsg, Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                Toast.makeText(context, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}