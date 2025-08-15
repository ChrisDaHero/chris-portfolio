/*
 * File: myScanner
 * Author: Chris Peña
 * Purpose: Will implement a function get_token() that will take an input
 * from stdin, discard any comments and whitespace and identify and tokenize based on the patters given.
 *
 * Things to fix/look out for: Newline characters count as whitespace and need to have you continue
 * on from there, keyword needs to have a space at the end
 * for example int integer = 0 needs to be int integer = 0
 */


#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "scanner.h"

int line_number = 1;
char *coolptr = NULL; // will be the pointer to the current character from stdin
char *lexeme = NULL; // will point to the current lexeme
Token currentToken;
char *fullinput = NULL; // is the entire input of characters which getline will recieve
size_t len = 0;

void checkComment() {
    /*
     * Will check if at the start of a comment and if so keep incrementing ptr until we leave it!
     */
    if (*coolptr == '/' && *(coolptr + 1) == '*') {
        coolptr += 2; // will be officially our initial /* so we have to continuously ignore unitl we reach */
        while (!(*coolptr == '*' && *(coolptr + 1) == '/')) {
            // keep incrementing until we find */
            coolptr++;
        }
        coolptr += 2; // need to exit */ commment
    }
}

int keywordDetector() {
    /*
     * Will as the name implies detect if a keyword is found and return the token and lexeme
     */
    if (isalpha(*coolptr)) {
        if (*coolptr == 'r' && (*(coolptr + 1) == 'e') && (*(coolptr + 2) == 't') && (*(coolptr + 3) == 'u') &&
            (*(coolptr + 4) == 'r') && *(coolptr + 5) == 'n') {
            if (isspace(*(coolptr + 6)) || *(coolptr + 6) == ';') {
                // added slight modification to the code allowing return; and return ; to both be valid
                currentToken = kwRETURN;
                lexeme = "return";
                coolptr += 6; // moves ptr out of return statement and into whitespace
                return currentToken;
            }
        }

        if (*coolptr == 'w' && (*(coolptr + 1) == 'h') && (*(coolptr + 2) == 'i') && (*(coolptr + 3) == 'l') &&
            (*(coolptr + 4) == 'e')) {
            if (isspace(*(coolptr + 5))) {
                currentToken = kwWHILE;
                lexeme = "while";
                coolptr += 5; // moves ptr out of return statement and into whitespace
                return currentToken;
            }
        }

        if (*coolptr == 'e' && (*(coolptr + 1) == 'l') && (*(coolptr + 2) == 's') && (*(coolptr + 3) == 'e')) {
            if (isspace(*(coolptr + 4))) {
                currentToken = kwELSE;
                lexeme = "else";
                coolptr += 4; // move ptr out of else
                return currentToken;
            }
        }

        if (*coolptr == 'i' && (*(coolptr + 1) == 'n') && (*(coolptr + 2) == 't')) {
            if (isspace(*(coolptr + 3))) {
                currentToken = kwINT;
                lexeme = "int";
                coolptr += 3; // move ptr out of int into whitespace
                return currentToken;
            }
        }

        if (*coolptr == 'i' && (*(coolptr + 1) == 'f')) {
            if (isspace(*(coolptr + 2))) {
                currentToken = kwIF;
                lexeme = "if";
                coolptr += 2; // move ptr out of if into white space
                return currentToken;
            }
        }
    }
    return -200; // will return -200 if a keyword was not found
}

int identifierDetector() {
    char wordBuffer[4095] = ""; // establishes the string for ID

    if (isalpha(*coolptr)) {
        // will step into loop if the first character of the ID is found and is a letter
        while (isalnum(*coolptr) || *coolptr == '_') {
            strncat(wordBuffer, coolptr, 1);
            coolptr++;
        }
        currentToken = ID;
        lexeme = strdup(wordBuffer); // copies buffer into lexeme string
        return currentToken;
    }
    return -200; // will return -200 if a keyword was not found
}

int integerConstantDetector() {
    /*
     * will check if the current char is a number and if so keep checking if part of a
     * bigger number then return the token and lexeme
     */
    char numBuffer[4095] = ""; // establishes string for lexeme

    if (isdigit(*coolptr)) {
        // if a digit is detected initially
        while (isdigit(*coolptr)) {
            // concatenate current number char into numbuffer
            strncat(numBuffer, coolptr, 1);
            coolptr++;
        }
        currentToken = INTCON;
        lexeme = strdup(numBuffer);
        return currentToken;
    }
    return -200; // will return -200 if a keyword was not found
}


