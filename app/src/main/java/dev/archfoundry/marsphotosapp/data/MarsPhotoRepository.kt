package dev.archfoundry.marsphotosapp.data

import dev.archfoundry.marsphotosapp.network.MarsApi
import dev.archfoundry.marsphotosapp.network.MarsPhoto

interface MarsPhotoRepository {
    suspend fun gerMarsPhotos(): List<MarsPhoto>
}
class NetworkMarsPhotosRepository : MarsPhotoRepository{
    override suspend fun gerMarsPhotos(): List<MarsPhoto> {
        return MarsApi.retrofitService.getPhotos()
    }

}