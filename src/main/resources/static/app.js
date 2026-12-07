const API_URL = "/api";

// Load dashboard data
async function loadDashboard() {

    try {
        const shipmentResponse = await fetch(`${API_URL}/shipments`);
        const issueResponse = await fetch(`${API_URL}/issues/unresolved`);
        const delayedResponse = await fetch(`${API_URL}/shipments/delayed`);

        if (!shipmentResponse.ok || !issueResponse.ok || !delayedResponse.ok) {
            throw new Error("Unable to load dashboard data");
        }

        const shipments = await shipmentResponse.json();
        const issues = await issueResponse.json();
        const delayedShipments = await delayedResponse.json();

        displayIssues(issues);

        document.getElementById("totalShipments").textContent =
            shipments.length;
        document.getElementById("delayedShipments").textContent =
            delayedShipments.length;
        const transitCount = shipments.filter(
            shipment => shipment.status === "IN_TRANSIT"
        ).length;

        document.getElementById("inTransit").textContent =
            transitCount;

        document.getElementById("unresolvedIssues").textContent =
            issues.length;

        displayShipments(shipments);
        displayDelayedShipments(delayedShipments);

    } catch (error) {
        console.error(error);
        showMessage("Unable to load data. Check your backend.", true);
    }
}


// Display shipment records
function displayShipments(shipments) {

    const table = document.getElementById("shipmentTable");

    table.replaceChildren();

    shipments.forEach(shipment => {

        const row = document.createElement("tr");

        const values = [
            shipment.id,
            shipment.trackingNumber,
            shipment.sender,
            shipment.receiver,
            shipment.origin,
            shipment.destination,
            shipment.status
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const updateButton = document.createElement("button");
        updateButton.textContent = "Update Status";
        updateButton.className = "btn btn-sm btn-primary";

        updateButton.addEventListener("click", () => {
            updateShipmentStatus(shipment.id);
        });

        actionCell.appendChild(updateButton);
        row.appendChild(actionCell);

        table.appendChild(row);
    });
}

// Display delayed shipments
function displayDelayedShipments(shipments) {

    const table = document.getElementById("delayedShipmentTable");

    table.innerHTML = "";

    shipments.forEach(shipment => {

        const row = document.createElement("tr");

        const values = [
            shipment.trackingNumber,
            shipment.sender,
            shipment.destination,
            shipment.expectedDeliveryDate,
            shipment.status
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        table.appendChild(row);
    });
}


// Register a new shipment
document.getElementById("shipmentForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const shipment = {
            trackingNumber: document.getElementById("trackingNumber").value,
            sender: document.getElementById("sender").value,
            receiver: document.getElementById("receiver").value,
            origin: document.getElementById("origin").value,
            destination: document.getElementById("destination").value,
            expectedDeliveryDate: document.getElementById("expectedDeliveryDate").value,
            status: "CREATED"
        };

        try {

            const response = await fetch(`${API_URL}/shipments`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(shipment)
            });

            if (!response.ok) {
                throw new Error("Shipment registration failed");
            }

            showMessage("Shipment registered successfully!");

            this.reset();

            loadDashboard();

        } catch (error) {
            showMessage(error.message, true);
        }
    });


// Update shipment status
async function updateShipmentStatus(id) {

    const status = prompt(
        "Enter new status: CREATED, IN_TRANSIT, DELIVERED"
    );

    if (!status) {
        return;
    }

    try {

        const response = await fetch(
            `${API_URL}/shipments/${id}/status?status=${encodeURIComponent(status.trim().toUpperCase())}`,
            {
                method: "PUT"
            }
        );

        if (!response.ok) {
            throw new Error("Status update failed");
        }

        showMessage("Shipment status updated!");

        loadDashboard();

    } catch (error) {
        showMessage(error.message, true);
    }
}


// Display success or error messages
function showMessage(message, isError = false) {

    const messageElement = document.getElementById("message");

    messageElement.textContent = message;

    messageElement.className = isError
        ? "mt-3 text-danger"
        : "mt-3 text-success";
}

// Display operational issues
async function loadAllIssues() {

    try {
        const response = await fetch(`${API_URL}/issues`);

        if (!response.ok) {
            throw new Error("Unable to load issues");
        }

        const issues = await response.json();

        displayIssues(issues);

    } catch (error) {
        console.error(error);
    }
}


// Display issues in table
function displayIssues(issues) {

    const table = document.getElementById("issueTable");

    table.replaceChildren();

    issues.forEach(issue => {

        const row = document.createElement("tr");

        const values = [
            issue.id,
            issue.shipment ? issue.shipment.id : "",
            issue.issueType,
            issue.description,
            issue.resolved ? "RESOLVED" : "OPEN"
        ];

        values.forEach(value => {

            const cell = document.createElement("td");

            cell.textContent = value ?? "";

            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        if (!issue.resolved) {

            const button = document.createElement("button");

            button.textContent = "Resolve";

            button.className = "btn btn-sm btn-success";

            button.addEventListener("click", () => {
                resolveIssue(issue.id);
            });

            actionCell.appendChild(button);

        } else {
            actionCell.textContent = "Completed";
        }

        row.appendChild(actionCell);

        table.appendChild(row);
    });
}


// Create issue
document.getElementById("issueForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const shipmentId =
            document.getElementById("issueShipmentId").value;

        const issue = {
            issueType: document.getElementById("issueType").value,
            description: document.getElementById("issueDescription").value,
            resolved: false
        };

        try {

            const response = await fetch(
                `${API_URL}/issues/shipment/${shipmentId}`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(issue)
                }
            );

            if (!response.ok) {
                throw new Error("Issue creation failed");
            }

            showMessage("Issue reported successfully!");

            this.reset();

            loadDashboard();

        } catch (error) {
            showMessage(error.message, true);
        }
    });


// Resolve issue
async function resolveIssue(issueId) {

    try {

        const response = await fetch(
            `${API_URL}/issues/${issueId}/resolve`,
            {
                method: "PUT"
            }
        );

        if (!response.ok) {
            throw new Error("Unable to resolve issue");
        }

        showMessage("Issue resolved successfully!");

        loadDashboard();

    } catch (error) {
        showMessage(error.message, true);
    }
}

// Load data when page opens
loadDashboard();