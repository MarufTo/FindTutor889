package com.example.findtutor.Activity

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.findtutor.R
import com.example.findtutor.ViewModel.SignUpViewModel
import com.example.findtutor.databinding.ActivitySignUpBinding

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding
    private val viewModel: SignUpViewModel by viewModels()

    private var isPasswordVisible = false
    private var isCPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Observe sign up result
        viewModel.signUpResult.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

            if (message == "Sign Up Successful") {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

        //Sign Up button
        binding.btnSignUp.setOnClickListener {
            val fullName = binding.etname.text.toString()
            val email = binding.etEmail.text.toString()
            val phone = binding.etPhone.text.toString()
            val password = binding.etPassword.text.toString()

            viewModel.signUp(fullName, email, phone, password)
        }

        //Sign In text click → go to LoginActivity
        binding.tvSignUp.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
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

        //Confirm Password show/hide
        binding.ivShowCPassword.setOnClickListener {
            isCPasswordVisible = !isCPasswordVisible
            if (isCPasswordVisible) {
                binding.etCPassword.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.ivShowCPassword.setImageResource(R.drawable.ic_pass_show)
            } else {
                binding.etCPassword.transformationMethod =
                    PasswordTransformationMethod.getInstance()
                binding.ivShowCPassword.setImageResource(R.drawable.ic_pass_hidden)
            }
            binding.etCPassword.setSelection(binding.etCPassword.text.length)
        }
    }
}
