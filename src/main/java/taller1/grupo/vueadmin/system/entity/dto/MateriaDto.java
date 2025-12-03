package taller1.grupo.vueadmin.system.entity.dto;

import lombok.Data;

@Data
public class MateriaDto {
    private String codmat; // Es String (Ej: 'SIS-101')
    private String nombre;
    private Integer codn;
    private Integer estado;
}