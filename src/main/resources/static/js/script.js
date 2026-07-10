async function addPart() {

    const part = {
        name: document.getElementById("name").value,
        category: document.getElementById("category").value,
        price: parseFloat(document.getElementById("price").value)
    };

    const response = await fetch("/parts", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(part)
    });

    if (response.ok) {

        alert("Part Added Successfully!");

        document.getElementById("name").value = "";
        document.getElementById("category").value = "";
        document.getElementById("price").value = "";

        loadParts();

    } else {

        const error = await response.json();
        alert(error.message);

    }
}

async function loadParts() {

    const response = await fetch("/parts");
    const data = await response.json();

    let output = "";

    data.forEach(part => {

        output += `
            <div class="card">

                <h3>${part.name}</h3>

                <p><b>ID:</b> ${part.id}</p>

                <p><b>Category:</b> ${part.category}</p>

                <p><b>Price:</b> ₹${part.price}</p>

                <button onclick="updatePart(${part.id})">
                    Update
                </button>

                <button onclick="deletePart(${part.id})">
                    Delete
                </button>

            </div>
        `;

    });

    document.getElementById("result").innerHTML = output;
}

async function updatePart(id) {

    const name = prompt("Enter new Part Name:");
    if (name == null) return;

    const category = prompt("Enter new Category:");
    if (category == null) return;

    const price = prompt("Enter new Price:");
    if (price == null) return;

    const part = {
        name: name,
        category: category,
        price: parseFloat(price)
    };

    const response = await fetch("/parts/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(part)
    });

    if (response.ok) {

        alert("Part Updated Successfully!");

        loadParts();

    } else {

        const error = await response.json();
        alert(error.message);

    }
}

async function deletePart(id) {

    if (!confirm("Are you sure you want to delete this part?")) {
        return;
    }

    const response = await fetch("/parts/" + id, {
        method: "DELETE"
    });

    if (response.ok) {

        alert("Part Deleted Successfully!");

        loadParts();

    } else {

        const error = await response.json();
        alert(error.message);

    }
}

async function calculatePrice() {

    const partId = document.getElementById("partId").value;

    const response = await fetch("/pricing", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            partId: parseInt(partId)
        })

    });

    const data = await response.json();

    if (response.ok) {

        document.getElementById("priceResult").innerHTML =
            "Final Price : ₹" + data.finalPrice;

    } else {

        alert(data.message);

    }
}