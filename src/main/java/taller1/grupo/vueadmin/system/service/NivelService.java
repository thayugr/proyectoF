package taller1.grupo.vueadmin.system.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import taller1.grupo.vueadmin.system.entity.dto.NivelDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

public interface NivelService {
    IPage<NivelDto> queryNivelesTable(QueryDto queryDto);
    void saveOrUpdate(NivelDto dto);
    void deleteNivel(Integer codn);
    void enableNivel(Integer codn);
}