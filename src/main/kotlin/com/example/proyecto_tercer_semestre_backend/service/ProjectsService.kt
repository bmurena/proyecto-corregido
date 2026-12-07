package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ProjectsService {
    @Autowired
    lateinit var projectRepository: ProjectRepository

    fun list(): List<Project> = projectRepository.findAll()

    fun get(id: Long): Project =
        projectRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "El proyecto con id $id no existe")
        }

    fun save(project: Project): Project {
        if (project.id != null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Para crear no envíes id; usa PUT para actualizar")
        }
        return projectRepository.save(project)
    }

    // PUT: reemplaza el registro completo
    fun update(project: Project): Project {
        val id = project.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        get(id)
        return projectRepository.save(project)
    }

    // PATCH: solo cambia los campos que vengan en el body
    fun updateData(project: Project): Project {
        val id = project.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        val existing = get(id)
        existing.apply {
            project.title?.let { title = it }
            project.estimate?.let { estimate = it }
            project.description?.let { description = it }
            project.estimatedTime?.let { estimatedTime = it }
            project.workLevel?.let { workLevel = it }
            project.typeWork?.let { typeWork = it }
        }
        return projectRepository.save(existing)
    }

    fun delete(id: Long) {
        get(id)
        projectRepository.deleteById(id)
    }
}
