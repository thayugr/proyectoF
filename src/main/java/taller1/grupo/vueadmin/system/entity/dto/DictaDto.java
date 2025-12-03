package taller1.grupo.vueadmin.system.entity.dto;

import lombok.Data;

@Data
public class DictaDto {
    private Integer codpar;
    private String nombreParalelo;
    
    private String codmat;
    private String nombreMateria;
    
    private Integer gestion;
    
    private Long ids; // ID Profesor
    private String nombreProfesor; // Nombre completo del profe

    private Integer codn; // Nivel de la materia
    private Byte estado; // Estado del profesor o materia según query
}
