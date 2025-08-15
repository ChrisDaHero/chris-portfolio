/*
 * File: changeBase.c
 * Author: Chris Peña
 * Purpose: This C file uses multiple functions to take a inital base number from 2-36 and
 * any following numbers and letters and will print line by line the unsigned longs of the
 * "changed base".
 */
#include <stdio.h>
#include <stdlib.h>
#include <ctype.h>
#include <string.h>

int returnVal = 0;                       // global return value

int letterToInt(char letter) {
    /*
     * Helper function which takes a character (which must be lowercase) and turns it into its required
     * integer counterpart. a = 10, b = 11 and so on.
     */
    int i = 10;                          // a starts with 10 so initialize here (ask ta if this is technically illegal cause of requirement
    if (letter == 'a') {
        return i;
    }
    if (letter > 'a' && letter <= 'z') { // pretty similar to converting lower to upper case instead just adding 10
        return (letter - 'a' + 10);
    }
    return -1;                            // will return 1 if not a lower case letter
}


int numStringToInt(char potentialNum) {
    /*
     * This function takes a string character and if it's an integer like "1" it will return the
     * integer version of that int.
     */
    if (potentialNum >= '0' && potentialNum <= '9') {
        return potentialNum - '0';
    }
    return -1;                                           // returns -1 if not a number
}


void changeBase() {
    /*
     * This function does the main work of taking a main integer as a base and then checks
     * additional strings and converts them into their base version. For example if you
     * type in 4 and 123 it will convert the value into 27.
     */
    int base;
    char coolString[7];                                  // spec asserts will be at most 6 long so, made coolString 7
    if (scanf("%d", &base) != 1) {                       // if first part of scan isn't a number will exit with proper error
        fprintf(stderr, "Bad base input\n");
        exit(1);
    }
    if (base < 2 || base > 36) {                         // additional check for legal size of base
        fprintf(stderr, "Bad value for base.\n");
        exit(1);
    }


    while (scanf("%s", coolString) == 1) {
        int bk = 0;                                      // is current total per horners rule
        int helper = 0;
        for (int i = 0; i< strlen(coolString); i++) {    // loops through the length of the string
            char currChar = coolString[i];
            currChar = tolower(currChar);                // doesn't do anything to ints but will lower letters
            if (letterToInt(currChar) != -1) {           // if not -1 is a letter and will call helper function!
                if (letterToInt(currChar) >= base) {     // extra check if value is greater than or equal to base
                    helper = 1;
                    break;
                }
                bk = bk * base + letterToInt(currChar);  // increases value per horner rule
            }
            else if(numStringToInt(currChar) != -1 ) {   // if passes this check increments bk per horner rule
                if (numStringToInt(currChar) >= base) {
                    helper = 1;
                    break;
                }
                bk = bk * base + numStringToInt(currChar);
            }
            else {
                helper = 1;
                break;
            }
        }

        if (helper == 1) {
            fprintf(stderr, "Not a %d base number\n", base);
            returnVal = 1;
        }
        else {
            unsigned long resultbk = (unsigned long) bk;
            printf("%lu\n", resultbk);
        }
    }
}


int main(void) {
    changeBase();
    return returnVal;
}
