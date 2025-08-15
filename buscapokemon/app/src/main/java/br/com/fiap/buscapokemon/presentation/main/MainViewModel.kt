package br.com.fiap.buscapokemon.presentation.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.fiap.buscapokemon.data.remote.api.RetrofitClient
import br.com.fiap.buscapokemon.domain.model.Pokemon
import br.com.fiap.buscapokemon.domain.repository.PokemonRepositoryImpl
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository =
        PokemonRepositoryImpl(RetrofitClient.pokemonApi)
    // LiveData privado (mutável) - apenas ViewModel pode alterar
    private val _pokemon = MutableLiveData<Pokemon>()
    // LiveData público (imutável) - UI só pode observar
    val pokemon: LiveData<Pokemon> = _pokemon
    fun fetchPokemon(id: Int) {
        viewModelScope.launch {
            val pokemonsData = repository.getPokemon(id)
            _pokemon.value = pokemonsData
        }
    }
}