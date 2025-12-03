package taller1.grupo.vueadmin.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import taller1.grupo.vueadmin.system.entity.dto.MateriaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

public interface MateriaService {
    IPage<MateriaDto> queryMateriasTable(QueryDto queryDto);
    void saveOrUpdate(MateriaDto dto);
    void deleteMateria(String codmat);
    void enableMateria(String codmat);
}