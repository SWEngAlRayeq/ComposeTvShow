package app.tv_show.domain.repo

import app.tv_show.data.model.TvShowDto

interface TvShowRepository {

    suspend fun searchShows(query: String): List<TvShowDto>

}