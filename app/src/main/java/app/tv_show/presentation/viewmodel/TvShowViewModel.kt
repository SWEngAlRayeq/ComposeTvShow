package app.tv_show.presentation.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.tv_show.data.model.TvShowDto
import app.tv_show.domain.usecase.SearchTvShowsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TvShowViewModel @Inject constructor(
    private val searchTvShowsUseCase: SearchTvShowsUseCase
) : ViewModel() {

    private val _shows = MutableStateFlow<List<TvShowDto>>(emptyList())
    val shows: StateFlow<List<TvShowDto>> = _shows

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun search(query: String) {
        if (query.isBlank()) return
        viewModelScope.launch {
            _loading.value = true
            try {
                _shows.value = searchTvShowsUseCase(query)
            } catch (e: Exception) {
                e.printStackTrace()
            }
            _loading.value = false
        }
    }

}