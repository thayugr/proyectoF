package taller1.grupo.vueadmin.system.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taller1.grupo.vueadmin.common.utils.ResultUtil;
import taller1.grupo.vueadmin.logs.annotation.Log;
import taller1.grupo.vueadmin.system.entity.dto.NivelDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryDto;
import taller1.grupo.vueadmin.system.service.NivelService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys")
public class NivelController extends ResultUtil {

    private final NivelService nivelService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/niveles/table")
    public ResponseEntity<Object> queryNiveles(QueryDto queryDto) {
        try {
            return success(true, nivelService.queryNivelesTable(queryDto));
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/niveles/save")
    public ResponseEntity<Object> saveNivel(@RequestBody NivelDto dto) {
        try {
            nivelService.saveOrUpdate(dto);
            return success(true, "Operación exitosa");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/niveles/delete/{codn}")
    public ResponseEntity<Object> deleteNivel(@PathVariable Integer codn) {
        try {
            nivelService.deleteNivel(codn);
            return success(true, "Nivel dado de baja");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/niveles/enable/{codn}")
    public ResponseEntity<Object> enableNivel(@PathVariable Integer codn) {
        try {
            nivelService.enableNivel(codn);
            return success(true, "Nivel habilitado");
        } catch (Exception e) {
            return fail(false, e.getMessage());
        }
    }
}