package com.example.contactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        prefManager = PrefManager.getInstance(this)
        setContentView(binding.root)

        with(binding){
            txtRegister.setOnClickListener {
                var intent = Intent(this@LoginActivity, RegisterActivity::class.java)
                startActivity(intent)
                finish()
            }
//            Handle login user
            btnLogin.setOnClickListener {
//                ambil username dan password dari user
                var usernameInput = editUsername.text.toString()
                var passwordInput = editPassword.text.toString()
                var username = prefManager.getUsername()
                var password = prefManager.getPassword()

//                Cek kalau empy toast error
                if(usernameInput.isEmpty() || passwordInput.isEmpty()){
                    Toast.makeText(
                        this@LoginActivity,
                        "semua form harus diisi",
                        Toast.LENGTH_SHORT
                    ).show()

                } else if (username == usernameInput && passwordInput == password){
                    prefManager.setLogginIn(true)

                    var intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}