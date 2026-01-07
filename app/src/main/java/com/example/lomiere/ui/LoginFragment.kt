package com.example.lomiere.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.lomiere.R
import com.example.lomiere.data.UserPreferences
import com.example.lomiere.databinding.FragmentLoginBinding
import kotlinx.coroutines.launch

class LoginFragment : Fragment(R.layout.fragment_login) {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)
        val userPrefs = UserPreferences(requireContext())

        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            if (user == "admin" && pass == "1234") {
                // 1. Save the status in the background (silent)
                viewLifecycleOwner.lifecycleScope.launch {
                    userPrefs.saveLoginStatus(true)
                }

                // 2. IMMEDIATE JUMP (This bypasses the loop)
                // This 'popUpTo' is the most important part.
                // It deletes the Login screen from the phone's memory.
                val navOptions = NavOptions.Builder()
                    .setPopUpTo(R.id.loginFragment, true)
                    .build()

                try {
                    findNavController().navigate(
                        R.id.action_loginFragment_to_movieListFragment,
                        null,
                        navOptions
                    )
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Nav Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(requireContext(), "Wrong Admin/Password", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}