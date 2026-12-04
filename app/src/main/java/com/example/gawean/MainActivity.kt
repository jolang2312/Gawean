package com.example.gawean

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.gawean.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val apiUrl = "http://192.168.1.124:5000/api/Auth"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.main)

        binding.registerBtr.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

        binding.loginBtn.setOnClickListener {
            val email = binding.emailTextBox.text.toString().trim()
            val password = binding.passwordTextBox.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Email dan password tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            loginUser(email, password)
        }
    }

    private fun loginUser(email: String, pass: String) {
        binding.loginBtn.isEnabled = false
        binding.loginBtn.text = "Loading..."

        lifecycleScope.launch(Dispatchers.IO) {
            var success = false
            var msg = ""

            var conn: HttpURLConnection? = null
            try {
                val url = URL(apiUrl)
                conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")
                conn.doOutput = true
                conn.connectTimeout = 5000
                conn.readTimeout = 5000

                val body = JSONObject()
                body.put("email", email)
                body.put("password", pass)

                val os = conn.outputStream
                os.write(body.toString().toByteArray())
                os.flush()

                val responseCode = conn.responseCode
                Log.d("Login", "Response Code: $responseCode")

                if (responseCode in 200..299) {
                    success = true
                } else if (responseCode == 401) {
                    msg = "Email atau password salah"
                } else {
                    msg = "Gagal login ($responseCode)"
                }
            } catch (e: Exception) {
                Log.e("Login", "Error: ${e.message}")
                msg = "Gagal koneksi ke server"
            } finally {
                conn?.disconnect()
            }

            withContext(Dispatchers.Main) {
                binding.loginBtn.isEnabled = true
                binding.loginBtn.text = "Login"

                if (success) {
                    Toast.makeText(this@MainActivity, "Login berhasil!", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@MainActivity, MainActivity3::class.java)
                    intent.putExtra("USER_EMAIL", email)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@MainActivity, msg, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}