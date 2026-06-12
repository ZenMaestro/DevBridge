package com.devbridge.app.repository

import com.devbridge.app.network.ApiService
import com.devbridge.app.ui.screens.Project

class ProjectRepository(private val api: ApiService) {
    suspend fun getProjects(page: Int, size: Int): List<Project> {
        val dtos = try {
            api.getProjects(page, size)
        } catch (t: Throwable) {
            emptyList()
        }
        return dtos.map { dto -> Project(id = dto.id, title = dto.title, subtitle = dto.subtitle, imageUrl = dto.imageUrl) }
    }
}
