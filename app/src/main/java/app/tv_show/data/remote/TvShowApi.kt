package app.tv_show.data.remote

import app.tv_show.data.model.TvShowDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TvShowApi {


    @GET("search/shows")
    suspend fun searchShows(
        @Query("q")
        query: String
    ): List<TvShowDto>

}