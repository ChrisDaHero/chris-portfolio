/*
 * File: myCodeGen
 * Author: Chris G. Peña
 * Purpose: This file will cover all the necessary implementations for Code Generation
 * for our Parser! When the command line argument --gen_code is specified in myParser
 * functions and implementation from this file will be used to perform processing of function
 * println(expr). For each function in input the AST will be traversed to generate a list of three
 * address code instructions at each AST node and will traverse said three address code at the root
 * of the AST and emit MIPS assembly code to stdout.
 */

#include <ctype.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "ast.h"


struct instructions {
 /*
  * Struct which will contain info for the current instructions sources and destination
  * along with information for the operation type!
  */
 char *src1;    // in table have this be source 1
 char *src2;    // in table have this be source 2
 char *destination;    // in table have this be the destination when generating three address code
 NodeType op;      // operation type of instruction i.e will be call
 struct instructions *next;
};


struct temporary {
 /*
  * struct which contains all the temporary labels wow!
  */
 char *tempName;
 NodeType type; // operation type of temporary
 int offset;
};


struct instructions *newInstruction(NodeType opType, char *src1, char *src2, char *destination) {
 /*
  * Auxilary routine from slide will create a new instruction and fill in the arguments supplied.
  * Will ultimately return a pointer to the result
  */
 struct instructions *nInstruction = malloc(sizeof(struct instructions));
 if (!nInstruction) {
  fprintf(stderr, "Memory allocation error\n");
  exit(1);
 }

 nInstruction -> op = opType;
 nInstruction->src1 = src1 ? strdup(src1) : strdup("");
 nInstruction->src2 = src2 ? strdup(src2) : strdup("");
 nInstruction->destination = destination ? strdup(destination) : strdup("");
 nInstruction -> next = NULL;
 return nInstruction;
}


struct instructions *instructionConcat(struct instructions *head, struct instructions *tail) {
 if (!head) {
  return tail;
 }

 if (!tail) {
  return head;
 }

 struct instructions *newInstruction = head;
 while (newInstruction->next) {
  newInstruction = newInstruction->next;
 }
 newInstruction->next = tail;
 return head;
}


static int tmpNum = 0;   // will start at 0 and increment based on increase amount of temporaries
static int offset = -4; // offset amount will be -4 wow! possibly reset back to -4 when entering another function!

struct temporary *newTemp(NodeType typename) {
 /*
  * Auxilary routine which will create a symbol table entry for a new temporary
  */
 char tmp[100] = "tmp"; // create just tmp to create name
 char cooltmp[100]; // will be integer turned into char wow!
 sprintf(cooltmp, "%d", tmpNum); // cooltmp will become the string version of the current tmpNum
 strcat(tmp, cooltmp); // tmp then becomes concat of tmp and string of num so tmp0 then tmp1 and so on
 tmpNum++; // increase tmpNum

 struct temporary *ntemp = malloc(sizeof(struct temporary));
 if (!ntemp) {
  fprintf(stderr, "Memory allocation error\n");
  exit(1);
 }
 ntemp -> tempName = strdup(tmp);  // create a new name that doesn't conflict will make tmp0 and iterations
 ntemp -> type = typename;
 ntemp -> offset = offset;

 offset = offset - 4;

 return ntemp;
}

int label_num = 0;
struct instructions *newLabel() {
 /*
  * Will return a new label instruction!
  */
 char Label[64];
 sprintf(Label, "_L%d:", label_num);
 label_num++;
 return newInstruction(LABEL, strdup(Label), NULL, NULL); // per slides

}


int num = 0;
char *offsetHelper(const char *ptr) {
 static char location[64];

 if (isdigit(ptr[0]) == '_') {
  return (char*) ptr;
 }

 if (sscanf(ptr, "tmp%d", &num) == 1) {
  // is a num lol
  int offset = -4 * (num + 1); // theoretically increases num each time!
  sprintf(location, "%d($fp)", offset);
  return location;
 }
 return (char *) ptr;
}


