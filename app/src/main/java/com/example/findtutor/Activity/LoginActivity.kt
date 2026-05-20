package com.example.findtutor.Activity

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Class.TempClass
import com.example.findtutor.R
import com.example.findtutor.MainActivity
import com.example.findtutor.ViewModel.LoginViewModel
import com.example.findtutor.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        TempClass(this).setFirstTimeData()

        //Already logged in check
        if (PrefManager.isLoggedIn(this)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        //Observe login result
        viewModel.loginResult.observe(this) { result ->
            Toast.makeText(this, result, Toast.LENGTH_SHORT).show()
            if (result == "Login Successful") {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        //Sign In button
        binding.btnSignIn.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            viewModel.login(email, password)
        }

        //Sign up link
        binding.tvSignUp.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }

        //Password show/hide
        binding.ivShowPassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                binding.etPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.ivShowPassword.setImageResource(R.drawable.ic_pass_show)
            } else {
                binding.etPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
                binding.ivShowPassword.setImageResource(R.drawable.ic_pass_hidden)
            }
            binding.etPassword.setSelection(binding.etPassword.text.length)
        }
    }





}
