package com.example.saturnus_riska.Home.pertemuan_14

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class FourteenthTabsAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    // Menentukan jumlah total tab (3 tab)
    override fun getItemCount(): Int {
        return 3
    }

    // Menghubungkan urutan tab (0, 1, 2) ke masing-masing Fragment
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> TabCaptureFragment()
            1 -> TabScanFragment()
            2 -> TabQrcodeFragment()
            else -> TabCaptureFragment()
        }
    }
}