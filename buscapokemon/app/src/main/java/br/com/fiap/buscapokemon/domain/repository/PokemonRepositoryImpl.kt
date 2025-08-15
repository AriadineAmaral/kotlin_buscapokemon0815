package br.com.fiap.buscapokemon.domain.repository

import br.com.fiap.buscapokemon.data.remote.api.PokemonAPI
import br.com.fiap.buscapokemon.data.remote.mapper.toDomain
import br.com.fiap.buscapokemon.domain.model.Pokemon

class PokemonRepositoryImpl(
    private val pokemonAPI: PokemonAPI
): PokemonRepository {

    override suspend fun getPokemon(number: Int): Pokemon {
        val response = pokemonAPI.getPokemon(number)
        return response.toDomain()
    }
}