package com.workify.projectservice.weeb;

import com.workify.projectservice.domains.Project;
import com.workify.projectservice.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    // CREATE
    @PostMapping
    public Project create(@RequestBody Project project) {
        return projectService.create(project);
    }

    // READ ALL
    @GetMapping
    public List<Project> getAll() {
        return projectService.getAll();
    }

  /*  // READ BY CLIENT
    @GetMapping("/client/{clientId}")
    public List<Project> getByClient(@PathVariable Long clientId) {
        return projectService.getByClient(clientId);
    }
*/
    // READ ONE
    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) {
        return projectService.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Project update(@PathVariable Long id, @RequestBody Project project) {
        return projectService.update(id, project);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        projectService.delete(id);
        return "Project deleted successfully";
    }
}
