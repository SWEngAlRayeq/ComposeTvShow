package app.tv_show.domain.usecase

import app.tv_show.domain.repo.TvShowRepository
import javax.inject.Inject

class SearchTvShowsUseCase @Inject constructor(
    private val tvShowRepository: TvShowRepository
) {
    suspend operator fun invoke(query: String) = tvShowRepository.searchShows(query)
}