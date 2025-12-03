package taller1.grupo.vueadmin.system.entity.dto;

import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class QueryDto {

    private String blurry;

    private long currentPage = 1;

    private long size = 10;

    // Filtros adicionales
    private Integer nivel; // codn de Materia
    private Integer status; // 1 activos, 0 bajas
}
