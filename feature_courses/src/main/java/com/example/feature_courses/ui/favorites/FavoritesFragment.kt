package com.example.feature_courses.ui.favorites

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
import com.example.feature_courses.R
import com.example.feature_courses.databinding.FragmentFavoritesBinding
import com.example.feature_courses.ui.adapter.courseAdapterDelegate
import com.example.feature_courses.ui.main.CoursesUiState // Переиспользуем тот же UiState
import com.hannesdorfmann.adapterdelegates4.ListDelegationAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private val binding by viewBinding(FragmentFavoritesBinding::bind)
    private val viewModel: FavoritesViewModel by viewModels()

    private val favoritesAdapter = ListDelegationAdapter(
        courseAdapterDelegate { course ->
            viewModel.removeFromFavorites(course)
        }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.recyclerViewFavorites.apply {
            adapter = favoritesAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.favoriteCoursesState.collect { state ->
                    handleUiState(state)
                }
            }
        }
    }

    private fun handleUiState(state: CoursesUiState) {
        binding.progressBar.isVisible = state is CoursesUiState.Loading
        binding.recyclerViewFavorites.isVisible = state is CoursesUiState.Success
        binding.emptyText.isVisible = state is CoursesUiState.Success && state.courses.isEmpty()

        if (state is CoursesUiState.Success) {
            favoritesAdapter.items = state.courses
            favoritesAdapter.notifyDataSetChanged()
        }
    }
}