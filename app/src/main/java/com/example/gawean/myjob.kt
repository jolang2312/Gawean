package com.example.gawean

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.gawean.databinding.FragmentMyjobBinding
import com.google.android.material.tabs.TabLayout

class myjob : Fragment() {

    private lateinit var binding: FragmentMyjobBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View { binding = FragmentMyjobBinding.inflate(inflater, container, false)


        childFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, SavedJobFragment1())
            .commit()

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(p0: TabLayout.Tab?) {
                val fragment: Fragment = when (p0?.position) {
                    0 -> SavedJobFragment1()
                    1 -> AplicationListFragment()

                    else -> SavedJobFragment1()
                }

                childFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .commit()
            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {}
            override fun onTabReselected(p0: TabLayout.Tab?) {}
        })

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding
    }
}