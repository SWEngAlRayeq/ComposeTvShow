package app.tv_show.data.repo_impl

import app.tv_show.data.model.TvShowDto
import app.tv_show.data.remote.TvShowApi
import app.tv_show.domain.repo.TvShowRepository
import javax.inject.Inject

class TvShowRepositoryImpl @Inject constructor(
    private val tvShowApi: TvShowApi
) : TvShowRepository {
    override suspend fun searchShows(query: String): List<TvShowDto> {
        return tvShowApi.searchShows(query)
    }
}