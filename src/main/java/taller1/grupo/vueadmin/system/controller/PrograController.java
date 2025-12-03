package taller1.grupo.vueadmin.system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taller1.grupo.vueadmin.common.utils.ResultUtil;
import taller1.grupo.vueadmin.system.academico.Progra;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.service.PrograService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys")
public class PrograController extends ResultUtil {

    private final PrograService prograService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/progra/table")
    public ResponseEntity<Object> queryProgra(QueryDto queryDto) {
        try {
            return success(true, prograService.queryPrograTable(queryDto));
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/progra/save")
    public ResponseEntity<Object> saveProgra(@RequestBody Progra progra) {
        try {
            prograService.saveProgra(progra);
            return success(true, "Inscripción guardada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/progra/update")
    public ResponseEntity<Object> updateProgra(@RequestBody Progra progra) {
        try {
            prograService.updateProgra(progra);
            return success(true, "Inscripción modificada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/progra/delete")
    public ResponseEntity<Object> deleteProgra(@RequestBody Progra progra) {
        try {
            prograService.deleteProgra(progra);
            return success(true, "Inscripción eliminada");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }
}

