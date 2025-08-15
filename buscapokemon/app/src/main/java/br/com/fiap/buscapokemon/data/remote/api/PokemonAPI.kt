package br.com.fiap.buscapokemon.data.remote.api

import br.com.fiap.buscapokemon.data.remote.model.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonAPI {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") id: Int): PokemonResponse
}