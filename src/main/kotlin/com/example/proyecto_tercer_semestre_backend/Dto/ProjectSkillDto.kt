package com.example.proyecto_tercer_semestre_backend.Dto

import java.math.BigDecimal
import java.util.Date
data class ProjectDTO(
    val id: Long?,
    val title: String?,
    val estimate: BigDecimal?,
    val description: String?,
    val estimatedTime: Date?,
    val workLevel: String?,
    val typeWork: String?,
    val skills:List<SkillDTO>,
)
data class SkillDTO(
    val id: Long?,
    val idProject: Long?,
    val description: String?,
    val  users: List<UsersDTO>
)
data class UsersDTO(
    val id:Long?,
    val fullname:String?,
    val email:String?,
    val contact: String?,
    val states: String?,
    val idSkill: Long?,
)