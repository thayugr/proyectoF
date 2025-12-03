package taller1.grupo.vueadmin.system.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import taller1.grupo.vueadmin.system.academico.Dicta;
import taller1.grupo.vueadmin.system.entity.dto.DictaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

public interface DictaService {
    IPage<DictaDto> queryDictaTable(QueryDto queryDto);
    void saveDicta(Dicta dicta);
    void deleteDicta(DictaDto dto);
    void updateDicta(Dicta dicta);
}
