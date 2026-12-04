package com.example.gawean

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.gawean.databinding.ActivityMain2Binding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityMain2Binding
    private val apiUrl = "http://192.168.1.124:5000/api/register"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.main)

        binding.loginBtn.setOnClickListener {
            finish()
        }

        binding.registerBtn.setOnClickListener {
            val name = binding.fullnameTextBox.text.toString().trim()
            val email = binding.emailTextBox.text.toString().trim()
            val phone = binding.phonenumberTextBox.text.toString().trim()
            val pass = binding.passwordTextBox.text.toString().trim()
            val confirmPass = binding.confirmPasswordTextBox.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Isi data dengan lengkap", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            registerUser(name, email, phone, pass, confirmPass)
        }
    }

    private fun registerUser(name: String, email: String, phone: String, pass: String, confirmPass: String) {
        binding.registerBtn.isEnabled = false

        lifecycleScope.launch(Dispatchers.IO) {
            var isOk = false
            var errorMsg = ""

            var conn: HttpURLConnection? = null
            try {
                val url = URL(apiUrl)
                conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")
                conn.doOutput = true
                conn.connectTimeout = 5000
                conn.readTimeout = 5000

                val json = JSONObject()
                json.put("fullname", name)
                json.put("email", email)
                json.put("phoneNumber", phone)
                json.put("password", pass)
                json.put("confirmPassword", confirmPass)

                val os = conn.outputStream
                os.write(json.toString().toByteArray())
                os.flush()

                val code = conn.responseCode
                if (code == 200 || code == 201) {
                    isOk = true
                } else if (code == 409) {
                    errorMsg = "Email sudah terdaftar"
                } else {
                    errorMsg = "Gagal mendaftar ($code)"
                }
            } catch (e: Exception) {
                Log.e("Register", "Error: ${e.message}")
                errorMsg = "Gagal koneksi ke server"
            } finally {
                conn?.disconnect()
            }

            withContext(Dispatchers.Main) {
                binding.registerBtn.isEnabled = true
                if (isOk) {
                    Toast.makeText(this@MainActivity2, "Registrasi berhasil!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@MainActivity2, errorMsg, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}