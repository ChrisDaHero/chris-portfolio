/*
 * File: strmath.c
 * Author: Chris Peña
 * Purpose: This program will take three strings one at a time with the first string
 * being an add or sub operation which will either add or subtract the following
 * two strings together and print the output. This file cannot use scanf but, it HAS
 * to use malloc or calloc!
 */

#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>


int returnVal = 0;
int firstStringSize = 0;
int secondStringSize = 0;
char *firstString = NULL;
char *secondString = NULL;
char *operation = NULL;


int whiteSpaceChecker(char *checkString) {
    /*
     * whiteSpaceChecker is used to check a string character by character whether
     * there are white spaces inside of them and if so will print an error message
     * and exit with an error code otherwise it will just return 0 and continue on.
     */
    for (int i = 0; checkString[i] != '\0'; i++) {
        if (isspace(checkString[i])) {
            fprintf(stderr, "Error: Non-integer characters in input");
            exit(1);
        }
    }
    return 0;
}

int intCheck(char *checkString) {
    /*
     * intCheck will check a string character by character whether there are only
     * integers inside of it by calling the isdigit function. If a char which is not a
     * digit is found it will print an error message and exit with code 1
     */
    while (*checkString) {
        if (!isdigit(*checkString)) {
            fprintf(stderr, "Error: Non-integer characters in input");
            exit(1);
        }
        checkString++;
    }
    return 0;
}

void getRidOfNewline(char *checkString) {
    /*
     * Takes a string and will delete the newline at the end of the string and replace it with a null
     */
    int stringlength = strlen(checkString);
    if (stringlength > 0 && checkString[stringlength - 1] == '\n') {
        checkString[stringlength - 1] = '\0';
    }
}

void stringsToInt() {
    /*
     * This function covers the integer string collection part of the program as it will call
     * getline on a string check for whitespaces at the start and end of the string, then get rid
     * of the newline at the end of it extract its length, check for whitespaces in the string and
     * check the string for integers. It will do this twice to get the first string and the second
     * string.
     */
    size_t len = 0;

    getline(&firstString, &len, stdin); // firstString has the "first number string"

    if (firstString[0] == ' ' || firstString[strlen(firstString) - 2] == ' ') {
        // checks if whitespace at beginning or end of string
        fprintf(stderr, "Error: Non-integer characters in input");
        exit(1);
    }

    getRidOfNewline(firstString);
    firstStringSize = strlen(firstString); // stores string length which will be useful later
    whiteSpaceChecker(firstString); // check to see if whitespace inside of string like in "12 12"
    intCheck(firstString); // checks if only integers are inside the string


    getline(&secondString, &len, stdin); // same as the previous string

    if (secondString[0] == ' ' || secondString[strlen(secondString) - 2] == ' ') {
        fprintf(stderr, "Error: Non-integer characters in input");
        exit(1);
    }
    getRidOfNewline(secondString);
    secondStringSize = strlen(secondString);
    whiteSpaceChecker(secondString);
    intCheck(secondString);
}


void acquireStrings() {
    /*
     * This will use getline to store a string into operation and then check
     * if it's the same as "add" or "sub" and if not will print an error
     */
    size_t len = 0;
    getline(&operation, &len, stdin); // stores the first line in operation
    getRidOfNewline(operation); // gets rid of new line to make " add" or "sub " invalid


    if (strcmp(operation, "add") != 0) {
        if (strcmp(operation, "sub") != 0) {
            fprintf(stderr, "Error: 1st line not equal to 'add' or 'sub'\n");
            exit(1);
        }
    }
}

void reverseString(char *str) {
    /*
     * Simple helper function which will reverse a string since we are adding and subtracting
     * a reversed string is very nice i.e. 120 becomes 021
     */
    int i = 0;
    int j = strlen(str) - 1;

    while (i < j) {
        char temp = str[i];
        str[i] = str[j];
        str[j] = temp;
        i++;
        j--;
    }
}

void getRidofExtraZeros(char *str) {
    /*
     * This function checks for extraneous zeroes and will shift the string over until
     * it finds a number that's not zero and the string will start there. For example
     * 0120 becomes 120
     */
    int helper1 = 0;
    int helper2 = 0;
    while (str[helper1] == '0' && str[helper1 + 1] != '\0') {
        // basically a check to make sure the number isn't just 0 cause then we'll get an error
        helper1++;
    }

    while (str[helper1] != '\0') {
        // keep shifting until we get a number that's not zero then start the string there
        str[helper2] = str[helper1];
        helper1++;
        helper2++;
    }
    str[helper2] = '\0';
}


