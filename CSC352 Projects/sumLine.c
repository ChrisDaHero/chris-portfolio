/*
 * File: sumLine.c
 * Author: Chris Peña
 * This file will read in a line and sum the numbers in that line and print it to stdout.
 */

#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>


int returnVal = 0;
char *stringOfNum = NULL;

int emptyLineCheck(char *line) {
    /*
     * Helper function which will go through a line character by character and will set helper to zero and return it
     * if a value that isn't a space is found and will return 1 otherwise.
     */
    int helper = 1;
    for (int i = 0; line[i] != '\0'; i++) {
        if (!isspace(line[i])) {
            helper = 0;
            break;
        }
    }
    return helper;
}


int negativeAndCharCheck(char *line) {
    /*
     * Helper function which will check a whole line for characters that aren't valid i.e. negatives and
     * characters that aren't numbers and return a helper depending on if an invalid character was found.
     */
    int helper;
    while (*line) {
        if (isspace(*line) || isdigit(*line)) {
            line++;
            continue;
        }
        helper = 1;
        return helper;
    }
    helper = 0;
    return helper;
}


void gettheLine_Add() {
    /*
     * This function will go through lines one by one check if empty or if invalid characters are found and
     * otherwise iterate through them with sscanf making sure to add numbers to a total sum which will be printed.
     */
    int totalSum = 0;
    int lineNum;
    char *ptr;
    size_t len = 0;

    while (getline(&stringOfNum, &len, stdin) != EOF) {
        // will get line until not possible
        if (emptyLineCheck(stringOfNum) == 1) {
            fprintf(stderr, "Empty Line\n");
            returnVal = 1;
            continue;
        }

        if (negativeAndCharCheck(stringOfNum) == 1) {
            fprintf(stderr, "Invalid Value Found\n");
            returnVal = 1;
            continue;
        }

        ptr = stringOfNum; // ptr location established to be the string
        while (sscanf(ptr, "%d", &lineNum) == 1) {
            totalSum += lineNum;

            for (; ; ptr++) {
                // no initialization or test-condition required for loop as these were covered earlier
                if (isspace(*ptr)) {
                    // keep looping if in a space inside the line
                    continue;
                }
                if (isdigit(*ptr)) {
                    // if currently in a digit have to keep incrementing pointer within the digit to account for how pointer works in sscanf
                    while (isdigit(*ptr)) {
                        ptr++;
                    }
                }
                break; // once in a new number break and will increment that number
            }
        }
        printf("%d\n", totalSum);
        totalSum = 0;
    }
}


int main() {
    /*
     * Standard main, will run the gettheLine_Add() function and return the returnVal which checks if errors were
     * encountered.
     */
    gettheLine_Add();
    return returnVal;
}
