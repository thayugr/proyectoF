package taller1.grupo.vueadmin.system.academico;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;

@Data
@TableName(value = "dicta", schema = "academico")
public class Dicta implements Serializable {
    // Llave compuesta
    private Integer codpar; // Código Paralelo
    private Integer codp;   // Redundante, lo llenaremos igual que codpar
    private String codmat;  // Código Materia
    private Integer gestion; // Año (ej: 2025)
    private Long ids;       // ID del Profesor (Usuario)
}