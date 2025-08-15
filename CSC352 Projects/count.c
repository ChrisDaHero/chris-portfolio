/*
 * File: count.c
 * Author: Chris Peña
 * Purpose: This file will utilize malloc to count the amount of times
 * a number appears in a series of numbers inputted from the console.
 */
#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>


int returnVal = 0; // global returnValue


void sortMyNums(int arr[], int length) {
    /*
     * sortMyNums is a helpful sorting method which takes an array
     * (which is our malloc) and the length of said malloc and will
     * sort them from smallest to largest number
     */
    for (int i = 0; i < length; i++) {
        for (int j = 0; j < length - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}


void countDat() {
    /*
     * countDat is where the majority of work is done to calculate
     * the amount of times a number appears by first taking a scanf
     * of the amount of numbers which will appear then an additional
     * scanf which takes in additional numbers until it fills the space
     * in the malloc num array. Once the numbers are "put away" the
     * sorting function sorts the malloc and then a for loop counts
     * and prints each number and the times it appears! Finally like
     * a professional the malloc must be freed to prevent data leaks.
     */
    int amountOfNum; // establish the amount of nums
    int currNum;
    int loopAmount = 0;


    if (scanf("%d", &amountOfNum) != 1) {
        // checks for improper nums
        fprintf(stderr, "Bad or no number entered\n");
        exit(1);
    }


    if (amountOfNum < 1) {
        fprintf(stderr, "The size is not a positive number\n");
        exit(1);
    }


    int *numArray = (int *) malloc(amountOfNum * sizeof(int)); // allocates malloc space
    if (numArray == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }


    while (loopAmount < amountOfNum) {
        // checks each number if valid
        if (scanf("%d", &currNum) != 1) {
            fprintf(stderr, "Input was not %d integer", amountOfNum);
            free(numArray);
            exit(1);
        }
        numArray[loopAmount] = currNum;
        loopAmount++;
    }


    sortMyNums(numArray, amountOfNum); // sort the malloc and count the times number appears
    int count = 1;
    for (int i = 0; i < amountOfNum; i++) {
        int input_value = numArray[i];
        if (numArray[i] == numArray[i + 1]) {
            count += 1;
        } else {
            printf("%d %d\n", input_value, count);
            count = 1;
        }
    }
    free(numArray);
}


int main(void) {
    countDat();
    return returnVal;
}
