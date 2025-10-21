package com.example.contactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.contactapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegisterBinding.inflate(layoutInflater)

        prefManager = PrefManager.getInstance(this)
        setContentView(binding.root)

        with(binding){
            txtLogin.setOnClickListener {
                var intent = Intent(this@RegisterActivity, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }

//            handle proses register
            btnRegister.setOnClickListener {
//                ambil username dan password dari user
                var username = editUsername.text.toString()
                var password = editPassword.text.toString()
                var passwordConfirm = editPasswordConfirm.text.toString()

//                Validasi username dan password
//                Jika kosong dimunculkan toast
                if (username.isEmpty() || password.isEmpty() || passwordConfirm.isEmpty()) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "semua form harus diisi",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (password != passwordConfirm) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Password dan password konfirmasi tidak sama",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)

                    prefManager.setLogginIn(true)

                    cekLoginStatus()
                }
            }
        }

    }
    fun cekLoginStatus(){
        val isLoggedIn = prefManager.isLoggedIn()

        if (isLoggedIn){
            Toast.makeText(
                this@RegisterActivity,
                "register user berhasil",
                Toast.LENGTH_SHORT
                ).show()

            var intent = Intent(this@RegisterActivity, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}