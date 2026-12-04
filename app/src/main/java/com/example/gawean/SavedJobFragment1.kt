package com.example.gawean

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gawean.databinding.FragmentSavedJob1Binding
import com.example.gawean.databinding.JobcardBinding

class SavedJobFragment1 : Fragment() {

   private lateinit var binding : FragmentSavedJob1Binding

    class SavedJobCardViewHolder(val bind: JobcardBinding) : RecyclerView.ViewHolder(bind.root)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSavedJob1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.savedJobRv.layoutManager = LinearLayoutManager(context)
        binding.savedJobRv.adapter = object : RecyclerView.Adapter<SavedJobCardViewHolder>() {
            override fun onCreateViewHolder(
                parent: ViewGroup,
                viewType: Int
            ): SavedJobCardViewHolder {
                return SavedJobCardViewHolder(
                    JobcardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                )
            }

            override fun onBindViewHolder(holder: SavedJobCardViewHolder, position: Int) {
                holder.bind.btnApply.setOnClickListener {
                    val intent = Intent(holder.itemView.context, JobDetail::class.java).apply {
                        putExtra("JOB_TITLE", holder.bind.lblJobTitle.text.toString())
                        putExtra("JOB_COMPANY", holder.bind.lblJobCompany.text.toString())
                        putExtra("JOB_LOCATION", holder.bind.lblJobType.text.toString())
                        putExtra("JOB_REQUIREMENT", holder.bind.lblJobRequirement.text.toString())
                    }
                    holder.itemView.context.startActivity(intent)
                }
            }

            override fun getItemCount(): Int = 5
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
       binding
    }
}