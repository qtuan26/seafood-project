package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.CreateLivestreamRequest;
import com.qtuan.seafood.dtos.requests.UpdateLivestreamRequest;
import com.qtuan.seafood.dtos.responses.LivestreamResponse;
import com.qtuan.seafood.enums.LivestreamStatus;

import java.util.List;

public interface LivestreamService {
    public List<LivestreamResponse> getLivestreams(LivestreamStatus status);
    public LivestreamResponse getLivestreamById(String id);
    public LivestreamResponse createLivestream(CreateLivestreamRequest livestream);
    public LivestreamResponse updateLivestream(String id, UpdateLivestreamRequest updateLivestreamRequest);
    public void deleteLivestream(String id);
    public void updateLivestreamStatuses();
}
