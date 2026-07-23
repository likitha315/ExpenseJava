let expenses = [];

function addExpense() {

    let category =
        document.getElementById("category").value;

    let amount =
        document.getElementById("amount").value;

    let date =
        document.getElementById("date").value;

    if (category === "" || amount === "" || date === "") {

        alert("Please fill all fields");

        return;
    }

    let expense = {

        category: category,

        amount: Number(amount),

        date: date
    };

    expenses.push(expense);

    document.getElementById("category").value = "";

    document.getElementById("amount").value = "";

    document.getElementById("date").value = "";

    displayExpenses();
}


function displayExpenses() {

    let expenseList =
        document.getElementById("expenseList");

    let searchText =
        document.getElementById("search")
        .value
        .toLowerCase();

    expenseList.innerHTML = "";

    expenses.forEach((expense, index) => {

        if (
            expense.category
                .toLowerCase()
                .includes(searchText)
        ) {

            let row = `

                <tr>

                    <td>
                        ${expense.category}
                    </td>

                    <td>
                        ₹${expense.amount}
                    </td>

                    <td>
                        ${expense.date}
                    </td>

                    <td>

                        <button
                            class="delete-btn"
                            onclick="deleteExpense(${index})">

                            Delete

                        </button>

                    </td>

                </tr>

            `;

            expenseList.innerHTML += row;
        }

    });

    updateSummary();
}


function deleteExpense(index) {

    expenses.splice(index, 1);

    displayExpenses();
}


function updateSummary() {

    let total = 0;

    expenses.forEach(expense => {

        total += expense.amount;

    });

    document.getElementById("totalAmount")
        .innerText = "₹" + total;

    document.getElementById("expenseCount")
        .innerText = expenses.length;
}