package br.com.fiap.buscapokemon.presentation.main

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.fiap.buscapokemon.R
import br.com.fiap.buscapokemon.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    private lateinit var mainAdapter: MainAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mainAdapter = MainAdapter()
        binding.rvSprites.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvSprites.adapter = mainAdapter
        registerObservers()
        binding.btnSearch.setOnClickListener {
            val id = binding.etPokemonId.text.toString().toIntOrNull()

            if (id != null) {
                viewModel.fetchPokemon(id)

            }

        }
    }

    private fun registerObservers() {
        viewModel.pokemon.observe(this) {pokemon ->
            binding.tvPokemonDetails.text = pokemon.name.replaceFirstChar { it.uppercase() }
            binding.tvPokemonNumber.text = binding.etPokemonId.text.toString().padStart(3, '0')
            mainAdapter.submitList(pokemon.imagesUrl)

        }
    }
}