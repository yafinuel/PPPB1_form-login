package com.example.contactapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

//        Cek autentikasi user
//        Jika belum login arahkan user ke halaman login

//        Karena yang tau hanya prefManager, kita panggil
        prefManager = PrefManager.getInstance(this)
        cekLoginStatus()
        setContentView(binding.root)

        with(binding){
            btnLogout.setOnClickListener {
                prefManager.setLogginIn(false)
                cekLoginStatus()
            }

        }
    }

    fun cekLoginStatus(){
        //        fungsi apa yang digunakan untuk cek status login?
        var isLoggedIn = prefManager.isLoggedIn()
        if(!isLoggedIn){
            var intent = Intent(this@MainActivity, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}