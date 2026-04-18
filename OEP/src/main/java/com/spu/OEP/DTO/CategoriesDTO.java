package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoriesDTO {
    private long categoryId;
    private String categoryName;
}
