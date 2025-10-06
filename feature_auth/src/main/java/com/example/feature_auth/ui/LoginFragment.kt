package com.example.feature_auth.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.core.ui.viewBinding
import com.example.feature_auth.AuthNavigator
import com.example.feature_auth.R
import com.example.feature_auth.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LoginFragment : Fragment(R.layout.fragment_login) {

    private val binding by viewBinding(FragmentLoginBinding::bind)
    private val viewModel: LoginViewModel by viewModels()
    @Inject
    lateinit var navigator: AuthNavigator

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.etEmail.doOnTextChanged { text, _, _, _ ->
            viewModel.email.value = text.toString()
        }

        binding.etPassword.doOnTextChanged { text, _, _, _ ->
            viewModel.password.value = text.toString()
        }

        binding.btnLogin.setOnClickListener { viewModel.onLoginClicked() }
        binding.btnVk.setOnClickListener { viewModel.onVkClicked() }
        binding.btnOk.setOnClickListener { viewModel.onOkClicked() }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.isLoginButtonEnabled.collect { isEnabled ->
                        binding.btnLogin.isEnabled = isEnabled
                        binding.btnLogin.alpha = if (isEnabled) 1.0f else 0.5f
                    }
                }

                // Подписка на одноразовые события.
                launch {
                    viewModel.events.collect { event ->
                        when (event) {
                            is LoginEvent.NavigateToMain -> {
                                try {
                                    navigator.navigateToMain(findNavController())
                                } catch (e: Exception) {
                                    Toast.makeText(requireContext(), "Ошибка навигации: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                            }
                            is LoginEvent.OpenUrl -> {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(event.url))
                                startActivity(intent)
                            }
                        }
                    }
                }
            }
        }
    }
}