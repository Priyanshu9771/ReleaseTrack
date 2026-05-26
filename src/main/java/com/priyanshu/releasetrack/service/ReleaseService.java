package com.priyanshu.releasetrack.service;

import com.priyanshu.releasetrack.dto.ReleaseRequest;
import com.priyanshu.releasetrack.dto.ReleaseResponse;

import java.util.List;

public interface ReleaseService {
    ReleaseResponse createRelease(ReleaseRequest request);
    List<ReleaseResponse> getAllReleases();
    ReleaseResponse getReleaseById(Long id);
    ReleaseResponse updateRelease(Long id, ReleaseRequest request);
    void deleteRelease(Long id);
    List<ReleaseResponse> searchReleasesByName(String name);
}
