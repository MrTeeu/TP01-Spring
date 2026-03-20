package br.com.trabalho.mercado.dto;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode

public class CategoryDto {

    private long id;
    private String name;

    public String toString(){
        return name;
    }
}
