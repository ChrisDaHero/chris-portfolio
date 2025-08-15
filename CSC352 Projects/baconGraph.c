/*
 * File: baconGraph.c
 * Author: Chris Peña
 * will be the processing of a file to create the legendary baconGraph
 */


#include <stdio.h>
#include <stdlib.h>
#include <string.h>


int returnVal = 0;


typedef struct actors {
    /*
     * Necessary struct objects like actorName which represents the name of
     * the vertex and the edge will be represented as connection
     */
    char *actorName;
    struct connectActorToMovie *connection; // will connect actor to movie
    struct actors *nextActor;
    int queued; // if queued will be one otherwise 0
    int level; // will be different instead be -1
} actor;

typedef struct Movies {
    /*
     * Struct of movies will connect actor to movie to actor
     */
    char *movieName;
    struct connectingMovieToActor *connection; // will connect movie to actor
    struct Movies *nextMovie;
    int queued; // if queued will be 1 otherwise 0
    int level; // instead be -1
} movie;


typedef struct connectActorToMovie {
    /*
     * The edge will be represented as movieEdge and will have the name of the current movie
     * and point between Actors, Movies and cast
     */
    movie *toMovie; // target connect to a movie
    struct connectActorToMovie *next;
    char *movieName;
} connectingEdgeToMovie;

typedef struct connectingMovieToActor {
    /*
     * edge connecting movie to actor
     */
    actor *toActor;
    struct connectingMovieToActor *next;
    char *movieName;
} connectingMovieToActor;

typedef struct finalGraph {
    /*
     * helper struct containing the linked list of actors and movies
     */
    actor *allActors;
    movie *allMovies;
} finalgraph;

actor *findActor(char *name, actor *hd) {
    /*
     * returns a pointer to the vertex of actor with name or null if it doesn't exist
     * in the linked list
     */
    while (hd) {
        if (!strcmp(hd->actorName, name))
            return hd;
        hd = hd->nextActor;
    }
    return NULL;
}

movie *findMovie(char *name, movie *hd) {
    /*
     * Will find Movie
     */
    while (hd) {
        if (!strcmp(hd->movieName, name))
            return hd;
        hd = hd->nextMovie;
    }
    return NULL;
}

actor *addActor(char *name, actor *hd) {
    /*
     * Will add an actor to the hd of the link list pointed at by hd and returns it's address
     */
    actor *currActor = findActor(name, hd);
    if (currActor) {
        return currActor;
    }
    actor *newActor = malloc(sizeof(actor));
    if (!newActor) {
        perror("malloc error adding an actor");
        exit(1);
    }
    newActor->actorName = strdup(name);
    if (newActor->actorName == NULL) {
        perror("strdup error adding an actor name");
        exit(1);
    }
    newActor->connection = NULL;
    newActor->nextActor = hd;
    newActor -> queued = 0;
    newActor -> level = -1;
    return newActor;
}

movie *addMovie(char *name, movie *hd) {
    /*
     * will add a movie to the movie linked list
     */
    movie *currMovie = findMovie(name, hd);
    if (currMovie) {
        return currMovie;
    }
    movie *newMovie = malloc(sizeof(movie));
    if (!newMovie) {
        perror("malloc error adding a movie to movie");
        exit(1);
    }
    newMovie->movieName = strdup(name);
    if (newMovie->movieName == NULL) {
        perror("strdup error adding a movie name");
        exit(1);
    }
    newMovie->nextMovie = hd;
    newMovie -> queued = 0;
    newMovie -> level = -1;
    newMovie->connection = NULL;
    return newMovie;
}

void removeTrailing(char *s) {
    /*
     * helper function which will remove the trailing space at the end of strings
     */
    int len = strlen(s) - 1;
    while (len >= 0) {
        if (s[len] == ' ' || s[len] == '\n' || s[len] == '\t') len--;
        else break;
    }

    s[len + 1] = '\0';
}


