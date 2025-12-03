package taller1.grupo.vueadmin.system.academico;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import taller1.grupo.vueadmin.common.utils.BaseEntity;

@Data
@TableName(value = "niveles", schema = "academico")
public class Nivel extends BaseEntity {
    
    @TableId(value = "codn", type = IdType.AUTO) // Es serial (autoincremental)
    private Integer codn;

    private String nombre;
    
    private Integer estado; // 1=Activo, 0=Baja
}