package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.service.ProjectsService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/project")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class ProjectsController {
    @Autowired
    lateinit var projectsService: ProjectsService

    @GetMapping
    fun list(): List<Project> = projectsService.list()

    @GetMapping("/{id}")
    fun get(@PathVariable("id") id: Long): Project = projectsService.get(id)

    @PostMapping
    fun save(@RequestBody project: Project): ResponseEntity<Project> =
        ResponseEntity.status(HttpStatus.CREATED).body(projectsService.save(project))

    @PutMapping
    fun update(@RequestBody project: Project): ResponseEntity<Project> =
        ResponseEntity.ok(projectsService.update(project))

    @PatchMapping
    fun updateData(@RequestBody project: Project): ResponseEntity<Project> =
        ResponseEntity.ok(projectsService.updateData(project))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable("id") id: Long): ResponseEntity<Void> {
        projectsService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