void addandPrintThatSucker(char *biggerString, char *smallerString) {
    /*
     * If the operation is "add" this function is called which will as the name implies
     * add both string numbers together character by character and account for carries when producing the
     * total sum.
     */
    int biglength = strlen(biggerString); // biglength will always be the maxlength between both nums
    int smalllength = strlen(smallerString);
    int carry = 0;

    reverseString(biggerString); // reverse both strings since we're working backwards like in grade school
    reverseString(smallerString);

    char *str = (char *) malloc((biglength + 2) * sizeof(char));
    // size will be length of biggest string + 2 just in case
    if (str == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }

    int finalIndex = 0; // finalIndex is where the string should end when getting everything together

    for (int i = 0; i < biglength || carry; i++) {
        // loop through until "i" becomes bigger than the biggest amount of digits
        int firstNum = 0;
        int secondNum = 0;

        firstNum = biggerString[i] - '0'; // don't need to check for out of bounds in the biggerstring

        if (i < smalllength) {
            // DO need to check for out of bounds on the smaller one
            secondNum = smallerString[i] - '0';
        } else {
            secondNum = 0;
        }

        int coolTotal = firstNum + secondNum + carry; // adds carry if necessary
        carry = coolTotal / 10;
        // if number is bigger than 10 the carry would actually be something bigger than 0 and be "carried"
        str[finalIndex] = coolTotal % 10 + '0'; // turn it back into a string using ASCII
        finalIndex++; // increment what is going to be the "final index" or how long the final string is going to be
    }

    str[finalIndex] = '\0'; // makes the very end of the string a null
    reverseString(str); // reverse back and print (also free)
    printf("%s\n", str);
    free(str); // free malloc after printing the string
}


void subandPrintThatSucker(char *biggerString, char *smallerString) {
    /*
     * Pretty much the same logic as add except this only works on clear digit size differences.
     */
    int biglength = strlen(biggerString); // big carry will always be the maxlength between both nums
    int smalllength = strlen(smallerString);
    int carry = 0;

    reverseString(biggerString);
    reverseString(smallerString);


    char *str = (char *) malloc((biglength + 3) * sizeof(char)); // got to cover for malloc
    if (str == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }

    int finalIndex = 0;

    for (int i = 0; i < biglength || carry; i++) {
        int firstNum = 0;
        int secondNum = 0;

        firstNum = biggerString[i] - '0'; // don't need to check for out of bounds in the biggerstring

        if (i < smalllength) {
            secondNum = smallerString[i] - '0';
        } else {
            secondNum = 0;
        }

        int coolTotal = firstNum - secondNum - carry; // subtracts a carry if necessary

        if (coolTotal < 0) {
            // carry in subtraction is a little different involves adding 10 to make subtraction possible like in classic subtraction
            coolTotal += 10;
            carry = 1;
        } else {
            carry = 0;
        }
        str[finalIndex] = coolTotal % 10 + '0'; // turn it back into a string
        finalIndex++;
    }

    str[finalIndex] = '\0';
    reverseString(str);
    getRidofExtraZeros(str);
    printf("%s\n", str);
    free(str); // free malloc after printing the string
}


void subandPrintThatSuckerDLC(char *biggerString, char *smallerString) {
    /*
     * To account for negatives due to the numbers being the same amount of digits or even being the same number
     * entirely this DLC pack makes additional checks to ensure the correct string is printed even if the first string
     * is smaller than the second or even the same amount of digits.
     */

    int biglength = strlen(biggerString);
    int smalllength = strlen(smallerString);
    int carry = 0;

    reverseString(biggerString);
    reverseString(smallerString);


    char *str = (char *) malloc((biglength + 3) * sizeof(char)); // got to cover for malloc and negative symbol
    if (str == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }


    int finalIndex = 0;

    for (int i = 0; i < biglength || carry; i++) {
        int firstNum = 0;
        int secondNum = 0;

        firstNum = biggerString[i] - '0';

        if (i < smalllength) {
            secondNum = smallerString[i] - '0'; // here also
        } else {
            secondNum = 0;
        }

        int coolTotal = firstNum - secondNum - carry; // adds carry if necessary

        if (coolTotal < 0) {
            coolTotal += 10;
            carry = 1;
        } else {
            carry = 0;
        }
        str[finalIndex] = coolTotal % 10 + '0'; // turn it back into a string
        finalIndex++;
    }

    str[finalIndex] = '\0';
    reverseString(str);

    if (strcmp(biggerString, smallerString) == 0) {
        // if both strings were the same number no negative will just be 0
        getRidofExtraZeros(str);
        printf("%s\n", str);
        free(str);
    } else {
        // otherwise gotta put that negative sign there
        getRidofExtraZeros(str);
        printf("-%s\n", str);
        free(str); // free malloc after printing the strin
    }
}


void whatToDo() {
    /*
     * This function basically directs traffic getting rid of extra zeroes at the start of strings then
     * extracting the string sizes of both of those strings then checking the operation and if add will be
     * calling the add function and placing the bigger function first and if sub will check sizes and if the first
     * string is smaller will call the DLC function otherwise will call the regular sub function.
     */
    getRidofExtraZeros(firstString);
    getRidofExtraZeros(secondString);
    firstStringSize = strlen(firstString);
    secondStringSize = strlen(secondString);
    if (firstStringSize >= secondStringSize && strcmp(operation, "add") == 0) {
        addandPrintThatSucker(firstString, secondString);
    } else if (firstStringSize <= secondStringSize && strcmp(operation, "add") == 0) {
        addandPrintThatSucker(secondString, firstString);
    } else if (firstStringSize > secondStringSize && strcmp(operation, "sub") == 0) {
        subandPrintThatSucker(firstString, secondString);
    } else if (firstStringSize <= secondStringSize && strcmp(operation, "sub") == 0) {
        subandPrintThatSuckerDLC(secondString, firstString);
    }
}


int main(void) {
    /*
     * main will call three functions which will cover all the program requires and then lastly call the returnVal
     * ending the function. Also just in case I freed up the getline strings.
     */
    acquireStrings();
    stringsToInt();
    whatToDo();
    free(firstString);
    free(secondString);
    free(operation);
    return returnVal;
}
