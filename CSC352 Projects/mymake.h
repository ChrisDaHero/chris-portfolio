/*
* mymake.h is a h file which contains multiple functions and structs in coolCommands
* to be used in the final c file which brings everything together.
*/

#ifndef MYMAKE_H
#define MYMAKE_H

extern int returnVal;

typedef struct t {
    // struct for the targets including name edges and commands
    char *name;
    struct t *next;
    struct e *edges;
    struct c *commands;
    int visited;
    int mustBuild;
    int completed;
    int exists;
    int modtime;
} target;

typedef struct e {
    // struct for the edges pointing to next target
    target *to;
    char *edgename;
    struct e *next;
    int completed;
} edge;

typedef struct c {
    // struct for the linked list of commands in this dependency grpah
    char *command;
    struct c *next;
} commands;

struct targetCollection {
    // simple linked list which just has a collection of target strings
    char *name;
    struct targetCollection *next;
};

int targetSearch(struct targetCollection *nodehead, char *name);

struct targetCollection *addtoTargetCollection(struct targetCollection *nodehead, char *name);

target *addTarget(char *name, target *hd);

target *findVertex(char *name, target *hd);

int addEdge(char *n1, char *n2, target *hd);

int addCommand(char *currTarget, char *command, target *hd);

void freeList(target *hd);

target *readFile(char *fileName, struct targetCollection **targetHead);

void freeTargetCollection(struct targetCollection *hd);


#endif
