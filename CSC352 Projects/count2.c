/*
 * File: count2.c
 * Author: Chris Peña
 * This file will similarly like the first count, count the times an integer appears but with
 * the caveat that we don't know how many numbers will show up so we have to use a linked list
 * struct and resize given the inputs to be able to return the times a number is found!
 */

#include <stdio.h>
#include <stdlib.h>
int returnVal = 0;

struct coolNode {
    /*
     *  Struct for the linked list is created here and affectionately called coolNode
     */
    int currNum; // standard creation of a node for a linked list in C
    struct coolNode *next;
};


struct coolNode *list_head = NULL; // establishes it points!

void count_Print_List() {
    /*
     * count_Print_List goes through a linked list and will increment count if the current number the pointer is
     * pointing to is the same as the current number the next number is pointing to. It will keep incrementing
     * until it finds a number that is not the same then print itself and the times it appeared. It will do this
     * for all the values in the linked list.
     */
    struct coolNode *ptr = list_head;
    int count = 1;
    while (ptr != NULL && ptr->next != NULL) {
        if (ptr->currNum == ptr->next->currNum) {
            count++;
        } else {
            printf("%d %d\n", ptr->currNum, count);
            count = 1;
        }
        ptr = ptr->next;
    }
    if (ptr != NULL) {
        printf("%d %d\n", ptr->currNum, count);
    }
}


void sort_list() {
    /*
     * Will sort the numbers in the linked list from smallest to largest!
     */
    struct coolNode *ptr1, *ptr2;
    int temp;

    for (ptr1 = list_head; ptr1 != NULL; ptr1 = ptr1->next) {
        for (ptr2 = ptr1->next; ptr2 != NULL; ptr2 = ptr2->next) {
            if (ptr1->currNum > ptr2->currNum) {
                // have to point to the value also compares if ptr1 is greater
                temp = ptr1->currNum;
                ptr1->currNum = ptr2->currNum;
                ptr2->currNum = temp;
            }
        }
    }
}




struct coolNode *countNode() {
    /*
     * countNode reads in integers from stdin and adds it to the list.
     * Will return a pointer to the linked list node for that integer, null otherwise.
     */
    struct coolNode *tmpnode;
    int currNum = 0;
    int validityStatus = scanf("%d", &currNum);

    if (validityStatus == EOF) {
        return NULL;
    }


    if (validityStatus != 1) {
        fprintf(stderr, "Error: Non-integer characters in input\n");
        exit(1);
    }

    tmpnode = malloc(sizeof(struct coolNode));
    if (tmpnode == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }

    tmpnode->currNum = currNum;
    tmpnode->next = list_head;
    list_head = tmpnode;
    return tmpnode;
}


int main(void) {
    /*
     * The main will keep adding numbers to itself as long as the user keeps inputting and once
     * they are done the list will be sorted and counted with the created functions and the returnVal will
     * be returned.
     */
    while (countNode() != NULL) {
    }
    sort_list();
    count_Print_List();
    return returnVal;
}
