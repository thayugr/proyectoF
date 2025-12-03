package taller1.grupo.vueadmin.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import taller1.grupo.vueadmin.system.academico.Progra;
import taller1.grupo.vueadmin.system.entity.dto.PrograDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;

public interface PrograService {
    IPage<PrograDto> queryPrograTable(QueryDto queryDto);
    void saveProgra(Progra progra);
    void updateProgra(Progra progra);
    void deleteProgra(Progra progra);
}

