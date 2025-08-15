/*
 * File: coolCommands.c
 * Author: Chris Pena
 * coolCommands will contain the necessary methods to construct the graph required for mymake
 */


#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/stat.h>  // need stat to get time of file
int wereCommandsPrinted = 0;

int returnVal = 0;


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

int targetSearch(struct targetCollection *nodehead, char *name) {
    /*
     * Helper will go through targetCollection and if the target has been used before
     * will return 1 otherwise will return 0. (Previously used in anagrams2).
     */
    int helper = 0;
    struct targetCollection *ptr = nodehead;
    while (ptr != NULL) {
        if (strcmp(ptr->name, name) == 0) {
            helper = 1;
            return helper;
        }
        ptr = ptr->next;
    }
    return helper;
}

struct targetCollection *addtoTargetCollection(struct targetCollection *nodehead, char *name) {
    /*
     * Will add to target linked list to make sure no repeats occur (adapted from anagrams2) :)
     */

    struct targetCollection *tmpNode = malloc(sizeof(struct targetCollection));
    if (tmpNode == NULL) {
        fprintf(stderr, "Out of memory\n");
        exit(1);
    }
    tmpNode->name = strdup(name);
    tmpNode->next = nodehead;
    nodehead = tmpNode;

    return nodehead;
}

target *addTarget(char *name, target *hd) {
    /*
     * addTarget adds a vertex with name "name" to the hd (head) of the list
     * pointed at by hd and returns the address of that vertex, will only do this if
     * target hasn't been added to targetCollection.
     */
    target *newTarget = malloc(sizeof(target));
    if (!newTarget) {
        perror("Out of memory");
        exit(1);
    }
    newTarget->name = strdup(name);
    if (newTarget->name == NULL) {
        perror("Out of memory");
        exit(1);
    }
    newTarget->next = NULL;
    newTarget->edges = NULL; // edges commands and visited all created
    newTarget->commands = NULL;
    newTarget->visited = 0;

    if (hd == NULL) {
        return newTarget;
    }
    target *tmp = hd;
    while (tmp->next != NULL) {
        tmp = tmp->next;
    }
    tmp->next = newTarget;

    return hd;
}

target *findVertex(char *name, target *hd) {
    /*
     * findVertex returns a pointer to the vertex with name, or NULL if no such
     * vertex exists.
     */
    while (hd) {
        if (!strcmp(hd->name, name))
            return hd;
        hd = hd->next;
    }
    return NULL;
}

int addEdge(char *n1, char *n2, target *hd) {
    /*
     * addEdge adds an edge from vertex named n1 to the one named n2
     * it returns 1 if there was an error and 0 otherwise.
     */
    edge *newEdge;
    target *t1, *t2;
    if (!(t1 = findVertex(n1, hd))) {
        fprintf(stderr, "No such vertex\n");
        returnVal = 1;
        return 1;
    }
    if (!(t2 = findVertex(n2, hd))) {
        fprintf(stderr, "No such vertex\n");
        returnVal = 1;
        return 1;
    }


    newEdge = malloc(sizeof(edge));
    if (!newEdge) {
        perror("Out of memory");
        exit(1);
    }
    newEdge->to = t2; // adds from n1 to n2 only since its a directed graph
    newEdge->edgename = strdup(n2); // edge is given name
    newEdge->next = NULL;

    if (t1->edges == NULL) {
        // add edge to tail of linked list
        t1->edges = newEdge;
    } else {
        edge *tmp = t1->edges;
        while (tmp->next != NULL) {
            tmp = tmp->next;
        }
        tmp->next = newEdge;
    }
    return 0;
}

int commandAdd(char *currTarget, char *command, target *hd) {
    /*
     * commandAdd similarly to addVertex will add to the linked list containing commands
     * for each target
     */
    target *t = findVertex(currTarget, hd);

    if (!t) {
        fprintf(stderr, "No such vertex\n");
        returnVal = 1;
        return 1;
    }

    commands *newCommand = malloc(sizeof(commands));
    if (!newCommand) {
        perror("Out of memory");
        exit(1);
    }
    newCommand->command = strdup(command);
    if (!newCommand->command) {
        perror("Out of memory");
        exit(1);
    }
    newCommand->next = NULL;

    if (t->commands == NULL) {
        t->commands = newCommand;
    } else {
        commands *tmp = t->commands;
        while (tmp->next != NULL) {
            tmp = tmp->next;
        }
        tmp->next = newCommand;
    }

    return 0;
}


