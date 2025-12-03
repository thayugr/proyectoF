package taller1.grupo.vueadmin.system.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taller1.grupo.vueadmin.system.entity.dto.MateriaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.mapper.MateriaMapper;
import taller1.grupo.vueadmin.system.service.MateriaService; // Importar la interfaz

@Service
@RequiredArgsConstructor
public class MateriaServiceImpl implements MateriaService { // Implementar la interfaz

    private final MateriaMapper materiaMapper;

    @Override // Agregar Override
    public IPage<MateriaDto> queryMateriasTable(QueryDto queryDto) {
        Page<MateriaDto> page = new Page<>();
        page.setCurrent(queryDto.getCurrentPage());
        page.setSize(queryDto.getSize());
        return materiaMapper.queryMateriasTable(page, queryDto);
    }

    @Override
    public void saveOrUpdate(MateriaDto dto) {
        // Truco temporal: Asignamos nivel 1 por defecto hasta que exista el módulo B13
        // ELIMINAR O COMENTAR ESTA LÍNEA:
        //if (dto.getCodn() == null) dto.setCodn(1); 
      // Ahora confiamos en que el Frontend nos mandará el 'codn' real seleccionado por el usuario
    try {
        materiaMapper.insertMateria(dto);
    } catch (Exception e) {
        materiaMapper.updateMateria(dto);
    }
}

    @Override
    public void deleteMateria(String codmat) {
        materiaMapper.deleteMateria(codmat);
    }

    @Override
    public void enableMateria(String codmat) {
        materiaMapper.enableMateria(codmat);
    }
}