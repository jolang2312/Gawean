package com.example.gawean

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gawean.databinding.AplicationlistBinding
import com.example.gawean.databinding.FragmentAplicationListBinding

class AplicationListFragment : Fragment() {

    private lateinit var binding : FragmentAplicationListBinding

    class ApplicationListCardViewHolder(val bind: AplicationlistBinding) :
        RecyclerView.ViewHolder(bind.root)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAplicationListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.aplicationListRv.layoutManager = LinearLayoutManager(context)
        binding.aplicationListRv.adapter = object : RecyclerView.Adapter<ApplicationListCardViewHolder>() {
            override fun onCreateViewHolder(
                parent: ViewGroup,
                viewType: Int
            ): ApplicationListCardViewHolder {
                return ApplicationListCardViewHolder(
                    AplicationlistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                )
            }

            override fun onBindViewHolder(holder: ApplicationListCardViewHolder, position: Int) {}

            override fun getItemCount(): Int = 5
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding
    }
}