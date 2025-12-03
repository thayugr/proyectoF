package taller1.grupo.vueadmin.system.academico;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import taller1.grupo.vueadmin.common.utils.BaseEntity;
import lombok.Data;

@Data
@TableName(value = "materia", schema = "academico")
public class Materia extends BaseEntity {
    
    @TableId(value = "codmat", type = IdType.INPUT) // IMPORTANTE: INPUT porque es String manual
    private String codmat;

    private String nombre;
    
    private Integer codn; // Nivel (FK)
    
    private Integer estado;
}
