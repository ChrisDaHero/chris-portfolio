/**
 * Author: Chris Peña
 * File: translator.js
 * This file will simulate an API which simulates an application
 * which translates one language to another those being English, Spanish
 * and German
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
        if (line.startsWith('#')) {    // .startsWith function really useful for ignoring first couple lines
            continue;
        }
        const splitline = line.split('\t');    // split line at the tab
        let englishWord = splitline[0].toLowerCase().trim(); // got to make english word lower case just in case
        let spanishWord = splitline[1].split('[')[0].toLowerCase().trim(); // have to process word and get rid of bracket detailing if its a noun etc. also make it lower case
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
    const http = require('http');
    const hostname = '127.0.0.1';  // local server
    const translationCodes = ['e2s', 's2e', 'e2g', 'g2e', 'g2s', 's2g'];
    const port = 3000;  // on macOS so might be using port 3000
    const coolServer = http.createServer((req, res) => {
        let coolString = "";
        const urlSplit = req.url.split('/');   // req.url gets you the url then we can split it at the slash
        if (req.url === '/favicon.ico')  // ignore favicon had this showing up and ruining my results
        {
            res.end();
            return;
        }

        if (urlSplit[1] !== 'translate') {
            res.statusCode = 404;
            res.end('Need to have translate in request');
            return;
        }

        if (urlSplit[2])  
        {
            let helper = 0;
            for (let i = 0; i < translationCodes.length; i++) {
                if (urlSplit[2] === translationCodes[i]) {
                    helper = 1;
                }

            }
            if (helper === 0) {
                res.statusCode = 404;
                res.end("Need valid translation code");
                return;

            }

        }

        if (urlSplit[3]) {
            const translatedString = urlSplit[3];
            const currCode = urlSplit[2];
            const processedString = translatedString.split('+')

            // switch statement time I don't want a million if statements
            switch (currCode) {
                case 'e2s':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += englishToSpanishDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
                case 's2e':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += spanishToEnglishDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
                case 'e2g':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += englishToGermanDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
                case 'g2e':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += germanToEnglishDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
                case 'g2s':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += germanToSpanishDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
                case 's2g':
                    for (let i = 0; i < processedString.length; i++) {
                        coolString += spanishToGermanDictionary[processedString[i]];
                        coolString += " "
                    }
                    break;
            }

        } else {
            res.statusCode = 404;
            res.end("Error in writing translation");
            return;
        }

        res.setHeader('Content-Type', 'text/plain');     // standard header and end
        res.statusCode = 200;
        res.end(coolString)
    })

    coolServer.listen(port, hostname, () => {
        console.log(`Server running at http://${hostname}:${port}/`)
    });
}


init_dictionaries().then(() => {
    /*
    Since init_dictionaries was async need to call it with .then and then
    call init_webserver().
     */
    init_webserver();
    console.log("Translate server ready.")
});
