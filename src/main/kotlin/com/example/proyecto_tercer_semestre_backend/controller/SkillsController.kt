package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.service.SkillsService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/skills")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class SkillsController {
    @Autowired
    lateinit var skillsService: SkillsService

    @GetMapping
    fun list(): List<Skills> = skillsService.list()

    @GetMapping("/{id}")
    fun get(@PathVariable("id") id: Long): Skills = skillsService.get(id)

    @PostMapping
    fun save(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity.status(HttpStatus.CREATED).body(skillsService.save(skills))

    @PutMapping
    fun update(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity.ok(skillsService.update(skills))

    @PatchMapping
    fun updateData(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity.ok(skillsService.updateData(skills))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable("id") id: Long): ResponseEntity<Void> {
        skillsService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
