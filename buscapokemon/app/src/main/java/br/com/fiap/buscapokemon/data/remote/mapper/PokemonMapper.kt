package br.com.fiap.buscapokemon.data.remote.mapper

import br.com.fiap.buscapokemon.data.remote.model.PokemonResponse
import br.com.fiap.buscapokemon.domain.model.Pokemon

    fun PokemonResponse.toDomain() : Pokemon {
        return Pokemon(
            name = name,
            weight = weight,
            height = height,
            imagesUrl = listOf(
                sprites.frontDefault?: "",
                sprites.backDefault?: "",
                sprites.frontShiny?: "",
                sprites.backShiny?: "")
        )
    }
