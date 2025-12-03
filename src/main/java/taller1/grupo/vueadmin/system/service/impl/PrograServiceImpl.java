 package taller1.grupo.vueadmin.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taller1.grupo.vueadmin.system.academico.Progra;
import taller1.grupo.vueadmin.system.entity.dto.PrograDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.mapper.PrograMapper;
import taller1.grupo.vueadmin.system.service.PrograService;

@Service
@RequiredArgsConstructor
public class PrograServiceImpl implements PrograService {

    private final PrograMapper prograMapper;

    @Override
    public IPage<PrograDto> queryPrograTable(QueryDto queryDto) {
        Page<PrograDto> page = new Page<>();
        page.setCurrent(queryDto.getCurrentPage());
        page.setSize(queryDto.getSize());
        return prograMapper.queryPrograTable(page, queryDto);
    }

    @Override
    public void saveProgra(Progra progra) {
        if (progra.getGestion() == null) progra.setGestion(2025);
        prograMapper.insertProgra(progra);
    }

    @Override
    public void updateProgra(Progra progra) {
        if (progra.getGestion() == null) progra.setGestion(2025);
        prograMapper.updateProgra(progra);
    }

    @Override
    public void deleteProgra(Progra progra) {
        prograMapper.deleteProgra(progra);
    }
}

