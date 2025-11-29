package com.universidad.reportes_client.controller;

import com.universidad.reportes_client.dto.CrearReporteRequest;
import com.universidad.reportes_client.dto.ReporteDto;
import com.universidad.reportes_client.dto.UsuarioDto;
import com.universidad.reportes_client.feign.ReportesClient;
import com.universidad.reportes_client.feign.UsuariosClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/web")
public class WebController {
    
    private final ReportesClient reportesClient;
    private final UsuariosClient usuariosClient;
    
    public WebController(ReportesClient reportesClient, UsuariosClient usuariosClient) {
        this.reportesClient = reportesClient;
        this.usuariosClient = usuariosClient;
    }
    
    @GetMapping
    public String index(Model model) {
        try {
            List<ReporteDto> reportes = reportesClient.listarReportes();
            List<UsuarioDto> usuarios = usuariosClient.listarUsuarios();
            
            model.addAttribute("reportes", reportes);
            model.addAttribute("usuarios", usuarios);
            model.addAttribute("crearReporteRequest", new CrearReporteRequest());
            
            return "index";
        } catch (Exception e) {
            model.addAttribute("error", "Error al cargar datos: " + e.getMessage());
            return "index";
        }
    }
    
    @PostMapping("/reportes/crear")
    public String crearReporte(@RequestParam Integer usuarioId,
                               @ModelAttribute CrearReporteRequest request,
                               RedirectAttributes redirectAttributes) {
        try {
            ReporteDto nuevo = reportesClient.crearReporte(usuarioId, request);
            redirectAttributes.addFlashAttribute("mensaje", 
                "Reporte creado exitosamente con ID: " + nuevo.getId());
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", 
                "Error al crear reporte: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "error");
        }
        return "redirect:/web";
    }
    
    @GetMapping("/reportes/{id}")
    public String verReporte(@PathVariable Integer id, Model model) {
        try {
            ReporteDto reporte = reportesClient.obtenerReporte(id);
            model.addAttribute("reporte", reporte);
            return "detalle-reporte";
        } catch (Exception e) {
            model.addAttribute("error", "Error al cargar el reporte: " + e.getMessage());
            return "redirect:/web";
        }
    }
}

