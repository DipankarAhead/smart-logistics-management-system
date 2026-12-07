package LogisticsManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import LogisticsManagement.entity.ShipmentIssue;

public interface ShipmentIssueRepository
        extends JpaRepository<ShipmentIssue, Long> {

    List<ShipmentIssue> findByShipmentId(Long shipmentId);

    List<ShipmentIssue> findByResolved(boolean resolved);
}