// TODO: Expand codeGen for all node types
void codeGen(ASTnode *E, const char *trueDst, char *falseDst) {
 if (E == NULL) {
  return;
 }

 switch (E -> ntype) {
  case FUNC_CALL: {
   struct ast_node *argList = func_call_args(E);

   struct instructions *ArgCode = NULL;

   int argCount = 0;

   // do return stuff anyway!!!
   // below is E -> place = newtemp(intconst)
   struct temporary *returnTemp = NULL;
   returnTemp = newTemp(INTCONST);
   E -> place = returnTemp -> tempName;


   while (argList) {
    struct ast_node *headExpr = expr_list_head(argList);

    codeGen(headExpr, NULL, NULL);

    ArgCode = instructionConcat(ArgCode, headExpr -> code);

    struct instructions *parameterInstructions = newInstruction(PARAM, headExpr -> place, "", "");

    ArgCode = instructionConcat(ArgCode, parameterInstructions);

    argCount++;
    argList = expr_list_rest(argList);
   }


   // Call instruction required
   char *nameoffunction = func_call_callee(E);

   char argumentCount[100];

   sprintf(argumentCount, "%d", argCount);

   struct instructions *CallCode = newInstruction(FUNC_CALL, nameoffunction, argumentCount, NULL);
   // add call instruc
   ArgCode = instructionConcat(ArgCode, CallCode);
   E -> code = ArgCode;


   // add retrieve instruction
   struct instructions *retrieveCode = newInstruction(RETRIEVE, NULL, NULL, E -> place);
   // add retrieve instruct
   ArgCode = instructionConcat(ArgCode, retrieveCode);
   E -> code = ArgCode;
   break;
  }


  case INTCONST: {
   struct temporary *temp = NULL;
   temp = newTemp(INTCONST);
   E -> place = strdup(temp -> tempName);
   // turn the int in E -> int into a string
   char coolStr[100];
   sprintf(coolStr, "%d", E -> num); // will turn int into string so in general the value of the integer constant

   E -> code = newInstruction(ASSG, coolStr, NULL, E -> place);
   break;
  }

  case ASSG: {
   struct instructions *lftcode = NULL;
   struct instructions *rghtcode = NULL;

   if (E -> child0) {
    codeGen(E -> child0, NULL, NULL);
    lftcode = E -> child0 -> code;
   }

   if (E -> child1) {
    codeGen(E -> child1, NULL, NULL);
    rghtcode = E -> child1 -> code;
   }

   // need to concat stmts
   struct instructions *firstCombo = instructionConcat(lftcode, rghtcode);

   // create instructions
   struct instructions *assgInstruction = newInstruction(ASSG, E -> child1 -> place, NULL, E -> child0 -> place);

   // concat the second statement and place it in the code
   E -> code = instructionConcat(firstCombo, assgInstruction); // then sets S.code to the concatenation
   break;
  }

  case FUNC_DEF: {
   char *functionName = func_def_name(E); // get func name

   struct instructions *enterInstruction = newInstruction(ENTER, "enter", functionName, ""); // contains enter instruction for func defn
   enterInstruction -> next = NULL;

   struct ast_node *body_nodes = func_def_body(E); // func_def_body returns a pointer to the AST that is the function body of the function that ptr points to

   codeGen(body_nodes, NULL, NULL);  // call codeGen_stmt on these nodes

   struct instructions *bodyInstructions = body_nodes -> code;

   struct instructions *leaveInstruction = newInstruction(LEAVE, "leave", functionName, "");

   leaveInstruction -> next = NULL;

   struct instructions *firstConcat = instructionConcat(enterInstruction, bodyInstructions);

   struct instructions *defCode = instructionConcat(firstConcat, leaveInstruction);

   E -> code = defCode;

   break;
  }

  case STMT_LIST: {
   struct instructions *firstCode = NULL;
   struct instructions *lastCode = NULL;

   if (E -> child0) {
    codeGen(E -> child0, NULL, NULL); // child0
    firstCode = E -> child0 -> code;
   }

   if (E -> child1) {
    codeGen(E -> child1, NULL, NULL);
    lastCode = E -> child1 -> code;
   }


   E -> code = instructionConcat(firstCode, lastCode); // concat the instructions
   break;
  }


  case IF: {
   // create the three labels
   struct instructions *Lthen = newLabel();
   struct instructions *Lelse = newLabel();
   struct instructions *Lafter = newLabel(); // create my label instructions!

   codeGen(E -> child0, Lthen -> src1, Lelse -> src1); // basically do codeGen_bool B will be S -> child0
   codeGen(E -> child1, NULL, NULL); // S1 is child1 cause its where the then is at
   codeGen(E -> child2, NULL, NULL); // S2 is child2 in if statements same with child2 its where the else is at

   E -> code = E -> child0 -> code; // set code to B.code or the code in child0
   struct instructions *conditionalCombo1 = instructionConcat(Lthen, E -> child1 -> code);

   E -> code = instructionConcat(E -> code, conditionalCombo1); // concat the first combo Lthen and S1.code

   // then concat with a newinst
   E -> code = instructionConcat(E -> code, newInstruction(GOTO, NULL, NULL, Lafter -> src1)); // in a label src1 is the char representation

   // concat with L else
   E -> code = instructionConcat(E -> code, Lelse);

   // concat with S2.code
   E -> code = instructionConcat(E -> code, E -> child2 -> code);

   // concat with Lafter
   E -> code = instructionConcat(E -> code, Lafter);
   break;

  }


  case WHILE: {
   // create the labels
   struct instructions *Ltop = newLabel();
   struct instructions *Leval = newLabel();
   struct instructions *Lafter = newLabel();

   // call codeGen_bool(B, Ltop, Lafter)
   codeGen(E -> child0, Ltop -> src1, Lafter -> src1);

   codeGen(E -> child1, NULL, NULL); // call codeGen_stmt on the body of the node

   E -> code = newInstruction(GOTO, NULL, NULL, Leval -> src1); // create the instruction and set it

   E -> code = instructionConcat(E -> code, Ltop); // concat with Ltop

   E -> code = instructionConcat(E -> code, E -> child1 -> code); // concat with code from S1 -> code

   E -> code = instructionConcat(E -> code, Leval); // concat with Leval

   E -> code = instructionConcat(E -> code, E -> child0 -> code); // concat with B.code

   E -> code = instructionConcat(E -> code, Lafter); // finally concat with Lafter
   break;
  }

  case EQ:
  case NE:
  case LE:
  case LT:
  case GE:
  case GT: {
   codeGen(E -> child0, NULL, NULL); // left operand should go on E1 for all logical expressions
   codeGen(E -> child1, NULL, NULL); // right operand should give on E2 for all logical expressions
   E -> code = E -> child0 -> code; // set E code to child0 code

   switch (E -> ntype) {
    case EQ:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats E1 with E2  code!
    struct instructions *trueinstruction0 = newInstruction(EQ, E -> child0 -> place, E -> child1 -> place, (char*) trueDst); // create instruction for EQ
    struct instructions *falseinstructions0 = newInstruction(GOTO, NULL, NULL, (char*) falseDst); // create GOTO instruction!
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction0);
    E -> code = instructionConcat(E -> code, falseinstructions0);
    break;


    case NE:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats with E2 code!
    struct instructions *trueinstruction1 = newInstruction(NE, E -> child0 -> place, E -> child1 -> place, (char*) trueDst);
    struct instructions *falseinstructions1 = newInstruction(GOTO, NULL, NULL, (char*) falseDst);
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction1);
    E -> code = instructionConcat(E -> code, falseinstructions1);
    break;

    case LE:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats with E2 code!
    struct instructions *trueinstruction2 = newInstruction(LE, E -> child0 -> place, E -> child1 -> place, (char*) trueDst);
    struct instructions *falseinstructions2 = newInstruction(GOTO, NULL, NULL, (char*) falseDst);
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction2);
    E -> code = instructionConcat(E -> code, falseinstructions2);
    break;

    case LT:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats with E2 code!
    struct instructions *trueinstruction3 = newInstruction(LT, E -> child0 -> place, E -> child1 -> place, (char*) trueDst);
    struct instructions *falseinstructions3 = newInstruction(GOTO, NULL, NULL, (char*) falseDst);
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction3);
    E -> code = instructionConcat(E -> code, falseinstructions3);
    break;

    case GE:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats with E2 code!
    struct instructions *trueinstruction4 = newInstruction(GE, E -> child0 -> place, E -> child1 -> place, (char*) trueDst);
    struct instructions *falseinstructions4 = newInstruction(GOTO, NULL, NULL, (char*) falseDst);
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction4);
    E -> code = instructionConcat(E -> code, falseinstructions4);
    break;

    case GT:
     E -> code = instructionConcat(E -> code, E -> child1 -> code); // concats with E2 code!
    struct instructions *trueinstruction5 = newInstruction(GT, E -> child0 -> place, E -> child1 -> place, (char*) trueDst);
    struct instructions *falseinstructions5 = newInstruction(GOTO, NULL, NULL, (char*) falseDst);
    // concat both of em!!!!
    E -> code = instructionConcat(E -> code, trueinstruction5);
    E -> code = instructionConcat(E -> code, falseinstructions5);
    break;

    default:
     break;
   }

  }
  default:
   break;
 }
}

