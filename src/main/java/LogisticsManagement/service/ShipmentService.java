package LogisticsManagement.service;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import LogisticsManagement.entity.Shipment;
import LogisticsManagement.repository.ShipmentRepository;

@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentService(ShipmentRepository shipmentRepository) {
        this.shipmentRepository = shipmentRepository;
    }

    // Register a new shipment
    public Shipment createShipment(Shipment shipment) {

        if (shipmentRepository.existsByTrackingNumber(
                shipment.getTrackingNumber())) {
            throw new IllegalArgumentException("Tracking number already exists");
        }

        return shipmentRepository.save(shipment);
    }

    // Get all shipments
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    // Get shipment using ID
    public Shipment getShipmentById(Long id) {
        return shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Shipment not found: " + id));
    }

    // Get shipment using tracking number
    public Shipment getShipmentByTrackingNumber(String trackingNumber) {

        Shipment shipment =
                shipmentRepository.findByTrackingNumber(trackingNumber);

        if (shipment == null) {
            throw new IllegalArgumentException("Shipment not found");
        }

        return shipment;
    }

    // Update shipment status
    public Shipment updateShipmentStatus(Long id, String status) {

        Shipment shipment = getShipmentById(id);

        shipment.setStatus(status);

        return shipmentRepository.save(shipment);
    }

    // Delete shipment
    public void deleteShipment(Long id) {

        Shipment shipment = getShipmentById(id);

        shipmentRepository.delete(shipment);
    }

    public List<Shipment> getDelayedShipments() {
        LocalDate today = LocalDate.now();
        return shipmentRepository.findByExpectedDeliveryDateBeforeAndStatusNot(today, "Delivered");
    }
}