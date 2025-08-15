/*
 * File: rotate.c
 * Author: Chris Peña
 * Purpose: This file will take a number dictating how many numbers
 * will exist then the following will be the numbers and then a last number
 * dictating how much that number should be shifted when being printed out.
 */

#include <stdio.h>
#include <stdlib.h>
int returnVal = 0;

void shiftingPowa(int arr[], int shiftAmount, int totalnumbers) {
    /*
     * Helper method which takes an array shift amount and number amount
     * and depending on the shift amount will shift the numbers around
     * a certain amount (left or right).
     */
    if (shiftAmount >= 0) {    // if shiftAmount is greater than equal 0 shift right
        for (int i = 0; i < shiftAmount; i++) {
            int temp = arr[totalnumbers - 1];
            for (int j = (totalnumbers - 2); j >= 0; j--) {
                arr[j + 1] = arr[j];
            }
            arr[0] = temp;
        }
    } else {                   // otherwise will shift left!
        shiftAmount = abs(shiftAmount);
        for (int j = 0; j < shiftAmount; j++) {
            int temp = arr[0];
            for (int i = 0; i < (totalnumbers - 1); i++) {
                arr[i] = arr[i + 1];
            }
            arr[totalnumbers - 1] = temp;
        }
    }
}


void rotate() {
    int amountofNum;
    int currNum;
    int loopAmount = 0;
    int shiftAmount;

    if (scanf("%d", &amountofNum) != 1) {
        fprintf(stderr, "Error in inputing vector.\n");
        exit(1);
    }

    if (amountofNum < 1) {
        fprintf(stderr, "Vector size is not positive\n");
        exit(1);
    }

    int *numArray = (int *) malloc(amountofNum * sizeof(int));
    if (numArray == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }

    while (loopAmount < amountofNum) {
        if (scanf("%d", &currNum) != 1) {
            fprintf(stderr, "Input was not %d integer", amountofNum);
            free(numArray);
            exit(1);
        }
        numArray[loopAmount] = currNum;
        loopAmount++;
    }

    if (scanf("%d", &shiftAmount) != 1) {
        fprintf(stderr, "Error in inputing rotation");
        exit(1);
    }


    shiftingPowa(numArray, shiftAmount, amountofNum);
    for (int i = 0; i < amountofNum; i++) {
        printf("%d ", numArray[i]);
    }
    printf("\n");
    free(numArray);
}


int main() {
    rotate();
    return returnVal;
}
