package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class SkillsService {
    @Autowired
    lateinit var skillsRepository: SkillsRepository

    @Autowired
    lateinit var projectRepository: ProjectRepository

    private fun checkProject(idProject: Long?) {
        if (idProject == null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "idProject es obligatorio")
        }
        if (!projectRepository.existsById(idProject)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El proyecto con id $idProject no existe")
        }
    }

    fun list(): List<Skills> = skillsRepository.findAll()

    fun get(id: Long): Skills =
        skillsRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "La skill con id $id no existe")
        }

    fun save(skills: Skills): Skills {
        if (skills.id != null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Para crear no envíes id; usa PUT para actualizar")
        }
        checkProject(skills.idProject)
        return skillsRepository.save(skills)
    }

    fun update(skills: Skills): Skills {
        val id = skills.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        get(id)
        checkProject(skills.idProject)
        return skillsRepository.save(skills)
    }

    fun updateData(skills: Skills): Skills {
        val id = skills.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        val existing = get(id)
        skills.idProject?.let {
            checkProject(it)
            existing.idProject = it
        }
        skills.description?.let { existing.description = it }
        return skillsRepository.save(existing)
    }

    fun delete(id: Long) {
        get(id)
        skillsRepository.deleteById(id)
    }
}
