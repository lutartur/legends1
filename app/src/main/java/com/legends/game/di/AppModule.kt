package com.legends.game.di

import com.legends.game.data.repository.GameRepositoryImpl
import com.legends.game.data.repository.PlayerRepositoryImpl
import com.legends.game.data.repository.SettingsRepositoryImpl
import com.legends.game.domain.repository.GameRepository
import com.legends.game.domain.repository.PlayerRepository
import com.legends.game.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds @Singleton
    abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository

    @Binds @Singleton
    abstract fun bindPlayerRepository(impl: PlayerRepositoryImpl): PlayerRepository

    @Binds @Singleton
    abstract fun bindSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository
}
