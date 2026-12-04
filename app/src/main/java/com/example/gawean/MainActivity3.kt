package com.example.gawean

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.gawean.databinding.ActivityMain3Binding
import com.google.android.material.tabs.TabLayout

class MainActivity3 : AppCompatActivity() {

    private lateinit var binding: ActivityMain3Binding
    private val fragmentList = mutableListOf<Fragment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        fragmentList.add(explore())
        fragmentList.add(myjob())
        fragmentList.add(fragmentprofile())

        val transaction = supportFragmentManager.beginTransaction()
        transaction.add(R.id.fcvContainer, fragmentList[0])
        transaction.add(R.id.fcvContainer, fragmentList[1])
        transaction.add(R.id.fcvContainer, fragmentList[2])
        transaction.hide(fragmentList[1])
        transaction.hide(fragmentList[2])
        transaction.commit()

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val position = tab?.position ?: 0
                val ft = supportFragmentManager.beginTransaction()
                for (i in fragmentList.indices) {
                    if (i == position) {
                        ft.show(fragmentList[i])
                    } else {
                        ft.hide(fragmentList[i])
                    }
                }
                ft.commit()
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }
}