int addEdgeActorToMovie(char *currName, char *currMovie, actor *actorHd, movie *hdMovie) {
    /*
     * will add edge from an actor to a movie
     */
    connectingEdgeToMovie *newEdge;
    actor *newActor = findActor(currName, actorHd);
    movie *newMovie = findMovie(currMovie, hdMovie);

    if (!newActor || !newMovie) {
        fprintf(stderr, "could not find actor or movie named %s, %s\n", currName, currMovie);
        returnVal = 1;
        return 1;
    }


    newEdge = malloc(sizeof(connectingEdgeToMovie));
    if (!newEdge) {
        perror("malloc error adding an edge to movie");
        exit(1);
    }

    newEdge->toMovie = newMovie;
    newEdge->movieName = strdup(currMovie); // give it movie name for fun
    newEdge->next = newActor->connection;
    newActor->connection = newEdge;

    return 0;
}

int addEdgeMovieToActor(char *currName, char *currMovie, actor *actorHd, movie *hdMovie) {
    connectingMovieToActor *newEdge;
    actor *newActor = findActor(currName, actorHd);
    movie *newMovie = findMovie(currMovie, hdMovie);

    if (!newActor || !newMovie) {
        fprintf(stderr, "could not find actor or movie named %s, %s\n", currName, currMovie);
        returnVal = 1;
        return 1;
    }


    newEdge = malloc(sizeof(connectingMovieToActor));
    if (!newEdge) {
        perror("malloc error adding an edge to movie");
        exit(1);
    }

    newEdge->toActor = newActor;
    newEdge->movieName = strdup(currMovie);
    newEdge->next = newMovie->connection;
    newMovie->connection = newEdge;

    return 0;
}

void freeActorList(actor *hd) {
    /*
     * freeList frees the memory used by the list pointed at by hd
     */
    actor *tvptr;
    connectingEdgeToMovie *ptr1, *ptr2;

    while (hd) {
        free(hd->actorName);
        ptr1 = hd->connection;
        while (ptr1) {
            ptr2 = ptr1->next;
            free(ptr1);
            ptr1 = ptr2;
        }
        tvptr = hd->nextActor;
        free(hd);
        hd = tvptr;
    }
}

void freeMovieList(movie *hd) {
    movie *tvptr;
    connectingMovieToActor *ptr1, *ptr2;

    while (hd) {
        free(hd->movieName);
        ptr1 = hd->connection;
        while (ptr1) {
            ptr2 = ptr1->next;
            free(ptr1);
            ptr1 = ptr2;
        }
        tvptr = hd->nextMovie;
        free(hd);
        hd = tvptr;
    }
}

finalgraph *readFile(char *fileName) {
    /*
     * Process file and connect Actor to Movie to Actors
     */
    FILE *fp;
    char *makeLine = NULL;
    size_t len = 0;
    char currMovieName[100];
    char currActor[100];
    char trueActor[100];
    char helper[100];
    char standard[] = "Movie:";
    actor *surfaceActorsList = NULL;
    movie *movieList = NULL;


    fp = fopen(fileName, "r");
    if (fp == NULL) {
        perror("fopen error");
        exit(1);
    }
    // Loop one will just add the names of all the actors and connect them to the movie they are from
    while (getline(&makeLine, &len, fp) != -1) {
        sscanf(makeLine, "%[^\n]", trueActor); // true actor lol
        if (strcmp(trueActor, "") == 0) {
            continue;
        }
        removeTrailing(trueActor); // remove trailing just in case
        sscanf(makeLine, "%s %[^\n]", helper, currActor); // process the line
        if (strcmp(standard, helper) == 0) {
            strcpy(currMovieName, currActor);
            // in this case the currMovie is set up to be what currActor would have become
            removeTrailing(currMovieName);
            movieList = addMovie(currMovieName, movieList); // we're not gonna have repeated movies so no need for check
        } else {
            if (!findActor(trueActor, surfaceActorsList)) { // if actor node doesn't already exist add it
                surfaceActorsList = addActor(trueActor, surfaceActorsList);
            }
            // connect actor to movie back to actor
            addEdgeActorToMovie(trueActor, currMovieName, surfaceActorsList, movieList); // add edge from actor to movie
            addEdgeMovieToActor(trueActor, currMovieName, surfaceActorsList, movieList);
        }
    }
    free(makeLine);
    fclose(fp);

    finalgraph *graph = malloc(sizeof(struct finalGraph));
    if (!graph) {
        perror("malloc error");
        exit(1);
    }
    graph->allActors = surfaceActorsList;
    graph->allMovies = movieList;

    return graph;
}


