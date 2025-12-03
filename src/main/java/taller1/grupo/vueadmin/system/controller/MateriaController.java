package taller1.grupo.vueadmin.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taller1.grupo.vueadmin.common.utils.ResultUtil;
import taller1.grupo.vueadmin.logs.annotation.Log;
import taller1.grupo.vueadmin.system.entity.dto.MateriaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.service.impl.MateriaServiceImpl;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys")
public class MateriaController extends ResultUtil {

    private final MateriaServiceImpl materiaService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/materias/table")
    public ResponseEntity<Object> queryMaterias(QueryDto queryDto) {
        try {
            return success(true, materiaService.queryMateriasTable(queryDto));
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/materias/save")
    public ResponseEntity<Object> saveMateria(@RequestBody MateriaDto dto) {
        try {
            if(dto.getEstado() == null) dto.setEstado(1);
            materiaService.saveOrUpdate(dto);
            return success(true, "Operación exitosa");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/materias/delete/{codmat}")
    public ResponseEntity<Object> deleteMateria(@PathVariable String codmat) {
        try {
            materiaService.deleteMateria(codmat);
            return success(true, "Materia dada de baja");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/materias/enable/{codmat}")
    public ResponseEntity<Object> enableMateria(@PathVariable String codmat) {
        try {
            materiaService.enableMateria(codmat);
            return success(true, "Materia habilitada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }
}
