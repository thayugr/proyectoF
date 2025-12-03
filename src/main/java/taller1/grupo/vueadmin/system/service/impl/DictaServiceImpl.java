package taller1.grupo.vueadmin.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taller1.grupo.vueadmin.system.academico.Dicta;
import taller1.grupo.vueadmin.system.entity.dto.DictaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.mapper.DictaMapper;
import taller1.grupo.vueadmin.system.service.DictaService;

@Service
@RequiredArgsConstructor
public class DictaServiceImpl implements DictaService {

    private final DictaMapper dictaMapper;

    @Override
    public IPage<DictaDto> queryDictaTable(QueryDto queryDto) {
        Page<DictaDto> page = new Page<>();
        page.setCurrent(queryDto.getCurrentPage());
        page.setSize(queryDto.getSize());
        return dictaMapper.queryDictaTable(page, queryDto);
    }

    @Override
    public void saveDicta(Dicta dicta) {
        // Validación básica
        if(dicta.getGestion() == null) dicta.setGestion(2025); // Año por defecto
        // Validaciones de existencia
        if (dictaMapper.existsParalelo(dicta.getCodpar()) == 0) {
            throw new RuntimeException("Paralelo no existe");
        }
        if (dictaMapper.existsMateria(dicta.getCodmat()) == 0) {
            throw new RuntimeException("Materia no existe");
        }
        if (dictaMapper.existsProfesor(dicta.getIds()) == 0) {
            throw new RuntimeException("Profesor no existe");
        }
        // Evitar duplicado por (codpar, codmat, gestion)
        if (dictaMapper.existsDicta(dicta.getCodpar(), dicta.getCodmat(), dicta.getGestion()) > 0) {
            throw new RuntimeException("La asignación ya existe para el mismo Paralelo/Materia/Gestión");
        }

        // El mapper se encarga de duplicar codpar en codp
        dictaMapper.insertDicta(dicta);
    }

    @Override
    public void deleteDicta(DictaDto dto) {
        dictaMapper.deleteDicta(dto);
    }

    @Override
    public void updateDicta(Dicta dicta) {
        if(dicta.getGestion() == null) dicta.setGestion(2025);
        dictaMapper.updateDicta(dicta);
    }
}
