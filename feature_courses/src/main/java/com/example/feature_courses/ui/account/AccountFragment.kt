package com.example.feature_courses.ui.account

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.core.ui.viewBinding
import com.example.feature_courses.R
import com.example.feature_courses.databinding.FragmentAccountBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AccountFragment : Fragment(R.layout.fragment_account) {
    private val binding by viewBinding(FragmentAccountBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }
}