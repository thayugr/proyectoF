package taller1.grupo.vueadmin.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import taller1.grupo.vueadmin.system.academico.Dicta;
import taller1.grupo.vueadmin.system.entity.dto.DictaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

@Repository
public interface DictaMapper extends BaseMapper<Dicta> {

    // LISTAR CON NOMBRES (JOINS)
    @Select({
        "<script>",
        "SELECT d.codpar, p.nombre as nombreParalelo,",
        "       d.codmat, m.nombre as nombreMateria,",
        "       d.gestion,",
        "       d.ids, (per.nombre || ' ' || per.ap) as nombreProfesor,",
        "       m.codn as codn,",
        "       COALESCE(per.estado, 1) as estado",
        "FROM academico.dicta d",
        "LEFT JOIN academico.paralelo p ON d.codpar = p.codp",
        "LEFT JOIN academico.materia m ON d.codmat = m.codmat",
        "LEFT JOIN academico.personal per ON d.ids = per.idusuario",
        "<where>",
        "  <if test='dto.blurry != null and dto.blurry != \"\"'>",
        "    AND (m.nombre ILIKE '%' || #{dto.blurry} || '%' OR per.nombre ILIKE '%' || #{dto.blurry} || '%' OR per.ap ILIKE '%' || #{dto.blurry} || '%')",
        "  </if>",
        "  <if test='dto.nivel != null'>",
        "    AND m.codn = #{dto.nivel}",
        "  </if>",
        "  <if test='dto.status != null'>",
        "    AND COALESCE(per.estado, 1) = #{dto.status}",
        "  </if>",
        "</where>",
        "ORDER BY d.gestion DESC, m.nombre ASC",
        "</script>"
    })
    IPage<DictaDto> queryDictaTable(Page<?> page, @Param("dto") QueryDto dto);

    // INSERTAR
    @Insert("INSERT INTO academico.dicta (codpar, codp, codmat, gestion, ids) VALUES (#{codpar}, #{codpar}, #{codmat}, #{gestion}, #{ids})")
    void insertDicta(Dicta dicta);

    @Select("SELECT COUNT(1) FROM academico.dicta WHERE codpar=#{codpar} AND codmat=#{codmat} AND gestion=#{gestion}")
    int existsDicta(@Param("codpar") Integer codpar, @Param("codmat") String codmat, @Param("gestion") Integer gestion);

    @Select("SELECT COUNT(1) FROM academico.paralelo WHERE codp=#{codpar}")
    int existsParalelo(@Param("codpar") Integer codpar);

    @Select("SELECT COUNT(1) FROM academico.materia WHERE codmat=#{codmat}")
    int existsMateria(@Param("codmat") String codmat);

    @Select("SELECT COUNT(1) FROM academico.personal WHERE idusuario=#{ids}")
    int existsProfesor(@Param("ids") Long ids);

    // ELIMINAR (Física, porque es tabla intermedia)
    @Delete("DELETE FROM academico.dicta WHERE codpar=#{codpar} AND codmat=#{codmat} AND gestion=#{gestion} AND ids=#{ids}")
    void deleteDicta(DictaDto dto);
    
    // Actualizar solo campos editables (ids, gestion). Materia y Paralelo se mantienen.
    @Update({
        "UPDATE academico.dicta",
        "SET ids = #{ids}, gestion = #{gestion}",
        "WHERE codpar = #{codpar} AND codmat = #{codmat}"
    })
    void updateDicta(Dicta dicta);
}
