package com.example.feature_courses.ui.main

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.core.ui.viewBinding
import com.example.data.remote.model.Course
import com.example.feature_courses.R
import com.example.feature_courses.databinding.FragmentMainBinding
import com.example.feature_courses.ui.adapter.courseAdapterDelegate
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainFragment : Fragment(R.layout.fragment_main) {

    private val binding by viewBinding(FragmentMainBinding::bind)
    private val viewModel: MainViewModel by viewModels()
    private val coursesAdapter = ListDelegationAdapter(
        courseAdapterDelegate { course ->
            viewModel.onFavoriteClicked(course)
        }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            adapter = coursesAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun setupListeners() {
        binding.sortButton.setOnClickListener {
            viewModel.sortCourses()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    handleUiState(state)
                }
            }
        }
    }

    private fun handleUiState(state: CoursesUiState) {
        binding.progressBar.isVisible = state is CoursesUiState.Loading
        binding.recyclerView.isVisible = state is CoursesUiState.Success
        binding.errorText.isVisible = state is CoursesUiState.Error

        when (state) {
            is CoursesUiState.Success -> {
                coursesAdapter.items = state.courses
                coursesAdapter.notifyDataSetChanged()
            }
            is CoursesUiState.Error -> {
                binding.errorText.text = state.message
            }
            is CoursesUiState.Loading -> {
            }
        }
    }
}