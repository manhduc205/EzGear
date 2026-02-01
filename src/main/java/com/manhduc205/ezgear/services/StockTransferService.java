package com.manhduc205.ezgear.services;

import com.manhduc205.ezgear.dtos.request.StockTransferRequest;
import com.manhduc205.ezgear.dtos.responses.StockTransferResponse;
import com.manhduc205.ezgear.models.StockTransfer;

import java.util.List;

public interface StockTransferService {
    StockTransferResponse createTransfer(StockTransferRequest req, Long userId);
    void createAutoTransfer(Long fromWhId, Long toWhId, Long skuId, int qty, String refOrderCode);
    void shipTransfer(Long transferId, Long userId);
    void receiveTransfer(Long transferId, Long userId);
    List<StockTransferResponse> getAll(Long userId);
    StockTransferResponse getById(Long id, Long userId);
    void cancelTransfer(Long transferId, Long userId);
}
