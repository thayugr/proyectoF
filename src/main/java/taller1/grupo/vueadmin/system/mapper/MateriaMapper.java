package taller1.grupo.vueadmin.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;
import taller1.grupo.vueadmin.system.entity.dto.MateriaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

@Repository
public interface MateriaMapper extends BaseMapper<MateriaDto> {

    // CONSULTA
    @Select({
        "<script>",
        "SELECT codmat, nombre, estado, codn",
        " FROM academico.materia",
        " <where>",
        "   <if test='dto.blurry != null and dto.blurry != \"\"'>",
        "     AND (nombre ILIKE '%' || #{dto.blurry} || '%' OR codmat ILIKE '%' || #{dto.blurry} || '%')",
        "   </if>",
        " </where>",
        " ORDER BY codmat ASC",
        "</script>"
    })
    IPage<MateriaDto> queryMateriasTable(Page<?> page, @Param("dto") QueryDto queryDto);

    // INSERTAR (Asignamos codn=1 por defecto para que no falle)
    @Select("INSERT INTO academico.materia (codmat, nombre, estado, codn) VALUES (#{codmat}, #{nombre}, #{estado}, 1)")
    void insertMateria(MateriaDto dto);

    // ACTUALIZAR
    @Update("UPDATE academico.materia SET nombre = #{nombre}, estado = #{estado} WHERE codmat = #{codmat}")
    void updateMateria(MateriaDto dto);

    // BAJA LÓGICA
    @Update("UPDATE academico.materia SET estado = 0 WHERE codmat = #{codmat}")
    void deleteMateria(@Param("codmat") String codmat);

    // HABILITAR
    @Update("UPDATE academico.materia SET estado = 1 WHERE codmat = #{codmat}")
    void enableMateria(@Param("codmat") String codmat);
}
