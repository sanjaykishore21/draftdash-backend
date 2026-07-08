package com.example.draftdash.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.draftdash.entity.Workspace;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.WorkspaceRepository;

@Service
public class WorkspaceService {

    @Autowired
    WorkspaceRepository workspaceRepository;

    public Workspace createWorkspace(Workspace workspace) {
        return workspaceRepository.save(workspace);
    }

    public List<Workspace> getAllWorkspaces() {
        return workspaceRepository.findAll();
    }

    public Workspace getWorkspaceById(Long id) {
        return workspaceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("WorkSpace not found with id: " + id));
    }

    public Workspace updateWorkspace(Long id, Workspace workspace) {

        workspace.setId(id);

        return workspaceRepository.save(workspace);
    }

    public void deleteWorkspace(Long id) {
        workspaceRepository.deleteById(id);
    }

}