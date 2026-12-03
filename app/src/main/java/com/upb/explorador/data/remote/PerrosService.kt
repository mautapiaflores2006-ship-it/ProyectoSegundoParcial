package com.upb.explorador.data.remote

import retrofit2.http.GET

interface PerrosService {
    @GET("breeds/list/all")
    suspend fun obtenerRazas(): RazasResponse
}
