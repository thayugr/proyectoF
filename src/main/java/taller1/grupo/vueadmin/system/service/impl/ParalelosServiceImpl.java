package taller1.grupo.vueadmin.system.service.impl;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import lombok.RequiredArgsConstructor;

import taller1.grupo.vueadmin.system.entity.dto.ParaleloDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryParaleloDto;
import taller1.grupo.vueadmin.system.mapper.ParalelosMapper;
import taller1.grupo.vueadmin.system.service.ParalelosService;


@Service
@RequiredArgsConstructor
public class ParalelosServiceImpl implements ParalelosService {

    private final ParalelosMapper paralelosMapper;

    @Override
    public IPage<ParaleloDto> queryParaleloTable(QueryParaleloDto queryDto) {
        Page<ParaleloDto> page = new Page<>();
        page.setCurrent(queryDto.getCurrentPage());
        page.setSize(queryDto.getSize());
        return paralelosMapper.queryParalelosTable(page, queryDto);
    }

    @Override
    public void saveOrUpdateParalelo(ParaleloDto dto) {
        if (dto.getCodp() != null && dto.getCodp() > 0) {
            paralelosMapper.updateParalelo(dto);
        } else {
            if(dto.getEstado() == null) dto.setEstado(1); // Por defecto activo
            paralelosMapper.insertParalelo(dto);
        }
    }

    @Override
    public void deleteParalelo(Long codp) {
        paralelosMapper.deleteParalelo(codp); // Baja lógica
    }
    
    // Método para habilitar (debes añadirlo a la interfaz Service también)
    public void enableParalelo(Long codp) {
        paralelosMapper.enableParalelo(codp);
    }
    
    @Override
    public IPage<?> getDetalleParalelo(QueryParaleloDto queryDto) { return null; }
}

