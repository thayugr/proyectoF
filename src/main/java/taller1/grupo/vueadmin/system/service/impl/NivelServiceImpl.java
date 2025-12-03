package taller1.grupo.vueadmin.system.service.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taller1.grupo.vueadmin.system.entity.dto.NivelDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.mapper.NivelMapper;
import taller1.grupo.vueadmin.system.service.NivelService;

@Service
@RequiredArgsConstructor
public class NivelServiceImpl implements NivelService {

    private final NivelMapper nivelMapper;

    @Override
    public IPage<NivelDto> queryNivelesTable(QueryDto queryDto) {
        Page<NivelDto> page = new Page<>();
        page.setCurrent(queryDto.getCurrentPage());
        page.setSize(queryDto.getSize());
        return nivelMapper.queryNivelesTable(page, queryDto);
    }

    @Override
    public void saveOrUpdate(NivelDto dto) {
        if (dto.getCodn() != null && dto.getCodn() > 0) {
            nivelMapper.updateNivel(dto);
        } else {
            if(dto.getEstado() == null) dto.setEstado(1); // Default Activo
            nivelMapper.insertNivel(dto);
        }
    }

    @Override
    public void deleteNivel(Integer codn) {
        nivelMapper.deleteNivel(codn);
    }

    @Override
    public void enableNivel(Integer codn) {
        nivelMapper.enableNivel(codn);
    }
}