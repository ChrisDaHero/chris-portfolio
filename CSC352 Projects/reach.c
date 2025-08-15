/*
 * File: reach.c
 * Author: Chris Pena
 * This file will model a directed graph and return 0 if a direct path
 * is found given certain commands and return 1 if a path isn't found.
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>

typedef struct v {
  // struct for vertex
  char *name;
  struct e *edges;
  struct v *next;
  int visited;
} vertex;

typedef struct e {
  // struct for edge
  vertex *to;
  struct e *next;
} edge;

//goodName returns 1 if str is a valid node name and 0 otherwise
int goodName(char *str) {
  if (strlen(str) > 64)
    return 0;
  while (*str) {
    if (!isalnum(*str))
      return 0;
    ++str;
  }
  return 1;
}

//findVertex returns a pointer to the vertex with name, or NULL
//if no such vertex exits
vertex *findVertex(char *name, vertex *hd) {
  while (hd) {
    if (!strcmp(hd->name, name))
      return hd;
    hd = hd->next;
  }
  return hd;
}

//addVertex adds a vertex with name "name" to the hd of the list
//pointed at by hd and returns the address that vertex
vertex *addVertex(char *name, vertex *hd) {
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

//addEdge adds an edge from vertex named n1 to the one named n2
//It returns 1 if there was an error and 0 otherwise
int addEdge(char *n1, char *n2, vertex *hd) {
  edge *newEdge;
  vertex *v1, *v2;
  if (!(v1 = findVertex(n1, hd))) {
    fprintf(stderr,"Bad vertex name %s\n", n1);
    return 1;
  }
  if (!(v2 = findVertex(n2, hd))) {
    fprintf(stderr,"Bad vertex name %s\n", n2);
    return 1;
  }
  newEdge = malloc(sizeof(edge));
  if (!newEdge) {
    perror("memory");
    exit(1);
  }
  newEdge->to = v2;
  newEdge->next = v1->edges;
  v1->edges = newEdge;


  return 0;
}

//dfs runs a depth first search to try to find v2 from v1
//it returns 1 if there is a path and 0 otherwise
int dfs(vertex *v1, vertex *v2) {
  edge *eptr;

  if (v1 == v2)
    return 1;
  if (v1->visited)
    return 0;
  v1->visited = 1;
  for (eptr = v1->edges; eptr; eptr = eptr->next)
    if (dfs(eptr->to, v2))
      return 1;
  return 0;
}

//pathSearch looks to see if there is a path from the vertex named
//n1 to the vertex named n2. It prints 1 if there is and 0 otherwise
//it returns 1 if there was an error and 0 otherwise
int pathSearch(char *n1, char *n2, vertex *hd) {
  vertex *v1, *v2, *ptr;

  if (!(v1 = findVertex(n1, hd))) {
    fprintf(stderr,"Bad vertex name %s\n", n1);
    return 1;
  }
  if (!(v2 = findVertex(n2, hd))) {
    fprintf(stderr,"Bad vertex name %s\n", n2);
    return 1;
  }
  for (ptr = hd; ptr; ptr = ptr->next)
    ptr->visited = 0;
  printf("%d\n", dfs(v1, v2));
  return 0;
}

//freeList frees the memory used by the list pointed at by hd
void freeList(vertex *hd) {
  vertex *tvptr;
  edge *ptr1, *ptr2;

  while (hd) {
    free(hd->name);
    ptr1 = hd->edges;
    while(ptr1) {
      ptr2 = ptr1->next;
      free(ptr1);
      ptr1 = ptr2;
    }
    tvptr = hd->next;
    free(hd);
    hd = tvptr;
  }
}

//processInput is the main part of the program that reads the input,
//parses it, and executes its commands. It returns 1 if there was an
//error in the input and 0 otherwise.
int processInput(FILE *in) {
  int errSeen = 0;
  char *line = NULL;
  size_t sz = 0;
  char op[4], arg1[66], arg2[66], arg3[2];
  int numArgs;
  vertex *hd = NULL;

  while (getline(&line, &sz, in) > 0) {
    numArgs = sscanf(line,"%3s%65s%65s%1s", op, arg1, arg2, arg3);
    if (numArgs < 2) {
      fprintf(stderr, "Too few arguments: %s", line);
      errSeen = 1;
      continue;
    }
    if (!strcmp(op, "@n")) {
      if (numArgs != 2) {
        fprintf(stderr, "Too many arguments: %s", line);
        errSeen = 1;
        continue;
      }
      if (!goodName(arg1) || findVertex(arg1, hd)) {
        fprintf(stderr, "Bad or repeated name: %s\n", arg1);
        errSeen = 1;
        continue;
      }
      hd = addVertex(arg1, hd);
    } else if (numArgs != 3) {
      fprintf(stderr, "Wrong number of arguments: %s\n", line);
      errSeen = 1;
      continue;
    } else if (!strcmp(op, "@e")) {
      errSeen = addEdge(arg1, arg2, hd) || errSeen;
    } else if (!strcmp(op, "@q")) {
      errSeen = pathSearch(arg1, arg2, hd) || errSeen;
    } else {
      fprintf(stderr,"Bad operation %s\n", op);
      errSeen = 1;
    }
  }
  free(line);
  freeList(hd);
  return errSeen;
}

int main(int argc, char *argv[]) {
  FILE *inSource = stdin;
  int errSeen = 0;

  if (argc > 1) {
    if (argc > 2) {
      fprintf(stderr, "WARNING: too many arguments\n");
      errSeen = 1;
    }
    inSource = fopen(argv[1], "r");
    if (inSource == NULL) {
      perror(argv[1]);
      return 1;
    }
  }
  errSeen = processInput(inSource) || errSeen;

  fclose(inSource);
  return errSeen;
}
