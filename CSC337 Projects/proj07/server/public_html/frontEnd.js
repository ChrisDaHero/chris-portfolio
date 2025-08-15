/**
 * Author: Chris Peña
 * File: frontEnd.js
 * This file will be the frontend code which will make our website page have functionality!!!
 * To achieve this must use XMLHttpRequest to make asynchronous requests from the client and fetch content from
 * the server without refreshing page or changing the URL!
 */



function setupRequest(){
    /*
    setupRequest is the core function which will handle all the frontEnd functionality.
    Will make a new XMLHttpRequest when called and set the response text in the right places
    depending on status of call, language text, etc.
     */
    var httpRequest = new XMLHttpRequest();
    if (!httpRequest){
        alert('Error');
        return false;
    }

    httpRequest.onreadystatechange = () => {
        if (httpRequest.readyState === XMLHttpRequest.DONE){
            if (httpRequest.status === 200){
                document.getElementById("input2").value = httpRequest.responseText; // set the second text box to the responseText
            }
            else {document.getElementById("input2").value = '?'; // otherwise question mark
            }
        }
    };

    let coolWord = document.getElementById("input1").value.trim(); // in case whitespace at start or end gotta trim value
    let modifiedWord = coolWord.replaceAll(' ', '+');  // the replaceAll function replaces all spaces with plus signs to fit how the server requires + signs inbetween words.

    // all types of requests and sends depending on the languages picked
    if (document.getElementById("select1").value === "English" && document.getElementById("select2").value === "Spanish"){
        let url = '/translate/e2s/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }

    else if (document.getElementById("select1").value === "Spanish" && document.getElementById("select2").value === "English"){
        let url = '/translate/s2e/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }

    else if (document.getElementById("select1").value === "English" && document.getElementById("select2").value === "German"){
        let url = '/translate/e2g/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }

    else if (document.getElementById("select1").value === "German" && document.getElementById("select2").value === "English"){
        let url = '/translate/g2e/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }

    else if (document.getElementById("select1").value === "German" && document.getElementById("select2").value === "Spanish"){
        let url = '/translate/g2s/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }

    else if (document.getElementById("select1").value === "Spanish" && document.getElementById("select2").value === "German"){
        let url = '/translate/s2g/' + modifiedWord;
        httpRequest.open('GET', url);
        httpRequest.send();
    }
}

// Three different types of oninput which will call the setupRequest function
let textBox = document.getElementById("input1");
let selector1 = document.getElementById("select1");
let selector2 = document.getElementById("select2");


textBox.oninput = () => {
    setupRequest();
}

selector1.onchange = () => {
    setupRequest();
}

selector2.onchange = () => {
    setupRequest();
}





