package br.com.fiap.buscapokemon.domain.repository

import br.com.fiap.buscapokemon.domain.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemon(number: Int): Pokemon
}