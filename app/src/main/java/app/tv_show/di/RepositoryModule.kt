package app.tv_show.di

import app.tv_show.data.repo_impl.TvShowRepositoryImpl
import app.tv_show.domain.repo.TvShowRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTvShowRepository(
        impl: TvShowRepositoryImpl
    ): TvShowRepository
}