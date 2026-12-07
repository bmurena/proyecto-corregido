package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.service.UsersService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class UsersController {
    @Autowired
    lateinit var usersService: UsersService

    @GetMapping
    fun list(): List<Users> = usersService.list()

    @GetMapping("/{id}")
    fun get(@PathVariable("id") id: Long): Users = usersService.get(id)

    @PostMapping
    fun save(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity.status(HttpStatus.CREATED).body(usersService.save(users))

    @PutMapping
    fun update(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity.ok(usersService.update(users))

    @PatchMapping
    fun updateData(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity.ok(usersService.updateData(users))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable("id") id: Long): ResponseEntity<Void> {
        usersService.delete(id)
        return ResponseEntity.noContent().build()
    }
}
