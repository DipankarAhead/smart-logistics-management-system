package LogisticsManagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import LogisticsManagement.entity.Shipment;
import LogisticsManagement.service.ShipmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    // Register shipment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Shipment createShipment(@Valid @RequestBody Shipment shipment) {
        return shipmentService.createShipment(shipment);
    }

    // Get all shipments
    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentService.getAllShipments();
    }

    // Get shipment by ID
    @GetMapping("/{id}")
    public Shipment getShipmentById(@PathVariable Long id) {
        return shipmentService.getShipmentById(id);
    }

    // Get shipment by tracking number
    @GetMapping("/tracking/{trackingNumber}")
    public Shipment getShipmentByTrackingNumber(
            @PathVariable String trackingNumber) {
        return shipmentService.getShipmentByTrackingNumber(trackingNumber);
    }

    // Update shipment status
    @PutMapping("/{id}/status")
    public Shipment updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return shipmentService.updateShipmentStatus(id, status);
    }

    // Delete shipment
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShipment(@PathVariable Long id) {
        shipmentService.deleteShipment(id);
    }

    @GetMapping ("/delayed")
    public List<Shipment> getDelayedShipments() {
        return shipmentService.getDelayedShipments();
    }
}