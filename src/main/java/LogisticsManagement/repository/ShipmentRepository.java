package LogisticsManagement.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import LogisticsManagement.entity.Shipment;


public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
    Shipment findByTrackingNumber(String trackingNumber);
    boolean existsByTrackingNumber(String trackingNumber);
    List<Shipment> findByExpectedDeliveryDateBeforeAndStatusNot(LocalDate date, String status);
}