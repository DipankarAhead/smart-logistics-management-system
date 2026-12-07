package LogisticsManagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import LogisticsManagement.entity.Shipment;
import LogisticsManagement.entity.ShipmentIssue;
import LogisticsManagement.repository.ShipmentIssueRepository;
import LogisticsManagement.repository.ShipmentRepository;

@Service
public class ShipmentIssueService {

    private final ShipmentIssueRepository issueRepository;
    private final ShipmentRepository shipmentRepository;

    public ShipmentIssueService(
            ShipmentIssueRepository issueRepository,
            ShipmentRepository shipmentRepository) {

        this.issueRepository = issueRepository;
        this.shipmentRepository = shipmentRepository;
    }

    // Create an issue for a shipment
    public ShipmentIssue createIssue(
            Long shipmentId, ShipmentIssue issue) {

        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Shipment not found"));

        issue.setShipment(shipment);

        return issueRepository.save(issue);
    }

    // Get all issues
    public List<ShipmentIssue> getAllIssues() {
        return issueRepository.findAll();
    }

    // Get issues of a particular shipment
    public List<ShipmentIssue> getIssuesByShipment(Long shipmentId) {
        return issueRepository.findByShipmentId(shipmentId);
    }

    // Get unresolved issues
    public List<ShipmentIssue> getUnresolvedIssues() {
        return issueRepository.findByResolved(false);
    }

    // Resolve an issue
    public ShipmentIssue resolveIssue(Long issueId) {

        ShipmentIssue issue = issueRepository.findById(issueId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Issue not found"));

        issue.setResolved(true);

        return issueRepository.save(issue);
    }
}