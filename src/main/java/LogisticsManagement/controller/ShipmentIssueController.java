package LogisticsManagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import LogisticsManagement.entity.ShipmentIssue;
import LogisticsManagement.service.ShipmentIssueService;

@RestController
@RequestMapping("/api/issues")
public class ShipmentIssueController {

    private final ShipmentIssueService issueService;

    public ShipmentIssueController(ShipmentIssueService issueService) {
        this.issueService = issueService;
    }

    // Create an issue for a shipment
    @PostMapping("/shipment/{shipmentId}")
    public ShipmentIssue createIssue(
            @PathVariable Long shipmentId,
            @RequestBody ShipmentIssue issue) {

        return issueService.createIssue(shipmentId, issue);
    }

    // Get all issues
    @GetMapping
    public List<ShipmentIssue> getAllIssues() {
        return issueService.getAllIssues();
    }

    // Get issues for a particular shipment
    @GetMapping("/shipment/{shipmentId}")
    public List<ShipmentIssue> getIssuesByShipment(
            @PathVariable Long shipmentId) {

        return issueService.getIssuesByShipment(shipmentId);
    }

    // Get unresolved issues
    @GetMapping("/unresolved")
    public List<ShipmentIssue> getUnresolvedIssues() {
        return issueService.getUnresolvedIssues();
    }

    // Resolve an issue
    @PutMapping("/{issueId}/resolve")
    public ShipmentIssue resolveIssue(@PathVariable Long issueId) {
        return issueService.resolveIssue(issueId);
    }
}