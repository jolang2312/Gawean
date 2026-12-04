package com.example.gawean

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gawean.databinding.FragmentExploreBinding
import com.example.gawean.databinding.JobcardBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class explore : Fragment() {

   private lateinit var binding : FragmentExploreBinding

    private var searchJob: Job? = null
    private val apiUrl = "http://192.168.1.124:5000/api/jobs"

    class JobViewHolder(val binding: JobcardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        getJobList(null, getSelectedFilter())

        binding.textSearch.doAfterTextChanged { text ->
            searchJob?.cancel()
            searchJob = viewLifecycleOwner.lifecycleScope.launch {
                delay(300)
                getJobList(text?.toString(), getSelectedFilter())
            }
        }

        binding.chipGroup.setOnCheckedStateChangeListener { _, _ ->
            val search = binding.textSearch.text.toString()
            getJobList(search, getSelectedFilter())
        }
    }

    private fun getSelectedFilter(): String? {
        return when (binding.chipGroup.checkedChipId) {
            binding.chipOnsite.id -> "Onsite"
            binding.chipRemote.id -> "Remote"
            else -> null
        }
    }

    private fun getJobList(search: String?, location: String?) {
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val sText = search?.trim() ?: ""
            val lText = location ?: ""

            val encSearch = URLEncoder.encode(sText, "UTF-8")
            val encLoc = URLEncoder.encode(lText, "UTF-8")

            val fullUrl = "$apiUrl?search=$encSearch&location=$encLoc"

            var conn: HttpURLConnection? = null
            var dataArray = JSONArray()
            var success = false

            try {
                val url = URL(fullUrl)
                conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                conn.connectTimeout = 3000
                conn.readTimeout = 3000

                if (conn.responseCode == 200) {
                    val stream = conn.inputStream.bufferedReader().use { it.readText() }
                    val json = JSONObject(stream)
                    dataArray = json.optJSONArray("data") ?: JSONArray()
                    success = true
                }
            } catch (e: Exception) {
                Log.e("Explore", "Error fetch job: ${e.message}")
            } finally {
                conn?.disconnect()
            }

            withContext(Dispatchers.Main) {
                if (binding != null && isAdded) {
                    if (success) {
                        displayJobs(dataArray)
                    } else {
                        Toast.makeText(context, "Gagal memuat data pekerjaan", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun displayJobs(jsonArray: JSONArray) {
        binding.rcvJobCard.layoutManager = LinearLayoutManager(context)
        binding.rcvJobCard.adapter = object : RecyclerView.Adapter<JobViewHolder>() {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JobViewHolder {
                val itemBind = JobcardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return JobViewHolder(itemBind)
            }

            override fun onBindViewHolder(holder: JobViewHolder, position: Int) {
                val item = jsonArray.optJSONObject(position) ?: return
                val jobTitle = item.optString("name", "Lowongan Kerja")
                val companyObj = item.optJSONObject("company")
                val companyName = companyObj?.optString("name", "PT. Perusahaan") ?: "PT. Perusahaan"
                val locType = item.optString("locationType", "Onsite")
                val locRegion = item.optString("locationRegion", "Jakarta")
                val experience = item.optString("yearOfExperience", "1+")

                holder.binding.lblJobTitle.text = jobTitle
                holder.binding.lblJobCompany.text = companyName
                holder.binding.lblJobType.text = "$locType ($locRegion)"
                holder.binding.lblJobRequirement.text = "Pengalaman min. $experience tahun"

                holder.binding.btnApply.setOnClickListener {
                    val intent = Intent(holder.itemView.context, JobDetail::class.java).apply {
                        putExtra("JOB_TITLE", jobTitle)
                        putExtra("JOB_COMPANY", companyName)
                        putExtra("JOB_LOCATION", "$locType ($locRegion)")
                        putExtra("JOB_REQUIREMENT", "Pengalaman min. $experience tahun")
                    }
                    holder.itemView.context.startActivity(intent)
                }

                holder.binding.btnBookmark.clearOnCheckedChangeListeners()
                holder.binding.btnBookmark.addOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) {
                        Toast.makeText(context, "Pekerjaan disimpan", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Pekerjaan dihapus", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            override fun getItemCount(): Int = jsonArray.length()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
       binding
    }
}