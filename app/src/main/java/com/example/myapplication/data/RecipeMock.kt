package com.example.myapplication.data

import com.example.myapplication.data.model.Recipe

fun getRecipeMock(): Recipe = Recipe(
    name = "Рататуй",
    description = "Французское блюдо",
    id = 1,
    ingredients = "Баклажаны, Томаты, Морковь"
)