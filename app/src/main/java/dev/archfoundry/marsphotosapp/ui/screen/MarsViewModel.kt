package dev.archfoundry.marsphotosapp.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.archfoundry.marsphotosapp.MarsPhotosApplication
import dev.archfoundry.marsphotosapp.data.MarsPhotoRepository
import dev.archfoundry.marsphotosapp.data.NetworkMarsPhotosRepository

import dev.archfoundry.marsphotosapp.network.MarsPhoto
import kotlinx.coroutines.launch
import java.io.IOException


class MarsViewModel(private val marsPhotoRepository: MarsPhotoRepository) : ViewModel()  {
    var marsUiState: MarsUiState by mutableStateOf(MarsUiState.Loading)
        private set

    init {
        getMarsPhotos()
    }
    fun getMarsPhotos(){
        viewModelScope.launch {
            try {
                val result : List<MarsPhoto> = marsPhotoRepository.gerMarsPhotos()

                marsUiState= MarsUiState.Succes(result)
            }catch (e: IOException){
                marsUiState= MarsUiState.Error
            }

        }
    }

    fun retryAction(){
        marsUiState= MarsUiState.Loading
        getMarsPhotos()
    }

    companion object{
        val Factory: ViewModelProvider.Factory= viewModelFactory {
            initializer {
                val application=(this[APPLICATION_KEY] as MarsPhotosApplication)
                val marsPhotoRepository = application.container.marsPhotoRepository
                MarsViewModel(marsPhotoRepository)
            }
        }
    }
}

sealed interface MarsUiState{
    data class Succes(val photosList: List<MarsPhoto>) : MarsUiState
    object Error: MarsUiState
    object Loading: MarsUiState
}