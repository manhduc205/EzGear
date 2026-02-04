package com.manhduc205.ezgear.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductReviewStatsResponse {
    private Double averageRating;
    private Integer totalReviews;
    private Map<Integer, Long> ratingCount;
}