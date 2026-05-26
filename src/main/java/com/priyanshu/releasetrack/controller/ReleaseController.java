package com.priyanshu.releasetrack.controller;

import com.priyanshu.releasetrack.dto.ReleaseRequest;
import com.priyanshu.releasetrack.dto.ReleaseResponse;
import com.priyanshu.releasetrack.service.ReleaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/releases")
@CrossOrigin(origins = "*")
public class ReleaseController {

    private final ReleaseService releaseService;

    @Autowired
    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    @PostMapping
    public ResponseEntity<ReleaseResponse> createRelease(@Valid @RequestBody ReleaseRequest request) {
        ReleaseResponse response = releaseService.createRelease(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ReleaseResponse>> getAllReleases() {
        List<ReleaseResponse> releases = releaseService.getAllReleases();
        return ResponseEntity.ok(releases);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReleaseResponse> getReleaseById(@PathVariable Long id) {
        ReleaseResponse response = releaseService.getReleaseById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReleaseResponse> updateRelease(@PathVariable Long id, @Valid @RequestBody ReleaseRequest request) {
        ReleaseResponse response = releaseService.updateRelease(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRelease(@PathVariable Long id) {
        releaseService.deleteRelease(id);
        return ResponseEntity.ok("Release deleted successfully with id: " + id);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ReleaseResponse>> searchReleasesByName(@RequestParam String name) {
        List<ReleaseResponse> releases = releaseService.searchReleasesByName(name);
        return ResponseEntity.ok(releases);
    }
}
