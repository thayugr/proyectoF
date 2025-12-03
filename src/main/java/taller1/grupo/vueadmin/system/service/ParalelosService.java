package taller1.grupo.vueadmin.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import taller1.grupo.vueadmin.system.entity.dto.ParaleloDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryParaleloDto;

public interface ParalelosService {

    IPage<ParaleloDto> queryParaleloTable(QueryParaleloDto queryDto);
 
    // NUEVO
    void saveOrUpdateParalelo(ParaleloDto paraleloDto);
    IPage<?> getDetalleParalelo(QueryParaleloDto queryDto);

    void deleteParalelo(Long codp);
}

   

