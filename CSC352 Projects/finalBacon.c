// Created by Chris Peña on 12/11/24.
//

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "baconHeader.h"


typedef struct q {
    /*
     * coolqueue is the linked list of nodes which are required for the
     * BFS
     */
    char *nameOfNode;
    struct q *next;
} coolqueue;

coolqueue *addCoolqueue(char *nameOfNode, coolqueue *head) {
    /*
     * like other add methods will add a node to the queue in this case
     * the tail because a queue is first in first out (fifo)
     */
    coolqueue *newCoolqueue = malloc(sizeof(coolqueue));
    if (!newCoolqueue) {
        perror("Error allocating memory for coolqueue");
        exit(1);
    }

    newCoolqueue->nameOfNode = strdup(nameOfNode);
    if (newCoolqueue->nameOfNode == NULL) {
        perror("Error allocating memory for coolqueue->nameOfNode");
        exit(1);
    }
    newCoolqueue->next = NULL;

    if (head == NULL) {
        return newCoolqueue;
    }

    coolqueue *tmp = head; // loop through whole linked list to add to end
    while (tmp->next != NULL) {
        tmp = tmp->next;
    }
    tmp->next = newCoolqueue;


    return head;
}


void breadthFirstSearch(char *start, char *target, finalgraph *graph) {
    /*
     * Will follow given breadth first search algorithm and implement it with a linked list
     * of queue!
     */
    coolqueue *theQueue = NULL;
    if (strcmp(start, target) == 0) {
        // Kevin Bacon is himself
        printf("Score: 0\n"); // if Start == Target return 0;
        return;
    }

    if (strcmp(start, "") == 0) {
        return;
    }


    // first need to see if the start even exists
    if (!findActor(start, graph->allActors)) {
        fprintf(stderr, "No actor named entered %s\n", start);
        returnVal = 1;
        return;
    }

    // it does exist so....
    actor *startActor = findActor(start, graph->allActors); // will be pointer to actor node
    startActor->queued = 1; // set the actor as queued
    startActor->level = 0; // set level to zero for the actor
    theQueue = addCoolqueue(startActor->actorName, theQueue); // add start to the queue

    while (theQueue != NULL) {
        // while the queue is not empty
        char *currentNodeName = theQueue->nameOfNode; // Take "A" from top of queue
        actor *currentActor = findActor(currentNodeName, graph->allActors); // create the current Actor
        movie *currentMovie = findMovie(currentNodeName, graph->allMovies); // and current Movie nodes

        if (currentActor != NULL) {
            connectingEdgeToMovie *connectionPointer = currentActor->connection;
            // if actually an actor need to make a pointer to the edges/children

            // if it's not null here means we are dealing with an actor node
            while (connectionPointer != NULL) {
                // for all children of A
                if (strcmp(connectionPointer->toMovie->movieName, target) == 0) {
                    // if the child == the target (i.e Kevin Bacon points to movie) print the score of the parent divided by two
                    printf("Score: %d\n", (currentActor->level + 1) / 2);
                    return;
                }

                if (connectionPointer->toMovie->queued != 1) {
                    // if C not queued
                    connectionPointer->toMovie->queued = 1; // mark C as queued i.e 1 for queued
                    connectionPointer->toMovie->level = currentActor->level + 1; // set level of A + 1
                    theQueue = addCoolqueue(connectionPointer->toMovie->movieName, theQueue); // add C to queue
                }
                connectionPointer = connectionPointer->next; // go to next child of A
            }
        } else if (findMovie(currentNodeName, graph->allMovies)) {
            // else if it's not null here means we are dealing with a movie Node
            connectingMovieToActor *connectionPointer = currentMovie->connection;
            // create pointer for child of movie
            while (connectionPointer != NULL) {
                // same deal while queue is not empty
                if (strcmp(connectionPointer->toActor->actorName, target) == 0) {
                    // if movie node edge points to actor node points to kevin bacon means we reach target!
                    printf("Score: %d\n", (currentMovie->level + 1) / 2);
                    // print level divided by two
                    return;
                }

                if (connectionPointer->toActor->queued != 1) {
                    // if child is not queued
                    connectionPointer->toActor->queued = 1; // mark c as queued
                    connectionPointer->toActor->level = currentMovie->level + 1; // set level to parent node level + 1
                    theQueue = addCoolqueue(connectionPointer->toActor->actorName, theQueue); // add child to queue
                }
                connectionPointer = connectionPointer->next; // go to next child
            }
        }
        // goes through and frees up bst
        coolqueue *tmp = theQueue;
        theQueue = theQueue->next;
        free(tmp->nameOfNode);
        free(tmp);
    }
    printf("Score: No Bacon!\n"); // otherwise will print No Bacon if no connection
}

void resetGraph(finalgraph *graph) {
    /*
     * Need to reset graph queue and levels for both the actor and movie
     * linked lists since I call BFS multiple times.
     */
    actor *actorPointer = graph->allActors;
    movie *moviePointer = graph->allMovies;
    while (actorPointer) {
        // reset actor linked list queue and levels
        actorPointer->queued = 0;
        actorPointer->level = -1;
        actorPointer = actorPointer->nextActor;
    }


    while (moviePointer) {
        // reset movie linked list queue and levels
        moviePointer->queued = 0;
        moviePointer->level = -1;
        moviePointer = moviePointer->nextMovie;
    }
}


int main(int argc, char *argv[]) {
    /*
     * Main which brings it all together! Will check all the args
     * for -l and can have as many as you want as long as you only have one file of movies
     */
    char actorName[101];
    char theBacon[] = "Kevin Bacon";
    int lcount = 0;
    int nonlcount = 0;
    int testfileloc = 0;

    if (argc < 2) {
        fprintf(stderr, "Missing args");
        exit(1);
    }

    for (int i = 1; i < argc; i++) {
        if (strcmp(argv[i], "-l") == 0) {
            lcount++; // increase lcount
        } else {
            nonlcount++;
            testfileloc = i;
        }
    }

    if (nonlcount != 1) {
        fprintf(stderr, "too many files please limit to one");
        exit(1);
    }

    finalgraph *graph = readFile(argv[testfileloc]); // creates graph
    if (graph == NULL) {
        fprintf(stderr, "Error reading file\n");
        exit(1);
    }
    while (fgets(actorName, 101, stdin)) {
        // can keep imputting different actors until you hit ctrl d
        if (actorName[strlen(actorName) - 1] == '\n') {
            actorName[strlen(actorName) - 1] = '\0'; // null terminate it
        }
        breadthFirstSearch(actorName, theBacon, graph); // call bfs on actor
        resetGraph(graph);
    }
    freeActorList(graph->allActors);
    freeMovieList(graph->allMovies);
    free(graph);


    return returnVal;
}
