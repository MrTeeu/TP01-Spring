package br.com.trabalho.mercado.dto;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode

public class ProductDto {

    private long id;
    private String name;
    private CategoryDto category;
}
