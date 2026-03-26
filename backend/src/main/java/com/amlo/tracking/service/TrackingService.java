package com.amlo.tracking.service;

import com.amlo.tracking.model.Guia;
import com.amlo.tracking.model.Historial;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TrackingService {

    private final List<Guia> dummyData = new ArrayList<>();

    public TrackingService() {
        // Initialize dummy data equivalent to the previous JSON
        dummyData.add(new Guia("TRK-1001", "En Tránsito", "Bodega Central Mixco", List.of(
                new Historial("Recolección", "Centro de Acopio Zona 1", LocalDateTime.parse("2024-03-24T08:30:00")),
                new Historial("Clasificación", "Bodega Central Mixco", LocalDateTime.parse("2024-03-24T14:45:00")),
                new Historial("En Tránsito", "Ruta Interamericana", LocalDateTime.parse("2024-03-25T09:15:00"))
        )));
        
        dummyData.add(new Guia("TRK-1002", "Entregado", "Cliente Final - Ciudad de Guatemala", List.of(
                new Historial("Recolección", "Sucursal Norte", LocalDateTime.parse("2024-03-22T10:00:00")),
                new Historial("En Tránsito", "Vehículo de Reparto", LocalDateTime.parse("2024-03-23T07:30:00")),
                new Historial("Entregado", "Cliente Final - Ciudad de Guatemala", LocalDateTime.parse("2024-03-23T16:20:00"))
        )));

        dummyData.add(new Guia("TRK-1003", "Retenido en Aduana", "Aduana Aeropuerto La Aurora", List.of(
                new Historial("Recibido en Origen", "Miami Hub", LocalDateTime.parse("2024-03-20T11:00:00")),
                new Historial("Vuelo Internacional", "Vuelo AA123", LocalDateTime.parse("2024-03-21T18:00:00")),
                new Historial("Retenido en Aduana", "Aduana Aeropuerto La Aurora", LocalDateTime.parse("2024-03-22T09:45:00"), "Pendiente de pago de impuestos")
        )));
        
        dummyData.add(new Guia("TRK-1004", "En Tránsito", "Hub Quetzaltenango", List.of(
                new Historial("Recolección", "Agencia Mazatenango", LocalDateTime.parse("2024-03-24T15:30:00")),
                new Historial("En Tránsito", "Ruta Cito-Zarco", LocalDateTime.parse("2024-03-24T18:00:00")),
                new Historial("Recibido en Hub", "Hub Quetzaltenango", LocalDateTime.parse("2024-03-25T02:10:00"))
        )));
        
        dummyData.add(new Guia("TRK-1005", "Programado para Entrega", "Centro de Distribución Sur", List.of(
                new Historial("Recolección", "Sucursal Escuintla", LocalDateTime.parse("2024-03-25T08:00:00")),
                new Historial("Clasificación", "Centro de Distribución Sur", LocalDateTime.parse("2024-03-25T13:20:00")),
                new Historial("Programado para Entrega", "Centro de Distribución Sur", LocalDateTime.parse("2024-03-25T14:00:00"))
        )));
    }

    public Optional<Guia> buscarGuia(String guiaId) {
        return dummyData.stream()
                .filter(g -> g.getGuia().equalsIgnoreCase(guiaId))
                .findFirst();
    }
}
