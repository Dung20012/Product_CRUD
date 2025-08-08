package com.data.product.model.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
public class ProductDTO {
    private Long id;

    @NotBlank(message = "Không để trống")
    @Size(min = 5, message = "Phải có độ dài tối thiểu 5 ký tự")
    private String productName;

    @NotNull(message = "Không để trống")
    @Min(value = 500, message = "Sản phẩm phải có giá > 500")
    private Float price;

    @NotNull(message = "Không để trống")
    @Min(value = 100, message = "Số lượng phải tối thiểu > 100")
    private int quantity;

    @NotBlank(message = "Không để trống")
    @Size(min = 15, message = "Mô tả sản phẩm phải tối thiểu 15 ký tự")
    private String description;

    @NotNull(message = "Không để trống")
    private Boolean active;
}
