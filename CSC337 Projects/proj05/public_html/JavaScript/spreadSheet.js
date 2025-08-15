/*
    Author: Chris Peña
    This javascript file will contain all the necessary code to make all the
    programmable actions possible for the spreadsheet.
 */

const currSelectedCell = document.getElementById("selectedCell");
const updateButton = document.getElementById("saveButton");
const totalAmount = document.getElementById("totalSum");
let xHelper = 0;
let yHelper = 0;

function updateSelectedCell(cellX, cellY){
    /**
     * updateSelectedCell is called everytime one of the cells are clicked setting the text content to the
     * specific cell to let the person using the website know they can write into a cell.
     */
    currSelectedCell.textContent = "( " + cellX + ", " + cellY + ")";
    xHelper = cellX - 1;  // indexing starts at zero so our helpers will be suptracted by one
    yHelper = cellY - 1;
}


function updateCellandSums(){
    /**
     * This function will cover all the updates to the cell, row sum , column sum and total sum once called.
     */
    let val = document.getElementById("inputNum")
    // first update the value of the given cell!
    let currRow = document.getElementById("Datatable").rows[xHelper];   // will index into the x val
    currRow.cells[yHelper].textContent = val.value;

    // next lets update the col sums
    let columnRows = document.getElementById("colSums").rows[0];        // coulmunRows only has one row so making it zero here is fine
    for (let i = 0; i < 3; i++){
        let total = 0;
        for (let j = 0; j < 3; j++)
        {
            let tableRow = document.getElementById("Datatable").rows[j];
            if (tableRow.cells[i].textContent !== "?"){
                total += parseInt(tableRow.cells[i].textContent)
            }
        }
        columnRows.cells[i + 1].textContent = total;
    }

    // next lets update the row sums
    for (let i = 0; i < 3; i++){
        let rowRows = document.getElementById("rowSums").rows[i + 1];     // multiple rows so have to keep incrementing
        let total = 0;
        for (let j = 0; j < 3; j++)
        {
            let tableRow = document.getElementById("Datatable").rows[i];
            if (tableRow.cells[j].textContent !== "?"){
                total += parseInt(tableRow.cells[j].textContent);
            }
        }
        rowRows.cells[0].textContent = total;
    }

    // finally just update the sums for the whole table
    let finalTotal = 0;
    for (let i = 0; i < 3; i++) {
        for (let j = 0; j < 3; j++) {
            let tableRow = document.getElementById("Datatable").rows[i];
            if (tableRow.cells[j].textContent !== "?") {
                finalTotal += parseInt(tableRow.cells[j].textContent);
            }
        }

    }
    totalAmount.textContent = finalTotal.toString();
}

updateButton.onclick = () => {
    /**
     * Simple onclick will call the updateCellandSums function for the spreadsheet
     */
    updateCellandSums();
}