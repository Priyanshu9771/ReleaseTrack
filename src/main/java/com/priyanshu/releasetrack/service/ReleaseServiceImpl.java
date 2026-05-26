package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.ReleaseRequest;
import com.priyanshu.releasetrack.dto.ReleaseResponse;
import com.priyanshu.releasetrack.entity.Release;
import com.priyanshu.releasetrack.exception.ResourceNotFoundException;
import com.priyanshu.releasetrack.repository.ReleaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReleaseServiceImpl implements ReleaseService {

    private final ReleaseRepository releaseRepository;

    @Autowired
    public ReleaseServiceImpl(ReleaseRepository releaseRepository) {
        this.releaseRepository = releaseRepository;
    }

    @Override
    public ReleaseResponse createRelease(ReleaseRequest request) {
        Release release = new Release();
        release.setReleaseName(request.getReleaseName());
        release.setVersion(request.getVersion());
        release.setDescription(request.getDescription());
        release.setStatus(request.getStatus());
        release.setCreatedDate(LocalDate.now());
        release.setTargetDate(request.getTargetDate());

        Release savedRelease = releaseRepository.save(release);
        return mapToResponse(savedRelease);
    }

    @Override
    public List<ReleaseResponse> getAllReleases() {
        return releaseRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReleaseResponse getReleaseById(Long id) {
        Release release = releaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Release not found with id: " + id));
        return mapToResponse(release);
    }

    @Override
    public ReleaseResponse updateRelease(Long id, ReleaseRequest request) {
        Release release = releaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Release not found with id: " + id));

        release.setReleaseName(request.getReleaseName());
        release.setVersion(request.getVersion());
        release.setDescription(request.getDescription());
        release.setStatus(request.getStatus());
        release.setTargetDate(request.getTargetDate());

        Release updatedRelease = releaseRepository.save(release);
        return mapToResponse(updatedRelease);
    }

    @Override
    public void deleteRelease(Long id) {
        Release release = releaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Release not found with id: " + id));
        releaseRepository.delete(release);
    }

    @Override
    public List<ReleaseResponse> searchReleasesByName(String name) {
        return releaseRepository.findByReleaseNameContainingIgnoreCase(name).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReleaseResponse mapToResponse(Release release) {
        return new ReleaseResponse(
                release.getId(),
                release.getReleaseName(),
                release.getVersion(),
                release.getDescription(),
                release.getStatus(),
                release.getCreatedDate(),
                release.getTargetDate()
        );
    }
}
