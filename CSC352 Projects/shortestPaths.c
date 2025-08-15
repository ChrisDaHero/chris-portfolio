/*
 * File: shortestPaths.c
 * Author: Chris Pena
 * This file will determine the shortest distance between vertexes
 * as each edge will contain a distance
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <limits.h>

int returnVal = 1;


typedef struct v {
    // struct for vertex
    char *name;
    struct e *edges;
    struct v *next;
    int visited;
    int minDistance; // added integer minDistance for each vertexx
} vertex;

typedef struct e {
    // struct for edge
    vertex *to;
    int distance; // added integer distance which is obviously distance between two places
    struct e *next;
} edge;


vertex *addVertex(char *name, vertex *hd) {
    /*
     * addVertex adds a vertex with name "name" to the hd of the list
     * pointed at by hd and returns the address that vertex
     */
    vertex *newVertex = malloc(sizeof(vertex));
    if (!newVertex) {
        perror("memory");
        exit(1);
    }
    newVertex->next = hd;
    newVertex->name = strdup(name);
    if (newVertex->name == NULL) {
        perror("memory");
        exit(1);
    }
    newVertex->edges = NULL;
    return newVertex;
}


vertex *findVertex(char *name, vertex *hd) {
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

int addEdge(char *n1, char *n2, vertex *hd, int distance) {
    /*
     * addEdge adds an edge from vertex named n1 to the one named n2 it returns 1 if there
     * was an error and 0 otherwise
     */
    edge *newEdge1;
    edge *newEdge2;
    vertex *v1, *v2;

    if (!(v1 = findVertex(n1, hd))) {
        fprintf(stderr, "Bad vertex name %s\n", n1);
        returnVal = 1;
        return 1;
    }
    if (!(v2 = findVertex(n2, hd))) {
        fprintf(stderr, "Bad vertex name %s\n", n2);
        returnVal = 1;
        return 1;
    }

    newEdge1 = malloc(sizeof(edge));
    if (!newEdge1) {
        perror("memory");
        exit(1);
    }

    newEdge2 = malloc(sizeof(edge));
    if (!newEdge2) {
        perror("memory");
        exit(1);
    }

    newEdge1->to = v2; // adds from n1 to n2
    newEdge1->distance = distance;
    newEdge1->next = v1->edges;
    v1->edges = newEdge1;


    newEdge2->to = v1; // adds from n2 to n1
    newEdge2->distance = distance;
    newEdge2->next = v2->edges;
    v2->edges = newEdge2;

    return 0;
}


void freeList(vertex *hd) {
    /*
     * freeList frees the memory used by the list pointed at by hd
     */
    vertex *tvptr;
    edge *ptr1, *ptr2;

    while (hd) {
        free(hd->name);
        ptr1 = hd->edges;
        while (ptr1) {
            ptr2 = ptr1->next;
            free(ptr1);
            ptr1 = ptr2;
        }
        tvptr = hd->next;
        free(hd);
        hd = tvptr;
    }
}

vertex *readFile(char *fileName) {
    /*
     * reads file and creates undirected adjacency list off of each line which should be
     * structured string1 string2 int to create those values.
     */
    FILE *fp;
    char *line = NULL;
    size_t len = 0;
    vertex *hd = NULL;

    char firstLocation[64];
    char secondLocation[64];
    int distance;

    fp = fopen(fileName, "r");
    if (fp == NULL) {
        printf("Could not open file %s\n", fileName);
        exit(1);
    }

    while ((getline(&line, &len, fp)) != -1) {
        // go through each line in test file
        if (sscanf(line, "%63s %63s %d", firstLocation, secondLocation, &distance) == 3) {
            // here will make vertex and edge and stuff
            if (!findVertex(firstLocation, hd)) {
                hd = addVertex(firstLocation, hd);
            }

            if (!findVertex(secondLocation, hd)) {
                hd = addVertex(secondLocation, hd);
            }

            addEdge(firstLocation, secondLocation, hd, distance);
        } else {
            fprintf(stderr, "wrong format %s\n", fileName);
            returnVal = 1;
        }
    }

    fclose(fp);
    free(line);

    return hd;
}


void initializeForShortestPaths(vertex *hd, vertex *src) {
    /*
     * Must initialize the undirected graph if user input is valid
     */
    for (vertex *v = hd; v; v = v->next) {
        // for each vertex v
        v->minDistance = INT_MAX; // set minDistance for each vertex to infinity/ v.minDist = INT_MAX;
        v->visited = 0; // unmark each V
    }

    src->minDistance = 0; // set minDist to zero/ src.minDist = 0
}

vertex *mindist(vertex *hd) {
    /*
     * Utility function finds vertex with smallest minDist value among all the unmarked vertices.
     */

    vertex *minVertex = NULL; // initialize vertex and min values
    int minDistance = INT_MAX;

    // will repeat until no new vertex can be marked
    for (vertex *curr = hd; curr != NULL; curr = curr->next) {
        // loops through each vertex starting from head
        if (curr->minDistance < minDistance && curr->visited == 0) {
            minDistance = curr->minDistance;
            minVertex = curr;
        }
    }
    return minVertex;
}

void djikstraAlgorithm(vertex *hd, vertex *src) {
    /*
     * The overall algorithm which will perform all the necessary steps to execute
     * djikstra's algorithm.
     */
    initializeForShortestPaths(hd, src); // initialize paths
    for (vertex *u = mindist(hd); u != NULL; u = mindist(hd)) {
        u->visited = 1; // mark u as visited
        for (edge *e = u->edges; e != NULL; e = e->next) {
            // for each edge in u
            vertex *v = e->to; // u and v will be joined and e -> distance will give distance between u and v

            // improve estimates of the field v.minDist as follows
            int n = u->minDistance + e->distance; // n becomes u -> minDistance + e -> distance
            if (n < v->minDistance) {
                v->minDistance = n; // v.minDist = n
            }
        }
    }
}


int main(int argc, char *argv[]) {
    /*
     * main brings it all together and takes in query from user input
     * to find shortest path between two locations.
     */
    FILE *inSource = stdin;

    if (argc > 1) {
        if (argc > 2) {
            fprintf(stderr, "Too many arguments\n");
            exit(1);
        }
    }

    vertex *graph = readFile(argv[1]);
    char startVertex[64];
    char endVertex[64];
    while (scanf("%63s %63s", startVertex, endVertex) != EOF) {
        vertex *src = findVertex(startVertex, graph); // source node will be startvertex
        vertex *dst = findVertex(endVertex, graph); // dst will be the destination node

        // following checks if node even exists
        if (src == NULL) {
            fprintf(stderr, "No node named %s\n", startVertex);
            returnVal = 1;
            continue;
        }
        if (dst == NULL) {
            fprintf(stderr, "No node named %s\n", endVertex);
            returnVal = 1;
            continue;
        }
        // djikstraAlgorithm must be done for each query
        djikstraAlgorithm(graph, src);
        if (dst->minDistance == INT_MAX) {
            fprintf(stderr, "No path found\n");
            returnVal = 1;
        } else {
            printf("%d\n", dst->minDistance); // prints out minDist field for the other one
        }
    }
    freeList(graph); // free the graph
    fclose(inSource);
    return returnVal;
}