int get_token() {
    /*
     *
     */

    char undefinedBuffer[4095] = ""; // a buffer dedicated to any undefined stuff like !@#$%^& etc.


    if (fullinput == NULL) {
        // check if the line is new for scanner driver to scan through
        ssize_t theline = getline(&fullinput, &len, stdin); // getline if it is a new line
        if (theline == -1) {
            // added a check if line is invalid/NULL and if so will return EOF preventing potential crashes
            return EOF;
        }
        coolptr = fullinput; // ptr location created for string which will be at start of line
    }


    while (*coolptr != '\0') {
        if (isspace(*coolptr)) {
            if (*coolptr == '\n') {
                // if a newline is detected we have to call getline again so we NULL the fullinput to get more from getline
                fullinput = NULL;
                line_number++; // will increment line number when find new line
                return get_token();
            }
            coolptr++; // we are going to peek a little
            continue;
        }

        if (*coolptr == '/' && *(coolptr + 1) == '*') {
            coolptr += 2;
            for(;;) {
                if (*coolptr == '\0') {
                    free(fullinput);
                    ssize_t theline = getline(&fullinput, &len, stdin);
                    if (theline == -1) {
                        return EOF;
                    }
                    coolptr = fullinput;
                    continue;
                }
                if (*coolptr == '\n') {
                    line_number++;
                }

                if (*coolptr == '*' && *(coolptr + 1) == '/') {
                    coolptr += 2;
                    break;
                }
                coolptr++;
            }
            continue;
        }
        break;
    }


    if (!isspace(*coolptr)) {
        // the three detectors will check if -200 is returned
        if (keywordDetector() != -200) {
            return currentToken;
        }


        if (identifierDetector() != -200) {
            return currentToken;
        }


        if (integerConstantDetector() != -200) {
            return currentToken;
        }


        /* following will be checks for single character stuff */
        if (*coolptr == '(') {
            currentToken = LPAREN;
            lexeme = "(";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == ')') {
            currentToken = RPAREN;
            lexeme = ")";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '{') {
            currentToken = LBRACE;
            lexeme = "{";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '}') {
            currentToken = RBRACE;
            lexeme = "}";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == ',') {
            currentToken = COMMA;
            lexeme = ",";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == ';') {
            currentToken = SEMI;
            lexeme = ";";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '=') {
            // check if additional = is after this one if so is opEQ
            if (*(coolptr + 1) == '=') {
                currentToken = opEQ;
                lexeme = "==";
                coolptr++; // requires an additional increment due to being two characters
                coolptr++; // finished go to next character
                return currentToken;
            }
            // otherwise is regular assg
            currentToken = opASSG;
            lexeme = "=";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '!') {
            if (*(coolptr + 1) == '=') {
                coolptr++; // same as == requires an additional increment
                coolptr++; // finished go to next character
                currentToken = opNE;
                lexeme = "!=";
                return currentToken;
            }
            // otherwise regular logical not
            currentToken = UNDEF;
            lexeme = "!";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '>') {
            if (*(coolptr + 1) == '=') {
                coolptr++; // same deal additional increment
                currentToken = opGE;
                lexeme = ">=";
                coolptr++;
                return currentToken;
            }
            currentToken = opGT;
            lexeme = ">";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '<') {
            if (*(coolptr + 1) == '=') {
                coolptr++; // same deal increment cause of extra thing
                currentToken = opLE;
                lexeme = "<=";
                coolptr++;
                return currentToken;
            }
            currentToken = opLT;
            lexeme = "<";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '&') {
            if (*(coolptr + 1) == '&') {
                coolptr++; // same deal increment cause of extra thing
                currentToken = opAND;
                lexeme = "&&";
                coolptr++; // finished go to next character
                return currentToken;
            }
            currentToken = UNDEF;
            lexeme = "&";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '|') {
            if (*(coolptr + 1) == '|') {
                coolptr++; // same deal increment cause of extra thing
                currentToken = opOR;
                lexeme = "||";
                coolptr++; // finished go to next character
                return currentToken;
            }
            currentToken = UNDEF;
            lexeme = "undefined";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '+') {
            currentToken = opADD;
            lexeme = "+";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '-') {
            currentToken = opSUB;
            lexeme = "-";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '*') {
            currentToken = opMUL;
            lexeme = "*";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (*coolptr == '/') {
            currentToken = opDIV;
            lexeme = "/";
            coolptr++; // finished go to next character
            return currentToken;
        }

        if (!isspace(*coolptr)) {
            // for any and all undefined chars
            strncat(undefinedBuffer, coolptr, 1);
            lexeme = strdup(undefinedBuffer);
            currentToken = UNDEF;
            coolptr++;
            return currentToken;
        }
        coolptr++;
    }
    return EOF;
}

