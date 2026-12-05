package dev.archfoundry.marsphotosapp.data

import dev.archfoundry.marsphotosapp.network.MarsApiService
import dev.archfoundry.marsphotosapp.network.MarsPhoto

interface MarsPhotoRepository {
    suspend fun gerMarsPhotos(): List<MarsPhoto>
}
class NetworkMarsPhotosRepository(private val marsApiService: MarsApiService): MarsPhotoRepository{
    override suspend fun gerMarsPhotos(): List<MarsPhoto> {
        return marsApiService.getPhotos()
    }

}