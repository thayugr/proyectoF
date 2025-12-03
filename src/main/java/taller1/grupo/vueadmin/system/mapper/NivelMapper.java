package taller1.grupo.vueadmin.system.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;
import taller1.grupo.vueadmin.system.entity.dto.NivelDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto; // Ojo: Usamos QueryDto genérico o crea QueryNivelDto si necesitas filtrar por estado específico

@Repository
public interface NivelMapper extends BaseMapper<NivelDto> {

    // CONSULTA CON FILTROS
    @Select({
        "<script>",
        "SELECT codn, nombre, estado",
        " FROM academico.niveles",
        " <where>",
        // Filtro por nombre (B13.1)
        "   <if test='dto.blurry != null and dto.blurry != \"\"'>",
        "     AND (nombre ILIKE '%' || #{dto.blurry} || '%')",
        "   </if>",
        // Podrías agregar filtro de estado aquí si extiendes QueryDto
        " </where>",
        " ORDER BY codn ASC",
        "</script>"
    })
    IPage<NivelDto> queryNivelesTable(Page<?> page, @Param("dto") QueryDto queryDto);

    // INSERTAR (Upsert no es necesario porque es serial, usamos insert directo)
    @Select("INSERT INTO academico.niveles (nombre, estado) VALUES (#{nombre}, #{estado})")
    void insertNivel(NivelDto dto);

    // ACTUALIZAR
    @Update("UPDATE academico.niveles SET nombre = #{nombre}, estado = #{estado} WHERE codn = #{codn}")
    void updateNivel(NivelDto dto);

    // BAJA LÓGICA (B13.3)
    @Update("UPDATE academico.niveles SET estado = 0 WHERE codn = #{codn}")
    void deleteNivel(@Param("codn") Integer codn);

    // HABILITAR (B13.4)
    @Update("UPDATE academico.niveles SET estado = 1 WHERE codn = #{codn}")
    void enableNivel(@Param("codn") Integer codn);
}