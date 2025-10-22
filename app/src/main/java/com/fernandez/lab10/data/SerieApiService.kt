package com.fernandez.lab10.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface SerieApiService {

    // Listar todas las series
    @GET("serie")
    suspend fun selectSeries(): ArrayList<SerieModel>

    // Obtener una serie por ID
    @GET("serie/{id}")
    suspend fun selectSerie(@Path("id") id: String): Response<SerieModel>

    // Insertar una nueva serie
    @Headers("Content-Type: application/json")
    @POST("serie")
    suspend fun insertSerie(@Body serie: SerieModel): Response<SerieModel>

    // Actualizar una serie existente
    @PUT("serie/{id}")
    suspend fun updateSerie(@Path("id") id: String, @Body serie: SerieModel): Response<SerieModel>

    // Eliminar una serie
    @DELETE("serie/{id}")
    suspend fun deleteSerie(@Path("id") id: String): Response<SerieModel>
}
