/**
 * Author: Chris Peña
 * File: translator.js
 * This file will simulate an API which simulates an application
 * which translates one language to another those being English, Spanish
 * and German. Now with Express flavor!!!
 */


let englishToSpanishDictionary = {};   // covers e2s
let spanishToEnglishDictionary = {};   // covers s2e
let englishToGermanDictionary = {};    // covers e2g
let germanToEnglishDictionary = {};    // covers g2e
let germanToSpanishDictionary = {};    // covers g2s
let spanishToGermanDictionary = {};    // covers s2g
const fs = require('fs');
const readline = require('readline');

async function init_dictionaries() {
    /*
    init_dictionaries will read from the Spanish then the German text files line by line using an async function and
    set up the dictionaries for that particular language.
     */
    const spanishtxt = fs.createReadStream('Spanish.txt')
    const rl = readline.createInterface({
        input: spanishtxt,
        crlfDelay: Infinity
    });
    for await (const line of rl) {
        if (line.startsWith('#')) {    // .startsWith function really useful for ignoring first couple lines which all start with "#"
            continue;
        }
        const splitline = line.split('\t');    // split line at the tab
        let englishWord = splitline[0].toLowerCase().trim(); // got to make english word lower case just in case
        let spanishWord = splitline[1].split('[')[0].toLowerCase().trim(); // have to process word and get rid of bracket detailing if its a noun etc. also make it lower case and trim just in case
        englishToSpanishDictionary[englishWord] = spanishWord; // makes a key value pair for english to spanish
        spanishToEnglishDictionary[spanishWord] = englishWord; // makes a key value pair for spanish to english
    }

    const germantxt = fs.createReadStream('German.txt')     // do same as spanishtxt
    const rl2 = readline.createInterface({
        input: germantxt,
        crlfDelay: Infinity
    })
    for await  (const line of rl2) {
        if (line.startsWith('#')) {    // .startsWith function really useful for ignoring first couple lines
            continue;
        }
        let splitline2 = line.split('\t');
        let englishWord = splitline2[0].toLowerCase().trim();
        let germanWord = splitline2[1].split('[')[0].split('(')[0].toLowerCase().trim();
        englishToGermanDictionary[englishWord] = germanWord; // makes key value pairs for english to german and vice versa
        germanToEnglishDictionary[germanWord] = englishWord;
    }

    for (const englishWord in englishToSpanishDictionary) {    // check each word in englishToSpanishDictioanry since its already made and mapped
        if (englishToGermanDictionary[englishWord]) {          // if word exists
            spanishToGermanDictionary[englishToSpanishDictionary[englishWord]] = englishToGermanDictionary[englishWord].replace("/n", " ");  // noticed newlines slip through so this gets rid of them
            germanToSpanishDictionary[englishToGermanDictionary[englishWord]] = englishToSpanishDictionary[englishWord].replace("/n", " ");
        }
    }
}

function init_webserver() {
    /*
    Will as the name implies initialize the webserver but now using express to get it
    done!
     */
    const express = require('express');
    const app = express();
    const hostname = "localhost";  // local server
    const port = 3000;  // on macOS so might be using port 3000

    app.get("/translate/e2s/:word",
        function(req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += englishToSpanishDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        });

    app.get("/translate/s2e/:word",
        function (req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += spanishToEnglishDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        })

    app.get("/translate/e2g/:word",
        function (req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += englishToGermanDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        })

    app.get("/translate/g2e/:word",
        function (req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += germanToEnglishDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        })

    app.get("/translate/g2s/:word",
        function (req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += germanToSpanishDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        })

    app.get("/translate/s2g/:word",
        function (req, res){
        let processedString = req.params.word.split("+");
        let coolString = "";
        for (let i = 0; i < processedString.length; i++){
            coolString += spanishToGermanDictionary[processedString[i]];
            coolString += " ";
        }
        res.end(coolString);
        res.status(200);
        })

    app.use(express.static("public_html"))


    app.listen(port, hostname, () => {
        console.log(`Server running at http://${hostname}:${port}/`)
    });
}


init_dictionaries().then(() => {
    init_webserver();
    console.log("Translate server ready.")
});
