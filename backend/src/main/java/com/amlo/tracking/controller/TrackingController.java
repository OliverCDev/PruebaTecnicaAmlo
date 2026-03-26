package com.amlo.tracking.controller;

import com.amlo.tracking.model.Guia;
import com.amlo.tracking.service.TrackingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/tracking")
@CrossOrigin(origins = "*") // Allows React frontend to connect easily
public class TrackingController {

    private final TrackingService trackingService;
    private static final Pattern ALPHANUMERIC_PATTERN = Pattern.compile("^[a-zA-Z0-9-]+$");

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @GetMapping("/{guia}")
    public ResponseEntity<?> getTracking(@PathVariable String guia) {
        if (guia == null || guia.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(createError("El número de guía es requerido."));
        }

        if (!ALPHANUMERIC_PATTERN.matcher(guia).matches()) {
            return ResponseEntity.badRequest().body(createError("El número de guía contiene caracteres no válidos."));
        }

        Optional<Guia> resultado = trackingService.buscarGuia(guia);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(createError("La guía " + guia + " no fue encontrada en el sistema."));
        }
    }

    private Map<String, String> createError(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }
}
