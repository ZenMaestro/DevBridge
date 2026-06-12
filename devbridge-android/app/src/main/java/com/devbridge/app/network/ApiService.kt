package com.devbridge.app.network

import retrofit2.http.GET
import retrofit2.http.Query

data class ProjectDto(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageUrl: String?,
    val teamSize: Int? = null,
    val funding: String? = null,
    val downloads: String? = null
)

interface ApiService {
    @GET("/projects")
    suspend fun getProjects(@Query("page") page: Int, @Query("size") size: Int): List<ProjectDto>
}
