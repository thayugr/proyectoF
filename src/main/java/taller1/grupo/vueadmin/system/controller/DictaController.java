package taller1.grupo.vueadmin.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taller1.grupo.vueadmin.common.utils.ResultUtil;
import taller1.grupo.vueadmin.logs.annotation.Log;
import taller1.grupo.vueadmin.system.academico.Dicta;
import taller1.grupo.vueadmin.system.entity.dto.DictaDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.service.DictaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys")
public class DictaController extends ResultUtil {

    private final DictaService dictaService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/dicta/table")
    public ResponseEntity<Object> queryDicta(QueryDto queryDto) {
        try {
            return success(true, dictaService.queryDictaTable(queryDto));
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/dicta/save")
    public ResponseEntity<Object> saveDicta(@RequestBody Dicta dicta) {
        try {
            dictaService.saveDicta(dicta);
            return success(true, "Asignación guardada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/dicta/update")
    public ResponseEntity<Object> updateDicta(@RequestBody Dicta dicta) {
        try {
            dictaService.updateDicta(dicta);
            return success(true, "Asignación modificada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/dicta/delete")
    public ResponseEntity<Object> deleteDicta(@RequestBody DictaDto dto) {
        try {
            dictaService.deleteDicta(dto);
            return success(true, "Asignación eliminada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }
}