int is_numeric(const char *str) {
 if (str == NULL || *str == '\0') {
  return 1;
 }
 while (*str != '\0') {
  if (!isdigit(*str)) {
   return 1;
  }
  str++;
 }
 return 0;

}


void processThreeInstruction(ASTnode *currNode) {
 if (currNode == NULL) {
  return;
 }


 if (currNode -> code != NULL) {
  struct instructions *currInstruction = currNode -> code;
  while (currInstruction != NULL) {
   switch (currInstruction -> op) {

    case ENTER:
     // ENTER is pretty rock solid impossible to mess this one up (lol)
     // will print MIPS code for ENTER cases!
      printf("_%s:\n", currInstruction -> src2); // src2 contains the name of the function
    printf(" # enter the function %s\n", currInstruction -> src2); // comment for clarity

    printf(" la $sp, -8($sp)\n");  // allocate space for old $fp and $ra
    printf(" sw $fp, 4($sp)\n"); // save old $fp
    printf(" sw $ra, 0($sp)\n"); // save return address
    printf(" la $fp, 0($sp)\n"); // set up frame pointer
    printf(" la $sp, -12($sp)\n"); // allocate stack frame lets make it -12 for the sake of the code
    break;

    // same thing with leave it literally in the guide word for word
    case LEAVE:
     printf(" # need to leave %s\n", currInstruction -> src2); // comment in mips for my sake
    printf(" la $sp, 0($fp)\n"); // deallocate locals
    printf(" lw $ra, 0($sp)\n"); // restore return address
    printf(" lw $fp, 4($sp)\n"); // restore frame pointer
    printf(" la $sp, 8($sp)\n"); // restore stack pointer

    printf(" # return here as well\n");
    printf(" jr $ra\n");
    break;

    case FUNC_CALL:
     printf(" # need to call %s and it has %s arguments\n", currInstruction -> src1, currInstruction -> src2);
    printf(" jal _%s\n", currInstruction -> src1); // name of instruction

    // then need to do la $sp, k($sp) with k being the bytes occupied which is 4 * number of params
    printf("la $sp, %d($sp)\n", atoi(currInstruction -> src2) * 4); // num of params times 4
    break;

    case LABEL:
     printf("%s\n", currInstruction -> src1);
     break;

    case PARAM:
     printf(" # PARAM: stuff should go here %s\n", currInstruction -> src1);
     printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1)); // load into random temp
     printf(" la $sp, -4($sp)\n"); // and push value
     printf(" sw $t0, 0($sp)\n");
      break;

    case ASSG: { // would it be cringe
     if (is_numeric(currInstruction -> src1) != 0) { // if src1 is a number
      printf(" # ASSG stuff here as well \n");
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1)); // load into a temporary src1 is tmp0
      printf(" sw $t0, %s\n", offsetHelper(currInstruction -> destination));
      break;
     }

     // number sooooo
     printf(" # ASSG stuff here as well \n");
     printf(" li $t0, %s\n", currInstruction -> src1);
     printf(" sw $t0, %s\n", offsetHelper(currInstruction -> destination));
     break;
    }


    case EQ: {
     printf(" # EQ stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1)); // load src1 and 2
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src2));
      printf(" beq $t0, $t1, %s\n", currInstruction -> destination); // might be wring but go to destination if eq
      break;
     }

     // otherwise is an int
     printf(" li $t0, %s\n", currInstruction -> src1); // load src1 and 2
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" beq $t0, $t1, %s\n", currInstruction -> destination); // might be wring but go to destination if eq
     break;
    }


    case NE: {
     printf(" # NE stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1));
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src2));
      printf(" bne $t0, $t1, %s\n", currInstruction -> destination); // same thing but bne is branch not equal
      break;
     }
     // otherwise is an int
     printf(" li $t0, %s\n", currInstruction -> src1); // load src1 and 2
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" bne $t0, $t1, %s\n", currInstruction -> destination); // might be wring but go to destination if eq
     break;
    }


    case LE: {
     printf(" # LE stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1));
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src2));
      printf(" ble $t0, $t1, %s\n", currInstruction -> destination); // ble for le
      break;
     }
     // otherwise is an int
     printf(" li $t0, %s\n", currInstruction -> src1); // load src1 and 2
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" ble $t0, $t1, %s\n", currInstruction -> destination); // might be wring but go to destination if eq
     break;
    }


    case LT: {
     printf(" # LT stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1));
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src2));
      printf(" blt $t0, $t1, %s\n", currInstruction -> destination);
      break;
     }
     printf(" li $t0, %s\n", currInstruction -> src1);
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" blt $t0, $t1, %s\n", currInstruction -> destination);
     break;
    }


    case GE: {
     printf(" # GE stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1));
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src2));
      printf(" bge $t0, $t1,  %s\n", currInstruction -> destination);
      break;
     }
     printf(" li $t0, %s\n", currInstruction -> src1);
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" bge $t0, $t1, %s\n", currInstruction -> destination);
     break;
    }


    case GT: {
     printf(" # GT stuff here \n");
     if (is_numeric(currInstruction -> src1) != 0) {
      printf(" lw $t0, %s\n", offsetHelper(currInstruction -> src1));
      printf(" lw $t1, %s\n", offsetHelper(currInstruction -> src1));
      printf(" bgt $t0, $t1, %s\n", currInstruction -> destination); // gt is branch greater than
      break;
     }


     printf(" li $t0, %s\n", currInstruction -> src1);
     printf(" li $t1, %s\n", currInstruction -> src2);
     printf(" bgt $t0, $t1, %s\n", currInstruction -> destination);
    }


    case GOTO:
     printf(" # GOTO stuff here \n");
     printf(" j %s\n", currInstruction -> destination); // jump to destination in GOTO
     break;

    case RETRIEVE:
     printf(" # RETRIEVE stuff here \n");
     printf(" sw $v0, %s\n", offsetHelper(currInstruction -> destination));
     break;



    default: // default otherwsise dont print anything
     printf(" # Unhandled opcode (%d) for instruction with src1: %s, src2: %s, dest: %s\n",
                           currInstruction->op,
                           currInstruction->src1 ? currInstruction->src1 : "NULL",
                           currInstruction->src2 ? currInstruction->src2 : "NULL",
                           currInstruction->destination ? currInstruction->destination : "NULL");
     break;
   }
   currInstruction = currInstruction -> next; // go to next instruction
  }
 }
}


void print_MIPS_code(ASTnode *tree) {
 /*
  * This function will be the one that outputs the MIPS code if desired in
  * myParser TODO: FINISH Implementation
  */
 // if this flag is up will process the AST and do all the generate code stuff
 codeGen(tree, NULL, NULL); // generate code from root
 processThreeInstruction(tree); // process and print the MIPS code
}


