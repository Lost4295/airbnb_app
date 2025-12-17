package com.example.projetairbnb.ui.viewModels

import androidx.lifecycle.ViewModel
import com.example.projetairbnb.MainActivity
import com.example.projetairbnb.service.ImageApi
import kotlinx.coroutines.runBlocking

class ImageViewModel(
    private val imageApi: ImageApi
) : ViewModel() {

    fun ifImageExists(path: String): Boolean {
        var imageExists = false
        if (MainActivity.hasNetwork) {
            runBlocking {
                imageExists = imageApi.ifImageExists(path).exists
            }
        }
        return imageExists
    }

    fun generateImages(): List<String> {
        val images = mutableListOf<String>()
        runBlocking {

            if ((1..2).random() == 1) {
                var v = (1..500).random()
                while (!ifImageExists("apartment_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("apartment_$v.jpg")
            } else {
                var v = (1..500).random()
                while (!ifImageExists("house_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("house_$v.jpg")
                while (!ifImageExists("garage_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("garage_$v.jpg")
            }
            for (j in 1..(1..3).random()) {
                var v = (1..500).random()
                while (!ifImageExists("bath_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("bath_$v.jpg")
            }
            for (j in 1..(1..5).random()) {
                var v = (1..500).random()
                while (!ifImageExists("bed_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("bed_$v.jpg")
            }
            for (j in 1..(1..3).random()) {
                var v = (1..500).random()
                while (!ifImageExists("din_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("din_$v.jpg")
            }
            for (j in 1..(1..2).random()) {
                var v = (1..500).random()
                while (!ifImageExists("kitchen_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("kitchen_$v.jpg")
            }
            for (j in 1..(1..2).random()) {
                var v = (1..500).random()
                while (!ifImageExists("living_$v.jpg")) {
                    v = (1..500).random()
                }
                images.add("living_$v.jpg")
            }
        }
        return images.shuffled()
    }

}
