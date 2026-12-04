package com.example.gawean

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gawean.databinding.ActivityJobDetailBinding

class  JobDetail : AppCompatActivity() {

    private lateinit var binding: ActivityJobDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJobDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val jobTitle = intent.getStringExtra("JOB_TITLE") ?: "Front End Developer"
        val jobCompany = intent.getStringExtra("JOB_COMPANY") ?: "PT. XYZ"
        val jobLocation = intent.getStringExtra("JOB_LOCATION") ?: "Onsite (Jakarta Selatan)"
        val jobRequirement = intent.getStringExtra("JOB_REQUIREMENT") ?: "Min. 3-4 years of experience"


        binding.lblJobTitle.text = jobTitle
        binding.lblJobCompany.text = jobCompany
        binding.lblJobType.text = jobLocation
        binding.lblJobRequirement.text = jobRequirement


        binding.btnBack.setOnClickListener {
            finish()
        }


        binding.btnApply.setOnClickListener {
            Toast.makeText(this, "Berhasil melamar pekerjaan $jobTitle!", Toast.LENGTH_SHORT).show()
            finish()
        }


        binding.btnSave.setOnClickListener {
            Toast.makeText(this, "Pekerjaan berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }


        binding.btnShare.setOnClickListener {
            Toast.makeText(this, "Membagikan lowongan pekerjaan...", Toast.LENGTH_SHORT).show()
        }
    }
}