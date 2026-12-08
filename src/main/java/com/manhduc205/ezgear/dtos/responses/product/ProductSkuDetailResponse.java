package com.manhduc205.ezgear.dtos.responses.product;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class ProductSkuDetailResponse implements Serializable {
    private Long id;
    private String sku;
    private String skuName;
    private String optionName;
    private String skuImage;
    private Long price;
    private Boolean isStockAvailable;
    private static final long serialVersionUID = 1L;
}