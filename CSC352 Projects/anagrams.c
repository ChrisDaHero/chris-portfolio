/*
 * File: anagrams.c
 * Author: Chris Peña
 * Purpose: This C file will use multiple functions to take a word and print out all words
 * that are anagrams of that first word line by line!
 */

#include <stdio.h>
#include <ctype.h>
#include <stdlib.h>
#include <string.h>

int errorVal = 0;

int validityCheck(char word[]) {
    /*
     * This function takes a string and checks each letter to see if there are any non-
     * alphabetical objects like numbers or characters like *@#$%^ etc.
     */
    for (int i = 0; word[i] != '\0'; i++) {
        if (!isalpha(word[i])) {
            return 1;
        }
    }
    return 0;
}

void sortString(char word[]) {
    /*
     * Since letters in C have values to them as characters this function will use a
     * bubble sort to sort lowercase letters by value until sorted into one string.
     * This is done to account for duplicate letters in a string when comparing strings.
     */
    int length = strlen(word);
    for (int i = 0; i < length; i++) {
        for (int j = 0; j < length - i - 1; j++) {
            if (word[j] > word[j + 1]) {
                char temp = word[j];
                word[j] = word[j + 1];
                word[j + 1] = temp;
            }
        }
    }
}


void upper_to_lower(char word[]) {
    /*
     * This helpful function will take a string and make them all lowercase letters.
     */
    for (int i = 0; word[i] != '\0'; i++) {
        if (word[i] >= 'A' && word[i] <= 'Z') {
            word[i] = word[i] - 'A' + 'a';
        }
    }
}


void anagrams() {
    /*
     * This is the final function which will loop through multiple inputed strings and print out
     * any which are anagrams of the original imputed word.
     */
    char anagramInputs[64];                         // assumes each input string is atleast 64 chars
    char coolFirstWord[64];                         // this protects against overflow
    scanf("%s", coolFirstWord);
    if (validityCheck(coolFirstWord) == 1) {
        fprintf(stderr,"Bad first string\n");       // will exit with error code one if there is a bad base word
        exit(1);
    }
    printf("%s\n", coolFirstWord);                  // covers the printing of the first word in general
    upper_to_lower(coolFirstWord);                  // you don't really need that first word again in uppercase
    while (scanf("%s", anagramInputs) == 1) {
        // starts the loop for the whole thingy
        if (validityCheck(anagramInputs) == 1) {   // checks if word has no good character and responds
            fprintf(stderr,"Bad Input ... non-alphabetical character\n");
            errorVal = 1;
        }
        char littleCopy[64];
        strcpy(littleCopy, anagramInputs);         // strcpy is in the allowed functions (check functionList)
        upper_to_lower(littleCopy);

        if (strlen(littleCopy) == strlen(coolFirstWord)) { // if have same amount of letters
            sortString(coolFirstWord);
            sortString(littleCopy);
            if (strcmp(littleCopy, coolFirstWord) == 0) {
                printf("%s\n", anagramInputs);
            }
        }
    }
}


int main(void) {
    /*
     * Standard main function calls anagrams and returns 0;
     */
    anagrams();
    return errorVal;

}
