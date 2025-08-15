/*
* finalMake will bring everything together and print out the Post-order Traversal of a
* graph and print it out.
*/


#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/stat.h>  // need stat to get time of file
#include "mymake.h"
int wereCommandsPrinted = 0;


void postOrderTraversal(target *aTarget, struct targetCollection **targetHead) {
    /*
     * will traverse using a target but this time with some makefile2 flavor!
     *
     */

    if (aTarget == NULL) {
        // ifTarget is NULL exit out
        exit(1);
    }


    if (aTarget->visited == 1) {
        // if aTarget visited return
        return;
    }


    aTarget->visited = 1; // mark aTarget as visited


    struct stat fileExistsTarget; // set struct whether file actually exists
    struct stat fileExistsDependency;

    int targetDetector = stat(aTarget->name, &fileExistsTarget);
    if (targetDetector != 0) {
        // does not exis in this case
        if (targetSearch(*targetHead, aTarget->name) == 0) {
            // targetSearch will return 1 if it is a target
            fprintf(stderr, "Not a target sorry\n");
            exit(1);
        }
        aTarget->exists = 0;
        aTarget->mustBuild = 1; // mustBuild becomes true or one in this case
    } else {
        // otherwise it exists
        aTarget->exists = 1; // exists means 1 in this case
        aTarget->modtime = fileExistsTarget.st_mtime; // set mod time of target since it exists
    }


    edge *dependencyptr = aTarget->edges;
    while (dependencyptr != NULL) {
        // for each dependency d of n do
        target *dependencyNode = dependencyptr->to;
        // dependencyNode is created as a helper for the target exemplified by dependency
        postOrderTraversal(dependencyNode, targetHead); // call post order on the dependencies vertex

        if (dependencyNode->completed == 0) {
            // if dependency not completed  (0 represents the fact it's not completed)
            fprintf(stderr, "Cycle found\n"); // will print error message but not change the return status
        } else if (aTarget->mustBuild == 0) {
            // else if not mustbuild (0 in this case)
            int dependencyCheck = stat(dependencyNode -> name, &fileExistsDependency); // will be 0 if exists
            if (dependencyCheck != 0 || fileExistsDependency.st_mtime > aTarget -> modtime) {
                // if not d.doesexist or (d.fileMod > n.fileMod)
                aTarget->mustBuild = 1; // n.mustBuild = true
            }
        }
        dependencyptr = dependencyptr->next; // move to next edge if you get here lol
    }


    if (aTarget->mustBuild == 1) {
        // if mustBuild is true
        commands *currCommands = aTarget->commands;
        while (currCommands != NULL) {
            printf("%s\n", currCommands->command);
            // process any commands associated with target
            if (system(currCommands->command) != 0) {
                // system is not zero when it fails
                fprintf(stderr, "Failed sorry");
                exit(1);
            }
            wereCommandsPrinted = 1; // commands were definitely printed in this scenario
            currCommands = currCommands->next; // go to next one
        }
        int updatedCheck = stat(aTarget->name, &fileExistsTarget);
        if (updatedCheck == 0) {
            aTarget->exists = 1;
            aTarget->modtime = fileExistsTarget.st_mtime;
        }
    }
    aTarget->completed = 1; // set target as completed
}


int main(int argc, char *argv[]) {
    /*
     * Main build graph and then does post order on it
     */
    FILE *inSource = stdin;
    char *aMakeFile = NULL;
    char *aTarget = NULL;
    int fcount = 0;
    if (argc < 2 || argc > 4) {
        // need minimum 2 or max 4 min mymake2 and either a makefile or target
        fprintf(stderr, "Improper amount of arguments\n");
        exit(1);
    }


    for (int i = 1; i < argc; i++) {
        // loops through all the arguments starting at one because 0 is always the mymake call
        if (strcmp(argv[i], "-f") == 0) {
            // we have found the -f the make file needs to be after this
            fcount += 1;
            if (i + 1 >= argc) {
                // there is an error and nothing comes after f
                fprintf(stderr, "No valid arguments after f\n");
                exit(1);
            }
            aMakeFile = argv[i + 1]; // aMakeFile will be the argument after the -f
            i++;
        } else {
            aTarget = argv[i]; // aTarget will now be set :)
        }
    }


    if (aMakeFile == NULL) {
        aMakeFile = strdup("myMakefile"); // aMakeFile becomes myMakefile by default if still NULL
        if (aMakeFile == NULL) {
            fprintf(stderr, "Memory allocation error\n");
            exit(1);
        }
    }


    struct targetCollection *targetHead = NULL; // make target collection here
    target *graph = readFile(aMakeFile, &targetHead); // will read file and make a graph
    if (graph == NULL) {
        fprintf(stderr, "Graph is NULL\n");
        exit(1);
    }


    if (aTarget == NULL) {
        struct targetCollection *newTarget = targetHead;
        if (newTarget == NULL) {
            fprintf(stderr, "No target found\n");
            freeList(graph);
            freeTargetCollection(targetHead);
            exit(1);
        }
        while (newTarget->next != NULL) {
            newTarget = newTarget->next;
        }
        aTarget = strdup(newTarget->name);
        if (aTarget == NULL) {
            fprintf(stderr, "Memory allocation error\n");
            freeList(graph);
            freeTargetCollection(targetHead);
            exit(1);
        }
    }


    target *currTarget = findVertex(aTarget, graph);
    if (targetSearch(targetHead, aTarget) == 0) {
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


    wereCommandsPrinted = 0;
    postOrderTraversal(currTarget, &targetHead);
    if (wereCommandsPrinted == 0) {
        printf("%s is up to date\n", currTarget->name);
    }


    freeList(graph);
    freeTargetCollection(targetHead);
    fclose(inSource);
    return returnVal;
}
