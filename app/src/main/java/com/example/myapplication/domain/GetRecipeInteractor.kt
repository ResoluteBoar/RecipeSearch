package com.example.myapplication.domain

import com.example.myapplication.data.RecipeRepository

class GetRecipeInteractor {
    private val RecipeRepository: RecipeRepository = RecipeRepository()

    suspend fun getNameOfRecipe(): String{
        return RecipeRepository.getRecipe().name
    }
}