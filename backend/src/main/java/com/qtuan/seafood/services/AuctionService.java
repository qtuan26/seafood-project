package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.AuctionRequest;
import com.qtuan.seafood.dtos.requests.BidRequest;
import com.qtuan.seafood.dtos.responses.AuctionResponse;
import com.qtuan.seafood.dtos.responses.UserResponse;

import java.util.List;

public interface AuctionService {
    AuctionResponse createAuction(AuctionRequest request);
    AuctionResponse startAuction(String auctionId);
    AuctionResponse placeBid(String auctionId, BidRequest request);
    AuctionResponse endAuction(String auctionId);
    List<AuctionResponse> getActiveAuctions();
    List<AuctionResponse> getAllAuctions();

    List<AuctionResponse> getMyAuctions();
    AuctionResponse getAuctionById(String id);
    void endExpiredAuctions();
    public void startScheduledAuctions();
    UserResponse getAuctionWinner(String id);
}
