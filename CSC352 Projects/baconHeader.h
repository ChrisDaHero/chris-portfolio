/*
 * baconHeader is a h file which is useful in connecting
 * baconGraph to baconFinal
 *
 */

#ifndef BACONHEADER_H
#define BACONHEADER_H

extern int returnVal;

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
 actor *allActors;
 movie *allMovies;
} finalgraph;

actor *findActor(char *name, actor *hd);

movie *findMovie(char *name, movie *hd);

actor *addActor(char *name, actor *hd);

movie *addMovie(char *name, movie *hd);

void removeTrailing(char *s);

int addEdgeActorToMovie(char *currName, char *currMovie, actor *actorHd, movie *hdMovie);

int addEdgeMovieToActor(char *currName, char *currMovie, actor *actorHd, movie *hdMovie);

void freeActorList(actor *hd);

void freeMovieList(movie *hd);

finalgraph *readFile(char *filename);



#endif //BACONHEADER_H
