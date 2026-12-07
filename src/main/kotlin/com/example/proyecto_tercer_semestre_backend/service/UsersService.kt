package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UsersService {
    @Autowired
    lateinit var usersRepository: UsersRepository

    @Autowired
    lateinit var skillsRepository: SkillsRepository

    private fun checkSkill(idSkill: Long?) {
        if (idSkill == null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "idSkill es obligatorio")
        }
        if (!skillsRepository.existsById(idSkill)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "La skill con id $idSkill no existe")
        }
    }

    fun list(): List<Users> = usersRepository.findAll()

    fun get(id: Long): Users =
        usersRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "El usuario con id $id no existe")
        }

    fun save(users: Users): Users {
        if (users.id != null) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Para crear no envíes id; usa PUT para actualizar")
        }
        checkSkill(users.idSkill)
        return usersRepository.save(users)
    }

    fun update(users: Users): Users {
        val id = users.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        get(id)
        checkSkill(users.idSkill)
        return usersRepository.save(users)
    }

    fun updateData(users: Users): Users {
        val id = users.id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
        val existing = get(id)
        users.idSkill?.let {
            checkSkill(it)
            existing.idSkill = it
        }
        users.fullname?.let { existing.fullname = it }
        users.email?.let { existing.email = it }
        users.contact?.let { existing.contact = it }
        users.states?.let { existing.states = it }
        return usersRepository.save(existing)
    }

    fun delete(id: Long) {
        get(id)
        usersRepository.deleteById(id)
    }
}
