// =======================================
// ELECTRICITY BILL CALCULATOR
// SCRIPT.JS
// =======================================

// Function to calculate electricity bill

function calculateBill() {

    // Get customer name
    let name = document.getElementById("name").value.trim();

    // Get electricity units
    let unitsInput = document.getElementById("units").value;
    let units = Number(unitsInput);

    // Validate customer name
    if (name === "") {
        alert("Please enter your name");
        return;
    }

    // Validate electricity units
    if (
        unitsInput.trim() === "" ||
        !Number.isFinite(units) ||
        units < 0
    ) {
        alert("Please enter valid electricity units");
        return;
    }

    // Initialize energy charge
    let energyCharge = 0;

    // =======================================
    // ELECTRICITY TARIFF CALCULATION
    // =======================================

    // First 100 units = Rs. 3 per unit
    // Next 100 units = Rs. 5 per unit
    // Next 100 units = Rs. 7 per unit
    // Above 300 units = Rs. 10 per unit

    if (units <= 100) {

        energyCharge = units * 3;

    } else if (units <= 200) {

        energyCharge =
            (100 * 3) +
            ((units - 100) * 5);

    } else if (units <= 300) {

        energyCharge =
            (100 * 3) +
            (100 * 5) +
            ((units - 200) * 7);

    } else {

        energyCharge =
            (100 * 3) +
            (100 * 5) +
            (100 * 7) +
            ((units - 300) * 10);

    }

    // Fixed electricity charge
    let fixedCharge = 50;

    // Calculate total bill
    let totalBill = energyCharge + fixedCharge;

    // Format amount in Indian Rupees
    const formatMoney = (amount) => {
        return "₹" + amount.toFixed(2);
    };

    // =======================================
    // DISPLAY BILL DETAILS
    // =======================================

    document.getElementById("customerName").textContent =
        "Customer Name: " + name;

    document.getElementById("unitsUsed").textContent =
        "Units Consumed: " + units + " kWh";

    document.getElementById("energyCharge").textContent =
        "Energy Charges: " + formatMoney(energyCharge);

    document.getElementById("fixedCharge").textContent =
        "Fixed Charges: " + formatMoney(fixedCharge);

    document.getElementById("totalBill").textContent =
        formatMoney(totalBill);

    // Show result section
    document.getElementById("result").style.display = "block";

}

// =======================================
// RESET CALCULATOR
// =======================================

function resetCalculator() {

    // Clear customer name
    document.getElementById("name").value = "";

    // Clear electricity units
    document.getElementById("units").value = "";

    // Hide electricity bill result
    document.getElementById("result").style.display = "none";

}

// =======================================
// END OF SCRIPT
// =======================================
