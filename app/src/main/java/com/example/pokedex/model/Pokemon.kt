package com.example.pokedex.model

data class Pokemon (
   val name: String = "",
   val id: Int = 0,
   val types: List<String>,
   val weight: Int = 0,
   val height: Double = 0.0,
   val moves: List<String>,
   val description: String = "",
   val stats: List<Stats>
)