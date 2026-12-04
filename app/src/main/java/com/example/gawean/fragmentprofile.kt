package com.example.gawean

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.gawean.databinding.FragmentFragmentprofileBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class fragmentprofile : Fragment() {

   private lateinit var binding : FragmentFragmentprofileBinding

    private val apiUrl = "http://192.168.1.124:5000/api/me"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View { binding = FragmentFragmentprofileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getProfileData()
    }

    private fun getProfileData() {
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            var conn: HttpURLConnection? = null
            var name = "-"
            var email = "-"
            var phone = "-"
            var success = false

            try {
                val url = URL(apiUrl)
                conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                conn.connectTimeout = 4000
                conn.readTimeout = 4000

                if (conn.responseCode == 200) {
                    val result = conn.inputStream.bufferedReader().use { it.readText() }
                    val json = JSONObject(result)
                    val data = json.optJSONObject("data")
                    if (data != null) {
                        name = data.optString("fullname", "-")
                        email = data.optString("email", "-")
                        phone = data.optString("phoneNumber", "-")
                        success = true
                    }
                }
            } catch (e: Exception) {
                Log.e("Profile", "Error: ${e.message}")
            } finally {
                conn?.disconnect()
            }

            withContext(Dispatchers.Main) {
                if (binding != null && isAdded) {
                    if (success) {
                        binding.ProfileName.text = name
                        binding.ProfileEmail.text = email
                        binding.ProfilePhoneNumber.text = phone
                    } else {
                        Toast.makeText(context, "Gagal memuat profil", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding
    }
}