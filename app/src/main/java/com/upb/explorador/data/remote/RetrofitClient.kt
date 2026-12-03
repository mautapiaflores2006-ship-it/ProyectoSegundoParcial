package com.upb.explorador.data.remote

object RetrofitClient {
    private const val URL_CLIMA = "https://api.open-meteo.com/v1/"
    private const val URL_PERROS = "https://dog.ceo/api/"
    private const val URL_GATOS = "https://catfact.ninja/"

    val clima: ClimaService by lazy {
        FabricaRetrofit.crear(URL_CLIMA).create(ClimaService::class.java)
    }

    val perros: PerrosService by lazy {
        FabricaRetrofit.crear(URL_PERROS).create(PerrosService::class.java)
    }

    val gatos: GatosService by lazy {
        FabricaRetrofit.crear(URL_GATOS).create(GatosService::class.java)
    }
}
