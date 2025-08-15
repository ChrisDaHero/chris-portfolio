/*
 * File: anagrams2.c
 * Author: Chris Peña
 * Purpose: This C file will use multiple functions and linked lists to take in multiple
 * words and on end of file print out all the words who are anagrams of each other!
 */

#include <stdio.h>
#include <ctype.h>
#include <stdlib.h>
#include <string.h>

int returnVal = 0;


struct stringCollection {
    /*
     * The linked list which will have each valid string and its sorted version as values.
     */
    char *regularString;
    char *sortedString;
    struct stringCollection *next;
};

struct keywordCollection {
    /*
     * The linked list of already searched keys in the string collection linked list
     */
    char *keyword;
    struct keywordCollection *next;
};


int validityCheck(char *word) {
    /*
     * This function pieces taken from the ORIGINAL anagram program takes a string and will check each
     * letter to see if there are any non-alphabetical objects like numbers or characters like
     * *@#$%^ etc. Will return 1 if not a valid word.
     */
    int helper = 0;
    for (int i = 0; word[i] != '\0'; i++) {
        if (!isalpha(word[i])) {
            helper = 1;
            break;
        }
    }
    if (helper == 1) {
        fprintf(stderr, "Bad word %s\n", word);
        returnVal = 1;
    }
    return helper;
}


void stringProcessing(char *word) {
    /*
     * Very helpful method will turn a string word into a lowercase string then
     * sort it!
     */
    for (int i = 0; word[i] != '\0'; i++) {
        // first for loop makes the string lowercase
        if (word[i] >= 'A' && word[i] <= 'Z') {
            word[i] = word[i] - 'A' + 'a';
        }
    }

    int length = strlen(word);
    for (int i = 0; i < length; i++) {
        // second for loop uses bubblesort to sort the word
        for (int j = 0; j < length - i - 1; j++) {
            if (word[j] > word[j + 1]) {
                char temp = word[j];
                word[j] = word[j + 1];
                word[j + 1] = temp;
            }
        }
    }
}


struct stringCollection *getStringCollection(struct stringCollection *nodeHead) {
    /*
     * The getStringCollection struct keeps taking strings from input until it reaches
     * end of file then adds to a linked list making sure to add to the tail.
     */
    struct stringCollection *stringsNode;
    char trueWord[64];
    char sortedWord[64];

    while (scanf("%63s", trueWord) != EOF) {
        if (validityCheck(trueWord) != 0) {
            continue;
        }

        stringsNode = malloc(sizeof(struct stringCollection));
        if (stringsNode == NULL) {
            fprintf(stderr, "Out of memory\n");
            exit(1);
        }
        strcpy(sortedWord, trueWord); // place a copy of the word into sortedWord
        stringProcessing(sortedWord); // sort and lowercase the word

        stringsNode->regularString = strdup(trueWord);
        stringsNode->sortedString = strdup(sortedWord);
        stringsNode->next = NULL; // want to add to tail so have to account for head of node

        // whole process below is dedicated to making sure it's placed at the tail of the list
        if (nodeHead == NULL) {
            nodeHead = stringsNode;
        } else {
            struct stringCollection *currentNode = nodeHead;
            while (currentNode->next != NULL) {
                currentNode = currentNode->next;
            }
            currentNode->next = stringsNode;
        }
    }
    return nodeHead;
}


struct keywordCollection *addToKeyWords(struct keywordCollection *nodeHead, char *keyword) {
    /*
     * The keywordCollection struct addToKeyWords will add a keyword to the head
     * of a linked list
     */
    struct keywordCollection *tmpNode = malloc(sizeof(struct keywordCollection));
    if (tmpNode == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }
    tmpNode->keyword = strdup(keyword);
    tmpNode->next = nodeHead;
    nodeHead = tmpNode;

    return nodeHead;
}

int keyWordSearch(struct keywordCollection *nodeHead, char *keyword) {
    /*
     * Helper will go through the keywordCollection and if the keyword is found in this linked
     * list it will return 1 otherwise it will return 0.
     */
    int helper = 0;
    struct keywordCollection *ptr = nodeHead; // point to head of list and check all nodes
    while (ptr != NULL) {
        if (strcmp(ptr->keyword, keyword) == 0) {
            helper = 1;
            return helper;
        }
        ptr = ptr->next;
    }
    return helper;
}

void printAnagrams(struct stringCollection *nodeHead, char *keyword) {
    /*
     * Helper will go through the entire stringCollection linked list and if the current node has the key word
     * as one of its values it will print the unmodified word and a space.
     */
    struct stringCollection *ptr = nodeHead;
    while (ptr != NULL) {
        if (strcmp(ptr->sortedString, keyword) == 0) {
            // keyword found in stringCollection print the regular version
            printf("%s ", ptr->regularString);
        }
        ptr = ptr->next;
    }
}


void final_process(struct stringCollection *nodeHead, struct keywordCollection *keywordHead) {
    /*
     * final_process will take two linked list heads and if a current keyword isn't in the
     * keywordCollection linked list it will add that keyword to the keyword collection linked list
     * then print the unsorted word of each instance of the keyword in the stringCollection and once done
     * will print a newline.
     */
    struct stringCollection *stringPtr = nodeHead;
    while (stringPtr != NULL) {
        if (keyWordSearch(keywordHead, stringPtr->sortedString) == 0) {
            // if the keyword isn't in the linked list add new node to head of keywordCollection linked list
            keywordHead = addToKeyWords(keywordHead, stringPtr->sortedString);
            printAnagrams(nodeHead, stringPtr->sortedString);
            printf("\n");
        }
        stringPtr = stringPtr->next;
    }
}


int main() {
    /*
     * main creates a head node for both the string and keyword collection linked lists,
     * then gathers all the input strings and finally processes them and returns the returnVal
     */
    struct stringCollection *nodeHead = NULL;
    struct keywordCollection *keywordHead = NULL;
    nodeHead = getStringCollection(nodeHead);
    final_process(nodeHead, keywordHead);
    return returnVal;
}
