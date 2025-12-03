package taller1.grupo.vueadmin.system.entity.dto;

import lombok.Data;

@Data
public class PrograDto {
    private Integer codpart;
    private Integer codp;
    private Integer codmat;
    private Integer gestion;
    private String login;

    private String nombreMateria;
    private String nombreParalelo;
    private String alumno;

    private Integer codn;
    private Boolean estado; // enabled del alumno
}

