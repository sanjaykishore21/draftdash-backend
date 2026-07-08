package com.example.draftdash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.draftdash.entity.Workspace;
import com.example.draftdash.service.WorkspaceService;

import jakarta.validation.Valid;

@RestController
public class WorkspaceController {

    @Autowired
     WorkspaceService workspaceService;


    @PostMapping("/createworkspace")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public Workspace createWorkspace(@Valid @RequestBody Workspace workspace) {

        System.out.println("Controller Hit");

        return workspaceService.createWorkspace(workspace);
    }

    @GetMapping("/getallworkspace")
    public List<Workspace> getAllWorkspaces() {
        return workspaceService.getAllWorkspaces();
    }

    @GetMapping("/getworkspacebyid/{id}")
    public Workspace getWorkspaceById(@PathVariable Long id) {
        return workspaceService.getWorkspaceById(id);
    }

    @PutMapping("/updateworkspace/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public Workspace updateWorkspace(
            @PathVariable Long id,
            @RequestBody Workspace workspace) {

        return workspaceService.updateWorkspace(id, workspace);
    }

    @DeleteMapping("/deleteworkspace/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public String deleteWorkspace(@PathVariable Long id) {
        workspaceService.deleteWorkspace(id);
        return "Workspace deleted successfully";
    }
    
}
