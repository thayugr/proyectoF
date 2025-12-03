package taller1.grupo.vueadmin.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import taller1.grupo.vueadmin.system.academico.Progra;
import taller1.grupo.vueadmin.system.entity.dto.PrograDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

@Repository
public interface PrograMapper extends BaseMapper<Progra> {

    @Select({
        "<script>",
        "SELECT p.codpart, p.codp, p.codmat, p.gestion, p.login,",
        "       m.nombre AS nombreMateria,",
        "       par.nombre AS nombreParalelo,",
        "       su.username AS alumno,",
        "       m.codn AS codn,",
        "       su.enabled AS estado",
        "FROM academico.progra p",
        "LEFT JOIN academico.paralelo par ON par.codp = p.codp",
        "LEFT JOIN academico.materia m ON p.codmat::text = m.codmat",
        "LEFT JOIN public.sys_user su ON su.username = p.login",
        "<where>",
        "  <if test='dto.blurry != null and dto.blurry != \"\"'>",
        "    AND (m.nombre ILIKE '%' || #{dto.blurry} || '%' OR su.username ILIKE '%' || #{dto.blurry} || '%')",
        "  </if>",
        "  <if test='dto.nivel != null'>",
        "    AND m.codn = #{dto.nivel}",
        "  </if>",
        "  <if test='dto.status != null'>",
        "    AND su.enabled = (CASE WHEN #{dto.status} = 1 THEN TRUE ELSE FALSE END)",
        "  </if>",
        "</where>",
        "ORDER BY p.gestion DESC, m.nombre ASC",
        "</script>"
    })
    IPage<PrograDto> queryPrograTable(Page<?> page, @Param("dto") QueryDto dto);

    @Insert("INSERT INTO academico.progra (codpart, codp, codmat, gestion, login) VALUES (#{codpart}, #{codp}, #{codmat}, #{gestion}, #{login})")
    void insertProgra(Progra progra);

    @Delete("DELETE FROM academico.progra WHERE codpart=#{codpart} AND codp=#{codp} AND codmat=#{codmat} AND gestion=#{gestion}")
    void deleteProgra(Progra progra);

    @Update({
        "UPDATE academico.progra",
        "SET login = #{login}, gestion = #{gestion}",
        "WHERE codpart = #{codpart} AND codp = #{codp} AND codmat = #{codmat}"
    })
    void updateProgra(Progra progra);
}