void freeList(target *hd) {
    /*
     * will free the list at head also the commands linked list
     */
    target *tvptr;
    edge *ptr1, *ptr2;

    while (hd) {
        free(hd->name);
        ptr1 = hd->edges;
        while (ptr1) {
            ptr2 = ptr1->next;
            free(ptr1);
            ptr1 = ptr2;
        }

        commands *cmd = hd->commands; // need to free commands too
        while (cmd) {
            commands *next = cmd->next;
            free(cmd->command);
            free(cmd);
            cmd = next;
        }

        tvptr = hd->next;
        free(hd);
        hd = tvptr;
    }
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


target *readFile(char *fileName, struct targetCollection **targetHead) {
    /*
     * reads file and created directed graph going line by line!
     * each line should be structured as follows
     * target: point1 point2 pointn // can have as many items to point too as it wants
     * \t command
     * \t command
     *
     * The idea is that the line with the target will point to all the items following the colon
     * then the line after with commands will always have a \t infront of the command the target will point too
     */
    FILE *fp;
    char *ptr;
    char *makeLine = NULL;
    size_t len = 0;
    target *hd = NULL;
    char currTargetBuffer[4095] = ""; // going to store target here
    char currBuffer[4095]; // commands or dependencies can go here

    fp = fopen(fileName, "r");
    if (fp == NULL) {
        perror("File could not be opened");
        exit(1);
    }

    while (getline(&makeLine, &len, fp) != EOF) {
        // go through each line in makefile
        ptr = makeLine; // ptr location created for string
        removeTrailing(ptr);
        if (*ptr == '\0') {
            continue; // skip blank lines
        }

        if (*ptr == '\t') {
            // if first character is a tab we know it's going to be a command right off the bat
            ptr++; // get out of the tab
            strncpy(currBuffer, ptr, sizeof(currBuffer) - 1);
            // copy ptr into currTargetBuffer to avoid dangling pointer
            currBuffer[sizeof(currBuffer) - 1] = '\0';
            // null termination and size can be sizeof buffer since we're adding whole line
            removeTrailing(currBuffer); // remove any trailing spaces just in case
            commandAdd(currTargetBuffer, currBuffer, hd); // don't need to loop through can just add whole line
            continue;
        }
        // got to find target first
        int altI = 0;
        while (*ptr != ':' && *ptr != '\0' && *ptr != '\n') {
            currTargetBuffer[altI] = *ptr;
            altI++;
            ptr++;
        }
        // once the above is complete we should have the target which will be up to the colon

        currTargetBuffer[altI] = '\0'; // make last character null
        removeTrailing(currTargetBuffer); // remove any trailing whitespace if there is space after colon
        ptr++; // have to move ptr over the colon to next character to jump over the pesky colon

        if (targetSearch(*targetHead, currTargetBuffer) == 0) {
            // if not in target search linked list add it
            *targetHead = addtoTargetCollection(*targetHead, currTargetBuffer);
            // targetHead becomes this current buffer
            hd = addTarget(currTargetBuffer, hd); // add the target
            while (*ptr) {
                while (isspace(*ptr)) {
                    // currently in a space gotta move
                    ptr++;
                }

                if (*ptr == '\n' || *ptr == '\0') {
                    // reach end
                    break;
                }

                // at this point should enter a new dependency in the line
                char *string = ptr;
                while (*ptr && !isspace(*ptr)) {
                    // currently in a dependency keep going
                    ptr++;
                }

                size_t length = ptr - string;
                // length of string is found by subtracting current ptr position by the position of ptr at start (pointer arithmetic!!!)
                strncpy(currBuffer, string, length); // copy dependency to buffer
                currBuffer[length] = '\0';
                removeTrailing(currBuffer); // dependency has bad habit of having trailing whitespace so remove it
                if (findVertex(currBuffer, hd)) {
                    // if dependency already a vertex  just add an edge
                    addEdge(currTargetBuffer, currBuffer, hd); // just add an edge between them
                } else {
                    hd = addTarget(currBuffer, hd); // target should be added for the sake of the graph
                    addEdge(currTargetBuffer, currBuffer, hd);
                }
            }
        }
        else {
            fprintf(stderr, "Target %s, declared more than once \n", currTargetBuffer);
            exit(1);
        }
    }
    free(makeLine);
    fclose(fp);
    return hd;
}

void printTargetCollection(struct targetCollection *nodehead) {
    /*
     * Prints all the names in the targetCollection linked list.
     */
    struct targetCollection *ptr = nodehead;

    if (ptr == NULL) {
        printf("Target collection is empty.\n");
        return;
    }

    printf("Target Collection:\n");
    while (ptr != NULL) {
        printf("%s\n", ptr->name);
        ptr = ptr->next;
    }
}

void freeTargetCollection(struct targetCollection *hd) {
    /*
     * Pretty much the same as the other free function except this one frees the targetCollection linked list
     * makes sure all memory is freed.
     */
    struct targetCollection *next;
    while (hd) {
        next = hd;
        hd = hd->next;
        free(next->name);
        free(next);
    }
}

void printGraph(target *hd) {
    target *current = hd;

    while (current != NULL) {

        // Print commands for the current target
        if (current->commands != NULL) {
            commands *cmd = current->commands;
            while (cmd != NULL) {
                cmd = cmd->next;
            }
        } else {
            printf("  No commands for this target\n");
        }

        // Print the dependencies (edges) for the current target
        if (current->edges != NULL) {
            edge *dep = current->edges;
            while (dep != NULL) {
                printf("  Depends on: %s\n", dep->edgename);
                dep = dep->next;
            }
        } else {
            printf("  No dependencies for this target\n");
        }

        printf("\n");
        current = current->next;
    }
}



void postOrderTraversal(target *aTarget) {
    /*
     * will traverse using a target and print a postOrderTraversal using it
     */
    if (aTarget == NULL) {
        // ifTarget is NULL return 1
        return;
    }

    if (aTarget->visited == 1) {
        // if aTarget visited return
        return;
    }


    aTarget->visited = 1; // mark aTarget as visited

    edge *eptr = aTarget->edges;
    while (eptr != NULL) {
        postOrderTraversal(eptr->to);
        eptr = eptr->next;
    }

    edge *dependency = aTarget->edges;
    while (dependency != NULL) {
        if (dependency->to->visited != 1) {
            printf("%s\n", dependency->edgename);
        }
        dependency = dependency->next;
    }


    printf("%s\n", aTarget->name); // process Target

    commands *currCommands = aTarget->commands;
    while (currCommands != NULL) {
        // process any commands associated with targer
        printf("  %s\n", currCommands->command);
        currCommands = currCommands->next;
    }
}

struct targetCollection *getLastNode(struct targetCollection *nodehead) {
    /*
     * Returns the last node in the linked list. If the list is empty, returns NULL.
     */
    if (nodehead == NULL) {
        return NULL; // The list is empty
    }

    struct targetCollection *ptr = nodehead;

    while (ptr->next != NULL) {
        ptr = ptr->next; // Traverse to the next node
    }

    return ptr; // The last node
}


int main() {
    /*
     * Main build graph and then does post order on it
     */
    struct targetCollection *targetHead = NULL;
    target *graph = readFile("movietest1.txt", &targetHead); // argc[1] will contain the file name required
    if (graph == NULL) {
        fprintf(stderr, "Graph is NULL");
        exit(1);
    }


    getLastNode(targetHead);

    struct targetCollection *last = getLastNode(targetHead);


    char *targetName = last -> name; // argv2 contains the target string
    target *currTarget = findVertex(targetName, graph);
    if (targetSearch(targetHead, targetName) == 0) {
        fprintf(stderr, "No such target\n");
        freeList(graph);
        freeTargetCollection(targetHead);
        exit(1);
    }
    if (currTarget == NULL) {
        fprintf(stderr, "No such vertex\n");
        freeList(graph);
        freeTargetCollection(targetHead);
        exit(1);
    }

    postOrderTraversal(currTarget);
    freeList(graph);
    freeTargetCollection(targetHead);
    return returnVal;





}
