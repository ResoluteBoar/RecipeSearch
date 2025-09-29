package com.example.myapplication.data

import com.example.myapplication.data.model.Recipe

class RecipeRepository {
    suspend fun getRecipe(): Recipe = getRecipeMock()
}