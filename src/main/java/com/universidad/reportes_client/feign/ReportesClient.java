package com.universidad.reportes_client.feign;

import com.universidad.reportes_client.dto.ReporteDto;
import com.universidad.reportes_client.dto.CrearReporteRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name = "reportes-api", url = "${api.reportes.url}")
public interface ReportesClient {
    
    @GetMapping("/reportes")
    List<ReporteDto> listarReportes();
    
    @GetMapping("/reportes/{id}")
    ReporteDto obtenerReporte(@PathVariable Integer id);
    
    @GetMapping("/reportes/usuario/{usuarioId}")
    List<ReporteDto> listarPorUsuario(@PathVariable Integer usuarioId);
    
    @PostMapping("/reportes/{usuarioId}")
    ReporteDto crearReporte(@PathVariable Integer usuarioId, @RequestBody CrearReporteRequest request);
    
    @GetMapping("/reportes/estadisticas/tipo")
    Map<String, Long> estadisticasPorTipo();
    
    @GetMapping("/reportes/estadisticas/prioridad")
    Map<String, Long> estadisticasPorPrioridad();
    
    @GetMapping("/reportes/estadisticas/campus")
    Map<String, Long> estadisticasPorCampus();
}

