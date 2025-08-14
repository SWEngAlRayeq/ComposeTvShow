package app.tv_show.data.model


data class TvShowDto(
    val show: Show
)

data class Show(
    val id: Int,
    val name: String,
    val summary: String,
    val image: Image?,
)

data class Image(
    val medium: String?,
    val original: String?
)
