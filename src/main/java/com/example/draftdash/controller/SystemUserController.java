
package com.example.draftdash.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

import com.example.draftdash.dto.request.SystemUserRequestDTO;
import com.example.draftdash.dto.response.SystemUserResponseDTO;
import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.service.SystemUserService;

import jakarta.validation.Valid;

@RestController
@PreAuthorize("hasRole('PROJECT_DIRECTOR')")
class SystemUserController {
    
    @Autowired
    SystemUserService service;

    @PostMapping("/createuser")
    public SystemUserResponseDTO createUser(
        @Valid @RequestBody SystemUserRequestDTO dto) {

    return service.createUser(dto);
}

    @GetMapping("/getalluser")
    public List<SystemUser> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/getuserbyid/{id}")
    public SystemUser getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/updateuser/{id}")
    public SystemUser updateUser(
            @PathVariable Long id,
            @RequestBody SystemUser user) {

        return service.updateUser(id, user);
    }

    @DeleteMapping("/removeuser/{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

}
