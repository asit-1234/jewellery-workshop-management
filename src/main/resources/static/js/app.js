const recordsTable = document.getElementById("recordsTable");
const searchInput = document.getElementById("searchInput");

let allRecords = [];

async function loadDashboard() {
    try {
        const response = await fetch("/api/records");

        if (!response.ok) {
            throw new Error("Could not load records");
        }

        allRecords = await response.json();

        displayRecords(allRecords);
        loadSummary();

    } catch (error) {
        recordsTable.innerHTML =
            `<tr><td colspan="6">Unable to load data. Please check the Java server.</td></tr>`;
        console.error(error);
    }
}

async function loadSummary() {
    try {
        const response = await fetch("/api/summary");

        if (!response.ok) {
            throw new Error("Could not load summary");
        }

        const data = await response.json();

        document.getElementById("totalRecords").textContent = data.totalRecords;
        document.getElementById("totalOrders").textContent = data.totalOrders;
        document.getElementById("totalRepairs").textContent = data.totalRepairs;
        document.getElementById("urgentRecords").textContent = data.urgentRecords;

        document.getElementById("averageGap").textContent =
            data.averageGap + " days";

        document.getElementById("shortestGap").textContent =
            data.shortestGap + " days";

        document.getElementById("riskFlags").textContent = data.riskFlags;

        document.getElementById("orderPercentage").textContent =
            data.orderPercentage + "%";

        document.getElementById("repairPercentage").textContent =
            data.repairPercentage + "%";

        document.getElementById("orderBar").style.width =
            data.orderPercentage + "%";

        document.getElementById("repairBar").style.width =
            data.repairPercentage + "%";

    } catch (error) {
        console.error(error);
    }
}

function displayRecords(records) {
    if (records.length === 0) {
        recordsTable.innerHTML =
            `<tr><td colspan="6">No matching records found.</td></tr>`;
        return;
    }

    recordsTable.innerHTML = records.map(record => `
        <tr>
            <td>${escapeHTML(record.recordId)}</td>
            <td>${escapeHTML(record.recordType)}</td>
            <td>${escapeHTML(record.dateReceived)}</td>
            <td>${escapeHTML(record.dueDate)}</td>
            <td>${escapeHTML(record.status)}</td>
            <td class="${record.priority === "Urgent" ? "priority-urgent" : "priority-normal"}">
                ${escapeHTML(record.priority)}
            </td>
        </tr>
    `).join("");
}

function escapeHTML(value) {
    return String(value).replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}

searchInput.addEventListener("input", function () {
    const searchValue = this.value.toLowerCase();

    const filteredRecords = allRecords.filter(record =>
        record.recordId.toLowerCase().includes(searchValue)
    );

    displayRecords(filteredRecords);
});

loadDashboard();