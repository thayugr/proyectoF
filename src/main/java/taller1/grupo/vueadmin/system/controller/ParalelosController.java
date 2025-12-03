package taller1.grupo.vueadmin.system.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize; // 1. IMPORTAR ESTO
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import taller1.grupo.vueadmin.common.exception.BadRequestException;
import taller1.grupo.vueadmin.common.utils.ResultUtil;
import taller1.grupo.vueadmin.logs.annotation.Log;
import taller1.grupo.vueadmin.system.entity.dto.ParaleloDto;
import taller1.grupo.vueadmin.system.entity.dto.QueryParaleloDto;
import taller1.grupo.vueadmin.system.service.ParalelosService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sys")
public class ParalelosController extends ResultUtil {
    
    private final ParalelosService paralelosService;

    // 2. AGREGAR ESTA LÍNEA ENCIMA DEL MÉTODO
    // "isAuthenticated()" permite entrar a cualquiera que haya iniciado sesión, sin buscar permisos en la BD.
    @PreAuthorize("isAuthenticated()") 
    @Log("Consultar lista de Paralelos con filtros")
    @GetMapping("/paralelos/table")
    public ResponseEntity<Object> queryParalelosTable(QueryParaleloDto queryDto) {
        try {
            return success(true, paralelosService.queryParaleloTable(queryDto));
        } catch (BadRequestException e) {
            return fail(false, e.getMsg());
        }
    }

    @PreAuthorize("isAuthenticated()") // AGREGAR AQUÍ TAMBIÉN
    @Log("Crear/Editar Paralelo")
    @PostMapping("/paralelos/edit")
    public ResponseEntity<Object> editParalelo(@RequestBody ParaleloDto paraleloDto) {
        try {
            paralelosService.saveOrUpdateParalelo(paraleloDto);
            return success(true, "Paralelo guardado correctamente");
        } catch (BadRequestException e) {
            return fail(false, e.getMsg());
        }
    }

    @PreAuthorize("isAuthenticated()") // Y AQUÍ
    @Log("Eliminar Paralelo")
    @PostMapping("/paralelos/delete")
    public ResponseEntity<Object> deleteParalelo(@RequestBody ParaleloDto dto) {
        try {
            paralelosService.deleteParalelo(dto.getCodp());
            return success(true, "Paralelo eliminado");
        } catch (BadRequestException e) {
            return fail(false, e.getMsg());
        }
    }
    
    @PreAuthorize("isAuthenticated()") // Y EN EL NUEVO MÉTODO
    @Log("Habilitar Paralelo")
    @PostMapping("/paralelos/enable")
    public ResponseEntity<Object> enableParalelo(@RequestBody ParaleloDto dto) {
        try {
            // Asegúrate de castear si no agregaste el método a la interfaz, o agrégalo a la interfaz Service
            ((taller1.grupo.vueadmin.system.service.impl.ParalelosServiceImpl) paralelosService).enableParalelo(dto.getCodp());
            return success(true, "Paralelo habilitado correctamente");
        } catch (BadRequestException e) {
            return fail(false, e.getMsg());
        }
    }
}