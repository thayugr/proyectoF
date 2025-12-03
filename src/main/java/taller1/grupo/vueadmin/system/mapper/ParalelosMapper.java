package taller1.grupo.vueadmin.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;
import taller1.grupo.vueadmin.system.entity.dto.ParaleloDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryParaleloDto;


@Repository
public interface ParalelosMapper extends BaseMapper<ParaleloDto> {

    // CONSULTA CON FILTROS (B10.1 y B10.2)
    @Select({
        "<script>",
        "SELECT codp, nombre, estado",
        " FROM academico.paralelo",
        " <where>",
        // Filtro de búsqueda (B10.1)
        "   <if test='dto.blurry != null and dto.blurry != \"\"'>",
        "     AND (nombre ILIKE '%' || #{dto.blurry} || '%')",
        "   </if>",
        // Filtro de estado (B10.2 - Activos/Bajas)
        "   <if test='dto.status != null'>",
        "     AND estado = #{dto.status}",
        "   </if>",
        " </where>",
        " ORDER BY codp DESC",
        "</script>"
    })
    IPage<ParaleloDto> queryParalelosTable(Page<?> page, @Param("dto") QueryParaleloDto queryDto);

    // INSERTAR O EDITAR (Upsert)
    @Select("INSERT INTO academico.paralelo (nombre, estado) VALUES (#{nombre}, #{estado})")
    void insertParalelo(ParaleloDto dto);

    @Update("UPDATE academico.paralelo SET nombre = #{nombre}, estado = #{estado} WHERE codp = #{codp}")
    void updateParalelo(ParaleloDto dto);

    // ELIMINACIÓN LÓGICA (B10.3) - Cambia estado a 0 en lugar de borrar
    @Update("UPDATE academico.paralelo SET estado = 0 WHERE codp = #{codp}")
    void deleteParalelo(@Param("codp") Long codp);

    // HABILITAR (B10.4) - Reactiva el paralelo
    @Update("UPDATE academico.paralelo SET estado = 1 WHERE codp = #{codp}")
    void enableParalelo(@Param("codp") Long codp);
}