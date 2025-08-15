/*
* File: myParser
* Author: Chris G. Peña
* Purpose: This program will implement a function parse() which will use my scanner myScanner
* to tokenize the input read from stdin and extend myScanner to also keep track of line numbers in the
* input so that the parser can print out a line when a syntax error is found. The syntax rules are from the
* G0 language rules and will return 0 if no error is found and 1 if an error is found.
*/


#include <assert.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#include "scanner.h"
#include "ast.h"
int errorcode = 0; // my error code integer
Token coolToken; // as name implies is my currentToken
extern int get_token(); // function from myScanner
extern int line_number; // need line number
extern char *lexeme; // going to need the current lexeme of ID to add to the linked lists
extern int chk_decl_flag; // additionally going to need chk_decl_flag to start checking semantic rules
extern int print_ast_flag; // need my print_ast_flag
extern int gen_code_flag; // need that generate code flag
int curr_argument_count = 0;
char *helper_function_name;

// number which keeps track of the amount of arguments for each function will be turned to zero once the amount is found


struct globalStack {
    /*
     * I'm going to use a linked list to simulate the stack experience since I'm more used to them.
     * Identifiers will be added here if created in the global space and contain lexeme or "name" of
     * identifier and also type info. Either a function or variable in the global sphere
     */
    char *name; // when created and added to the global stack will add name info
    char *type; // and also add the type. global can have variables or functions Local does not
    int argumentCount;
    // in assg2M2 the number of arguments in the call must be equal to the number of arguments in x's declaration
    struct globalStack *next; // always need next in linked list :)
};


struct localStack {
    /*
     * Linked list will be used here as well to track the local variables inside of functions.
     * Will eventually be deleted unfortunately at the end of local checks
     */
    char *name; // when created and added needs name of ID
    char *type; // also has a type to it. Will only be a variable since you can't create functions in functions
    struct localStack *next; // always need next in linked list :)
};

// moved symbtable and astnode stuff to header file yahoo!
ASTnode *AstRoot = NULL; // create a global for the root node since I need to use it globally and print with it
ASTnode *currNode = NULL;


ASTnode *createASTnode() {
    ASTnode *node = calloc(1, sizeof(ASTnode));
    if (!node) {
        fprintf(stderr, "Out of space\n");
        exit(1);
    }
    node->ntype = DUMMY; // set a default
    node->funcName = NULL;
    node->st_ref = NULL;
    node->child0 = NULL;
    node->child1 = NULL;
    node->child2 = NULL;
    node->code = NULL;
    node->place = NULL;
    return node;
}


// going to add a function prototype for opt_stmt_list to allow calls to each other in space
ASTnode *opt_statement_list_check(struct globalStack **globalStack, struct localStack **localStack);

void addGlobalLexemes(struct globalStack **nodeHead, char *name, char *type) {
    /*
     * addGlobalLexemes will basically be my function that adds lexemes to the global
     * linked list along with the type of lexeme it is either a function or variable
     * and will only be used to add lexemes which we are sure are not here already as that can only happen
     * once which is neat!
     */
    struct globalStack *tmpNode = malloc(sizeof(struct globalStack)); // create tmpNode
    if (tmpNode == NULL) {
        fprintf(stderr, "Memory allocation error\n");
        exit(1);
    }
    // add name and type to linked list
    tmpNode->name = strdup(name);
    tmpNode->type = strdup(type);
    tmpNode->next = *nodeHead;
    *nodeHead = tmpNode;
}


void addLocalLexemes(struct localStack **nodeHead, char *name, char *type) {
    /*
     * same as global stack can only add things locally once but gets pretty much deleted/refreshed
     * once you exit the local scope of being in a function. Some additional rules for this like
     * functions can't call a function on a funciton and if you call a function it has to exist.
     */
    struct localStack *tmpNode = malloc(sizeof(struct localStack));
    if (tmpNode == NULL) {
        fprintf(stderr, "Memory allocation error\n");
        exit(1);
    }
    // add name and type to list
    tmpNode->name = strdup(name);
    tmpNode->type = strdup(type);
    tmpNode->next = *nodeHead;
    *nodeHead = tmpNode;
}

// gonna prototype this too
void addToASTSymbolTable(SymTbNode **nodeHead, char *name, char *type);


void errorMessage(char *additionalInfo) {
    char *additionalInfoStr = strdup(additionalInfo);
    fprintf(stderr, "ERROR IN LINE %d. exit status = 1 ERROR %s\n", line_number, additionalInfoStr);
    exit(1);
}


int globalSearch(struct globalStack *nodeHead, char *name, char *type) {
    /*
     * This function will go through the current globalStack and search for the name and type
     * of function and if it matches it will return 1 otherwise it will return 0 letting you
     * know what your looking for isn't here! A little weird here but follow me if strcmp and type match return 2
     */
    struct globalStack *ptr = nodeHead; // will point to the head of a list and check all nodes
    while (ptr != NULL) {
        if (strcmp(ptr->name, name) == 0) {
            if (strcmp(ptr->type, type) == 0) {
                return 2; // both name and type match so return 2 for checking if something is a valid function
            }
            return 1; // if name matches but not type boom problem return 1 (so later check 2 and 1)
        }
        ptr = ptr->next; // move to next item in ptr
    }
    return 0; // never found return 0
}


int addargumentcount(struct globalStack *nodeHead, char *name, char *type) {
    /*
     * helper which will go through linked list and search for a node and once found will add
     * the argument count to that node!
     */
    struct globalStack *ptr = nodeHead;
    while (ptr != NULL) {
        // look for specific name of node and
        if (strcmp(ptr->name, name) == 0) {
            // if found
            if (strcmp(ptr->type, type) == 0) {
                // and type is good
                ptr->argumentCount = curr_argument_count; // set the amount of arguments for the function
                return 0;
            }
        }
        ptr = ptr->next;
    }
    errorMessage("argument count error");
    return 1;
}

int checkargumentcount(struct globalStack *nodeHead, char *name) {
    /*
     * helpful function which checks if the function your searching has the same amount of arguments as the call
     * if not or not even a function error out. if the match is good return 0
     */
    struct globalStack *ptr = nodeHead;

    while (ptr != NULL) {
        if (strcmp(ptr->name, name) == 0) {
            if (ptr->argumentCount != curr_argument_count) {
                errorMessage("Argument count error wrong amount of args");
                return 1;
            }
            return 0;
        }
        ptr = ptr->next;
    }
    return 0;
}

int localSearch(struct localStack *nodeHead, char *name, char *type) {
    /*
     * Same as globalSearch will go through locally and search for name and type
     * and if there is a match in name and type will return 1 otherwise will return 0
     */
    struct localStack *ptr = nodeHead;
    while (ptr != NULL) {
        if (strcmp(ptr->name, name) == 0) {
            if (strcmp(ptr->type, type) == 0) {
                return 1; // both name and type match so return 1
            }
            return 1; // cant have multiple of same name in local space
        }
        ptr = ptr->next; // move to next item in list
    }
    return 0; // otherwise not found
}

void freelocalStack(struct localStack **nodeHead) {
    /*
     * this function will free up the local linked list when called at tend of local space
     */
    struct localStack *ptr = *nodeHead;
    struct localStack *next;


    while (ptr != NULL) {
        next = ptr->next;
        free(ptr->name);
        free(ptr->type);
        free(ptr);
        ptr = next;
    }
    *nodeHead = NULL;
}


int matchToken(Token checkToken) {
    /*
     * Will check if the token matches and if so will go to next one
     * and return 0.
     */
    // token will be checked
    if (coolToken == checkToken) {
        // if token is same
        coolToken = get_token(); // go to next token with get_token() function
        return 0; // function will return 0 if good to proceed
    }
    // otherwise will print error message and return 1 and NOT go to the next token!
    errorMessage("Mismatched Token");
    return 1;
}

Token saveToken; // need to save the relop token for a separate function


int arithop() {
    /*
     * arithop is a new function for assg4 milestone 1 anf will check if any of the arith
     * tokens show up. If all good will consume token and return 0 otherwise errormessage.
     */
    if (coolToken == opADD || coolToken == opSUB || coolToken == opMUL || coolToken == opDIV) {
        matchToken(coolToken);
        return 0;
    }
    errorMessage("Mismatched Token Not arith");
    return 1;
}


int logicalop() {
    /*
     * logicalop is two possible tokens opAND or opOR
     */
    if (coolToken == opAND || coolToken == opOR) {
        matchToken(coolToken);
        return 0;
    }
    errorMessage("Mismatched Token not logical op");
    return 1;
}


int relop() {
    /*
     * relop is a new function added in assg2 milestone 2 and will check if any of the operations
     * otherwsie will give you an error. Method will check if token is equal operation and if
     * so will consume the token and return 0
     */
    if (coolToken == opEQ || coolToken == opNE || coolToken == opLE || coolToken == opLT
        || coolToken == opGE || coolToken == opGT) {
        // if token matches any of the above will consume token and return 0
        //
        saveToken = coolToken; // need to save this token for the bool_exp function
        matchToken(coolToken);
        return 0;
    }
    errorMessage("Mismatched Token Not relop");
    return 1;
}


// Need prototype for fn_call_check
ASTnode *fn_call_check(struct globalStack **globalHead, struct localStack **localHead);

// Need prototype for arith_exp as well
ASTnode *arith_exp(struct globalStack **globalHead, struct localStack **localHead);


ASTnode *thirdLayerExp(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * For assg4 M1 need to break up arith_exp into pieces this handles the "original" checks in
     * the grammar i.e the checks for ID, INTCON and new stuff like LPAREN arith_exp RPAREN etc.
     *
     */
    ASTnode *ast = createASTnode();

    if (coolToken == ID) {
        if (chk_decl_flag == 1) {
            if (globalSearch(*globalHead, lexeme, "variable") == 0 &&
                globalSearch(*globalHead, lexeme, "function") == 0 &&
                localSearch(*localHead, lexeme, "variable") == 0) {
                errorMessage("ID not found global or local in thirdlayer");
                }
        }
        char *saveToken = strdup(lexeme);
        matchToken(coolToken); // consume token for ID


        if (coolToken != LPAREN) { // if next token isn't LPAREN it's just ID by itself
            if (chk_decl_flag == 1) {
                // if chk_decl is a thing gotta check if function included is actually a function
                if (globalSearch(*globalHead, saveToken, "function") == 2 &&
                    localSearch(*localHead, saveToken, "variable") == 0) {
                    errorMessage("Function cannot be used in non function call situations");
                }
            }


            // create AST for ID
            ast->ntype = IDENTIFIER;
            ast->st_ref = malloc(sizeof(SymTbNode));
            ast->st_ref->variableName = saveToken;
            ast->st_ref->next = NULL;
            return ast;
        }
        // otherwise if next token is LPAREN you know its a func_call
        free(ast);
        return fn_call_check(globalHead, localHead); // calls fn_call_check then returns

    }

    if (coolToken == INTCON) {
        // create AST for integer constant
        ast->ntype = INTCONST;
        ast->num = atoi(lexeme);
        matchToken(coolToken);
        return ast;
    }

    if (coolToken == LPAREN) {
        // new functionality ASSG4 M1 starts with LPAREN
        matchToken(coolToken); // consume token
        ASTnode *recurseNode = arith_exp(globalHead, localHead); // call arith_exp
        matchToken(RPAREN); // match RPAREN
        free(ast);
        return recurseNode;
    }


    if (coolToken == opSUB) {
        // new functionality starts with opSUB
        matchToken(coolToken); // consume opSUB token
        ASTnode *recurseNodeUnary = thirdLayerExp(globalHead, localHead);
        ast->ntype = UMINUS;
        ast -> child0 = recurseNodeUnary;
        return ast; // return
    }

    // otherwise it's an error if it doesn't fit any of the grammar for the thirdLayer
    errorMessage("Does not fit grammar in third layer arith_exp");
    return NULL;
}


ASTnode *endOfSecondLayerExp(struct globalStack **globalHead, struct localStack **localHead, ASTnode *leftNode) {
    /*
     * This function is a helperthe end of the second layer for exp and will check for multiplication
     * and division other wise its epsilon!
     */
    if (coolToken == opMUL || coolToken == opDIV) {
        Token currOp = coolToken;
        arithop(); // call arithop to consume the token
        ASTnode *rightOpNode = thirdLayerExp(globalHead, localHead); // call the last layer

        ASTnode *currOpNode = createASTnode();
        currOpNode->child0 = leftNode;
        currOpNode->child1 = rightOpNode;

        switch (currOp) {
            case opMUL:
                currOpNode->ntype = MUL;
                break;
            case opDIV:
                currOpNode->ntype = DIV;
                break;
            default:
                errorMessage("Does not fit MUL or DIV in EXP");
                break;
        }
        return endOfSecondLayerExp(globalHead, localHead, currOpNode); // recurse on itself!
    }
    // otherwise epsilon don't do anything and just return left node so it doesn't yell at me
    return leftNode;
}


ASTnode *secondLayerExp(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * Is composed of the second layer of checks for the unambiguous grammar for expr
     */
    ASTnode *leftCommand = thirdLayerExp(globalHead, localHead); // call on the thirdLayer
    return endOfSecondLayerExp(globalHead, localHead, leftCommand); // and then the end of the secondlayer
}


ASTnode *endOfFirstLayerExp(struct globalStack **globalHead, struct localStack **localHead, ASTnode *leftNode) {
    /*
     * Has grammar for the end of the firstLayer
     */
    if (coolToken == opADD || coolToken == opSUB) {
        Token saveOpToken = coolToken;
        arithop(); // consume add or sub token
        ASTnode *rightHandNode = secondLayerExp(globalHead, localHead); // call on secondLayer

        ASTnode *currOpNode = createASTnode();
        currOpNode->child0 = leftNode;
        currOpNode->child1 = rightHandNode;

        switch (saveOpToken) {
            case opADD:
                currOpNode->ntype = ADD;
                break;

            case opSUB:
                currOpNode->ntype = SUB;
                break;

            default:
                errorMessage("Does not fit ADD or SUB somehow in EXP");
                break;
        }

        return endOfFirstLayerExp(globalHead, localHead, currOpNode); // recurse
    }
    // otherwise its epsilon don't do anything and just return the left node lol
    return leftNode;
}


ASTnode *arith_exp(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * arith_exp is a new function introduced in assg2 milestone 2 and will check if token is
     * ID or INTCON and if either will consume token and return 0 otherwise return error and 1
     * With assg3 need to make it an ASTnode so it can recurively build on itself
     *
     * NOTE: Heavily changed due to ambiguity
     */
    ASTnode *leftSide = secondLayerExp(globalHead, localHead); // calls on the second layer
    return endOfFirstLayerExp(globalHead, localHead, leftSide); // then the end of the firstlayer for exp
}


ASTnode *expr_list(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * Will check arith_exp then check if next token is COMMA if so will consume token and recurse and then
     * return 0 once ready
     */
    // set the first exression to the returned node in arith_exp
    ASTnode *expression1 = arith_exp(globalHead, localHead);

    // create an ASTnode of all the expressions collected
    ASTnode *expressionCollection = createASTnode();
    expressionCollection->ntype = EXPR_LIST;
    // set child0 of the expression collection to child0 of the node
    expressionCollection->child0 = expression1;

    if (coolToken == COMMA) {
        matchToken(COMMA);
        if (chk_decl_flag == 1) {
            curr_argument_count += 1;
        }
        expressionCollection->child1 = expr_list(globalHead, localHead); // recurse!
    }
    return expressionCollection; // and then return 0 once any recursion is done
}


ASTnode *opt_expr_list(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * opt_expr_list finally gets a function of their own in assg2 milestone 2 which will check
     * if the first token is ID or INTCON and if so will expr_list done on itself otherwise
     * epsilon and return 0
     */
    if (coolToken == ID || coolToken == INTCON) {
        if (chk_decl_flag == 1) {
            curr_argument_count = 1; // so far one argument is found!!!!
        }
        // ID and INTCON are the potential tokens in arith_exp which is the first function called in expr_list
        return expr_list(globalHead, localHead); // call expr_list and if all good will return 0 and also the node
    }
    return NULL; // otherwise epsilon if all goes well
}


ASTnode *fn_call_check(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * Will check if LPAREN then opt_expr_list which
     * is just epsilon so will then check RPAREN and return 0
     * Modified it in a2M2 to remove chk_decl stuff to somewhere else and also consumption of ID
     * will only check LPAREN then expr_list then RPAREN
     */
    // create node for the function call and set name and type
    char *currFunction = strdup(helper_function_name);

    int currentargCount = curr_argument_count;
    curr_argument_count = 0; // reset argument count

    ASTnode *funccallNode = createASTnode();
    funccallNode -> ntype = FUNC_CALL;
    funccallNode->funcName = strdup(currFunction);


    matchToken(LPAREN); // consume token
    funccallNode->child0 = opt_expr_list(globalHead, localHead);

    if (chk_decl_flag == 1) {
        printf("%s\n", currFunction);
        if (globalSearch(*globalHead, currFunction, "function") != 2) {
            errorMessage("Global Function not found");
        }
        addargumentcount(*globalHead, currFunction, "function");

        checkargumentcount(*globalHead, currFunction);
    }

    matchToken(RPAREN); // then consume RPAREN

    curr_argument_count = currentargCount; // restore argument count for outer to inner
    return funccallNode;
}


ASTnode *secondLayerBool(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * secondLayerBool will in effect do what the old version of bool_exp used to do
     * call arith_exp then relop then arith_exp again
     */
    ASTnode *arithExp1 = arith_exp(globalHead, localHead); // calls arith_exp and naves it in a node
    Token saveToken = coolToken; // save the current token which for all intents and purposes should be a relop
    relop(); // then calls relop
    ASTnode *arithExp2 = arith_exp(globalHead, localHead); // then calls and make a second arithexpression

    ASTnode *operation = createASTnode();
    if (chk_decl_flag == 1) {
        switch (saveToken) {
            // will save to ast
            // switch based off of operation
            case opEQ:
                operation->ntype = EQ;
                break;
            case opNE:
                operation->ntype = NE;
                break;
            case opLE:
                operation->ntype = LE;
                break;
            case opLT:
                operation->ntype = LT;
                break;
            case opGE:
                operation->ntype = GE;
                break;
            case opGT:
                operation->ntype = GT;
                break;
            default:
                errorMessage("Somehow not any boolean in bool_exp");
        }
    }
    operation->child0 = arithExp1;
    operation->child1 = arithExp2;
    return operation;
}


ASTnode *restOfBool(struct globalStack **globalHead, struct localStack **localHead, ASTnode *leftNode) {
    if (coolToken == opAND || coolToken == opOR) {
        // first token for logical_op will be opAND or opOR
        Token saveToken = coolToken; // save the token

        logicalop(); // call logicalop if the token is a AND or OR
        ASTnode *nodeRight = secondLayerBool(globalHead, localHead); // then call secondLayerBool to create rightNode

        ASTnode *operation = createASTnode();
        operation->child0 = leftNode;
        operation->child1 = nodeRight;

        switch (saveToken) {
            case opAND:
                operation->ntype = AND;
                break;
            case opOR:
                operation->ntype = OR;
                break;
            default:
                errorMessage("Somehow not AND OR in first layer");
                break;
        }

        return restOfBool(globalHead, localHead, operation); // recurse!
    }
    // do nothing it's epsilon so just return the left Node to exit
    return leftNode;
}


ASTnode *bool_exp(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * bool_exp is a new function introduced in assg2 milestone 2 and will check arith_exp
     * then relop and then arith_exp again and if invalid at any step return error message
     */

    ASTnode *command = secondLayerBool(globalHead, localHead); // call secondLayer bool
    return restOfBool(globalHead, localHead, command); // then restofBool
}


int type_check() {
    /*
     * Will match a token to kwINT and will print success and
     * go to next token and return 0 otherwise error occurs
     */
    matchToken(kwINT); // will consume kwINT
    return 0;
}

int arrayIndex = 0; // a global integer we need for formals

int formals(struct localStack **localHead) {
    /*
     * formals is a new function introduced in this milestone which will match
     * type then ID and COMMA and formals if they follow.
     * EDITORS NOTE: I think formals is good new grammar wise
     */
    // need an array of params for AST functionality
    type_check();
    if (chk_decl_flag == 1) {
        // will do check_decl stuff here
        if (localSearch(*localHead, lexeme, "variable") == 0) {
            // will check if lexeme is in local linked list and add it
            addLocalLexemes(localHead, lexeme, "variable"); // if not add it
        } else {
            errorMessage("Local already exists in formals");
            return 1;
        }
    }

    // if flag is up need to add the lexeme to a different part in the array i.e 0-1-2
    AstRoot->arrayofparameters[arrayIndex] = strdup(lexeme);
    arrayIndex += 1; // increase the index each time


    matchToken(ID); // will consume token and lexeme
    if (chk_decl_flag == 1) {
        curr_argument_count += 1; // to track argument count and this is definetly in argument will count the value here
    }
    if (coolToken == COMMA) {
        matchToken(COMMA);
        return formals(localHead);
    }
    return 0;
}


int opt_formals(struct localStack **localHead) {
    /*
     * opt_formals now has a function which will be a call to epsilon or formals
     * Editors Note: I think this one is good too does not consume token and calls formals
     */

    if (coolToken == kwINT) {
        // if the currentToken is kwINT can be assumed will be a formal declaration
        return formals(localHead); // call formals and does not consume the currentToken
    }
    return 0; // otherwise it's epsilon we can move on
}

int true_id_list(struct globalStack **globalHead, struct localStack **localHead, int type) {
    /*
     * The "true" version of true_id_list which will cover the grammar of id_list form beginning to end
     * will also have a type integer when called. If 1 will check and add to a global linked list
     * if 2 will add to local search
     */
    if (chk_decl_flag == 1) {
        if (type == 1) {
            if (globalSearch(*globalHead, lexeme, "variable") == 0) {
                // add a check if in function already
                if (globalSearch(*globalHead, lexeme, "variable") != 0
                    || globalSearch(*globalHead, lexeme, "function") != 0) {
                    errorMessage("true_id_list error global variable already in functions");
                }

                // check if in global linked list
                addGlobalLexemes(globalHead, lexeme, "variable"); // if not add it
            } else {
                errorMessage("Global variable already exists in true_id_list");
                return 1;
            }
        } else if (type == 2) {
            if (localSearch(*localHead, lexeme, "variable") == 0) {
                addLocalLexemes(localHead, lexeme, "variable");
            } else {
                errorMessage("Local varible already exists in true_id_list");
                return 1;
            }
        }
    }
    matchToken(ID); // match ID  if next one is comma match that one and recurse if not return 0
    if (coolToken == COMMA) {
        matchToken(COMMA);
        return true_id_list(globalHead, localHead, type);
    }
    return 0;
}

int id_list(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * this part of id_list checks only for comma and if so will call id_list extra to recurse
     * otherwise will be epsilon because an ID was already found
     */

    if (coolToken == COMMA) {
        matchToken(COMMA); // will consume and return true_id_list
        return true_id_list(globalHead, localHead, 1); // it is a global scope so will be 1
    }
    return 0; // otherwise epsilon
}


int var_decl(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * Will match a token to type then id_list and then SEMI!
     * EDITORS NOTE: got rid of type and ID check because we are doing that somewhere else
     */

    if (id_list(globalHead, localHead) == 0) {
        // if valid
        // id_list returns 0 will then
        matchToken(SEMI); // will consume token

        // added fix to make sure next token after semi is an int or kwint otherwise error
        if (coolToken != EOF && coolToken != kwINT) {
            errorMessage("Token has to be kwINT it EOF in var_decl");
            return 1;
        }
        return 0;
    }
    errorMessage("Error in var_decl as id_list not valid");
    return 1;
}


int opt_var_decls(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * opt_var_decls is now also a function which will be a call to epsilon or var_decl then
     * recurse on itself
     * EDITORS NOTE: I think I fixed opt_var_decls
     */
    // need to alter how opt_far_decls works since we changed how var_decls works
    // opt var decls basically runs how var_decl works by doing type then id_list and then SEMI

    if (coolToken == kwINT) {
        // first set will be kwint
        type_check();
        true_id_list(globalHead, localHead, 2); // check true_id_list and make it 2 since this is in local space
        matchToken(SEMI);
        return opt_var_decls(globalHead, localHead);
    }

    return 0;
}


ASTnode *stmt_check(struct globalStack **globalHead, struct localStack **localHead);


ASTnode *assg_stmt(struct globalStack **globalHead, struct localStack **localHead, char *idTokenName) {
    /*
     * New function introduced in assg2 m2 will consume ID opASSG then check arith_exp then SEMI
     * deleted ID check since it gets consumed elsewhere
     */
    // create node for what the assignmemnt statements and set type
    ASTnode *assignstatement = createASTnode();
    assignstatement->ntype = ASSG;

    // create left hand statement node set information for it and set child 0 of assgstmt to it
    ASTnode *lhs = createASTnode();
    lhs->ntype = IDENTIFIER;
    lhs->funcName = strdup(idTokenName);
    assignstatement->child0 = lhs; // child0 will be the left hand side

    if (chk_decl_flag == 1) {
        if (globalSearch(*globalHead, idTokenName, "variable") == 0 &&
            localSearch(*localHead, idTokenName, "variable") == 0) {
            errorMessage("Global variable already found and local variable not found in assg_stmt");
        }
    }

    // consume token and assign child1 to the right hand statment which is the arith_exp
    matchToken(opASSG);
    assignstatement->child1 = arith_exp(globalHead, localHead);
    matchToken(SEMI);
    return assignstatement;
}


ASTnode *while_stmt_help(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * while_stmt_help is a new function introduced in assg2 milestone 2 and will check
     * kwWhile then LParen then bool_exp then RPAREN then stmt is all goes well will
     * return 0 and leave recursion to stmt check
     */
    matchToken(kwWHILE); // check if token matches while
    matchToken(LPAREN); // check if token matches LPAREN
    ASTnode *boolean = bool_exp(globalHead, localHead); // create node for the boolean expression
    matchToken(RPAREN); // match RPAREN

    // almost forgot to consume potential semicolon!

    ASTnode *statement = NULL; // ASTnode is NULL for now and will be added to if coolToken isn't semi

    if (coolToken == SEMI) {
        matchToken(SEMI);
    } else {
        statement = stmt_check(globalHead, localHead);
        // recurses AST node and set statement to the recursed stmt_check node
    }


    // create while node and set type and both children to the boolean and statment
    ASTnode *whileNode = createASTnode();
    whileNode->ntype = WHILE;
    whileNode->child0 = boolean;
    whileNode->child1 = statement;

    return whileNode;
}


ASTnode *if_stmt_help(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * helper function which does a portion of the logic found within if_stmt_help
     */
    ASTnode *ifNode = createASTnode();
    ifNode->ntype = IF;


    matchToken(kwIF);
    matchToken(LPAREN);
    ifNode->child0 = bool_exp(globalHead, localHead); // set child0 to boolean condition
    matchToken(RPAREN);

    ifNode->child1 = stmt_check(globalHead, localHead); // set child1 to statement

    if (coolToken == kwELSE) {
        matchToken(kwELSE);
        ifNode->child2 = stmt_check(globalHead, localHead); // if an else statement exists assign child 2 to stmt node
    } else {
        ifNode->child2 = NULL;
    }

    return ifNode;
}


ASTnode *return_stmt(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * New function introduced in assg2 m2 will consume kwReturn then check next token is
     * SEMI if so return 0 otherwise do a arith_exp check then consume RPAREN
     */
    // create and set info for node
    ASTnode *returnNode = createASTnode();
    returnNode->ntype = RETURN;

    matchToken(kwRETURN); // match token and consume

    if (coolToken == SEMI) {
        // if next token is semi will then be consumed
        matchToken(SEMI);
        return returnNode; // return ast node
    }
    returnNode->child2 = arith_exp(globalHead, localHead); // recursively make ast-child2 node for return expression
    matchToken(SEMI);
    return returnNode;
}


ASTnode *stmt_check(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * stmt_check will handle a whole lot of grammars and WOW! its a quite a bit
     */
    if (coolToken == ID) {
        // Moved chk_deckl stuff to here!
        if (chk_decl_flag == 1) {
            helper_function_name = strdup(lexeme); // set helper function
        }

        char *IdLexeme = strdup(lexeme);
        matchToken(ID); // consume ID token that both fn_call and assg_stuff grammars have

        if (coolToken == LPAREN) {
            // next token is LPAREN we know we need to do fn_call_check
            ASTnode *ast = fn_call_check(globalHead, localHead); // recursively call fn_call
            // will check if fn_call is valid and conusme said tokens
            matchToken(SEMI); // seems I already had a match token SEMI check here.... neat!
            return ast;
        }

        if (coolToken == opASSG) {
            // if next token is opASSG we know we need to do assg_stmt stuff
            return assg_stmt(globalHead, localHead, IdLexeme); // return node
        }

        // if next token is neither LPAREN nor opASSG something is wrong gotta error out
        errorMessage("Stmt_check error next token is neither LPAREN not opASSG");
    }

    if (coolToken == kwWHILE) {
        // need to do whole while_stmt grammar here with helper function
        return while_stmt_help(globalHead, localHead); // return node
    }

    if (coolToken == kwIF) {
        // call helper to consume necesarry tokens
        return if_stmt_help(globalHead, localHead); // return node
    }


    if (coolToken == kwRETURN) {
        return return_stmt(globalHead, localHead); // will consume and process all the return_stmt stuff
    }

    if (coolToken == LBRACE) {
        matchToken(LBRACE);
        // Can use a prototype in header or top of file so I make sure checks are done correctly
        ASTnode *thenStuff = opt_statement_list_check(globalHead, localHead);
        // call opt_stmt_list_check and if all good
        matchToken(RBRACE); // match final token and return 0;
        return thenStuff;
    }

    if (coolToken == SEMI) {
        // if just semi consume token and return 0
        matchToken(SEMI);
        return AstRoot;
    }

    // otherwise no match is made and will error out
    errorMessage("Stmt_check error no match was ever made");
    return 0;
}


ASTnode *opt_statement_list_check(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * This function will first check if the "First" token
     * is ID or a whole slew of other tokens and if so will then check if stmt is valid if so will
     * recurse. Otherwise, will be epsilon and return 0
     */

    if (coolToken == ID || coolToken == kwWHILE || coolToken == kwIF ||
        coolToken == kwRETURN || coolToken == LBRACE || coolToken == SEMI) {
        // need to add the other tokens since stmt got a bunch more
        // if token set good
        ASTnode *headNode = stmt_check(globalHead, localHead); // will be head of body and additionally call stmt
        ASTnode *tailNode = opt_statement_list_check(globalHead, localHead); // will be tail and return rest of process

        ASTnode *Stmt_list = createASTnode(); // will be AST Node of Statement List
        // node children set based off of head and tail
        Stmt_list->ntype = STMT_LIST;
        Stmt_list->child0 = headNode;
        Stmt_list->child1 = tailNode;
        return Stmt_list; // return node
    }
    return NULL;
}


ASTnode *func_defn_check(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * This big one will check if type passes if so will match ID token
     * then match LPAREN token then opt_formals is ignored since its epsilon
     * then check RPAREN then check LBRace then opt_car_decls is ignored since its epsilon
     * then will call opt_statement_list_check then check one final RBRACE and if all that works
     * we print success and return 0. Altered to remove type and ID check as they are done in prog
     *
     */
    // create a node and set info for it including type and name thankfully helper_function_name is established so this can go here
    AstRoot = createASTnode();
    AstRoot->ntype = FUNC_DEF; // set ntype
    AstRoot->funcName = strdup(helper_function_name); // set name of function with strdup to prevent issues
    AstRoot->arrayofparameters = malloc(1024 * sizeof(char *)); // create array of parameters for function


    matchToken(LPAREN);
    opt_formals(localHead);
    matchToken(RPAREN);
    if (chk_decl_flag == 1) {
        addargumentcount(*globalHead, helper_function_name, "function");
        // above will add the argument amount to the required function in linked list

        // before the argument count is reset add it to the amountofparameters in the Root
        AstRoot->amountofparameters = curr_argument_count;

        curr_argument_count = 0; // reset the amount of arguments for later use
    }

    matchToken(LBRACE);
    opt_var_decls(globalHead, localHead);

    // going to establish the statement node before doing stuff to it
    currNode = createASTnode();
    AstRoot->child0 = currNode; // child0 will cointain the currNode


    AstRoot->child0 = opt_statement_list_check(globalHead, localHead);

    matchToken(RBRACE); // consumes token

    // fix for assg2 M1 after closing bracket next thing needs to be closing
    if (coolToken != EOF && coolToken != kwINT) {
        errorMessage("func_defn error token isn't kwINT or EOF");
    }

    if (print_ast_flag == 1) {
        print_ast(AstRoot); // print AST after all process
    }

    if (gen_code_flag == 1) {
        print_MIPS_code(AstRoot);
    }

    if (chk_decl_flag == 1) {
        // if chk_decl_flag exists need to free up the local list
        freelocalStack(localHead);
    }

    return AstRoot;
}


int progCheck(struct globalStack **globalHead, struct localStack **localHead) {
    /*
     * progCheck is the initial call and if the first set is kwINT
     * then we have to make an additional check to differentiate if its going to be a var_decl or
     * func_defn_check time!!!
     *
     */
    // I think if I delay the grammar like it says in the slides it factors out the fact that func_defn
    // and var_decl both have the same first two grammar rules kwINT and ID
    // crazy idea what if I just delete parts of the other grammar to make this work????
    // prog will run as -> type ID var_decl_or_func_defn  prog | epsilon


    // grammar basically goes prog -> type ID restofchecks
    // | epsilon


    if (coolToken == kwINT) {
        // will check if token is same as kwINT if not just epsilon
        type_check(); // first match type and consume the token for type just matchToken(kwINT) basically

        char *helperName = strdup(lexeme); // create a lexeme
        matchToken(ID); // consume the ID
        helper_function_name = strdup(helperName);


        if (coolToken == LPAREN) { // wow the lexeme is a function
            if (chk_decl_flag == 1) { // if chk_decl flag is up
                if (globalSearch(*globalHead, helperName, "function") != 0 ||
                    globalSearch(*globalHead, helperName, "variable") != 0) {
                    errorMessage("Function name already declared as function or global progcheck error");
                }
                // otherwise its fine
                addGlobalLexemes(globalHead, helperName, "function");
                helper_function_name = strdup(helperName);
            }
            func_defn_check(globalHead, localHead);
        }
        // otherwise it's a global and not a function

        else {
            if (chk_decl_flag == 1) {
                if (globalSearch(*globalHead, helperName, "function") != 0 ||
                    globalSearch(*globalHead, helperName, "variable") != 0) {
                    errorMessage("global variable name already declared as function or global progcheck error");
                    }
                addGlobalLexemes(globalHead, helperName, "variable");
            }
            var_decl(globalHead, localHead);
        }
        return progCheck(globalHead, localHead); // finally recurse
    }
    // otherwise epsilon do nothing
    return 0;

}


int parse() {
    /*
     * The important parse function which will call the initial
     * "coolToken" with get_token and return progCheck which activates
     * the parsing system.
     */
    coolToken = get_token();
    // Fix for Assg2 M1 to make sure first token is always kwINT or EOF
    if (coolToken != EOF && coolToken != kwINT) {
        errorMessage("parse error makes sure first token is either kwINT ot EOF");
        return 1;
    }

    // Establish global and local list by making them NULL then start!
    struct globalStack *globalHead = NULL;
    struct localStack *localHead = NULL;

    if (gen_code_flag == 1) {
        // if this flag is up will process the AST and do all the generate code stuff
        printf(" # this is the prologue stuff basically\n ");
        printf(".data\n");
        printf(".align 2\n");
        printf("_nl: .asciiz \"\\n\"\n"); // to print a /n need two //n
        printf(".align 2\n");
        printf(".text\n");
        printf("_println:\n");
        printf("  li $v0, 1\n");
        printf("  lw $a0, 0($sp) \n");
        printf("  syscall\n");
        printf("  li $v0, 4\n");
        printf("  la $a0, _nl\n");
        printf("  syscall\n");
        printf("  jr $ra\n");

        printf("main: \n");
        printf(" j _main\n");
    }

    progCheck(&globalHead, &localHead);
    return 0;
}

void addToASTSymbolTable(SymTbNode **nodeHead, char *name, char *type) {
    /*
     * Helper function which will add to a symbol table of my choosing once needed hooray
     */
    SymTbNode *tmpNode = malloc(sizeof(struct symbolTable));
    if (tmpNode == NULL) {
        fprintf(stderr, "Memory allocation error\n");
        exit(1);
    }
    tmpNode->variableName = strdup(name);
    tmpNode->type = strdup(type);
    tmpNode->next = *nodeHead;
    *nodeHead = tmpNode;
}

NodeType ast_node_type(void *ptr) {
    /*
     * ptr: an arbitrary non-NULL AST pointer; ast_node_type() returns the node type
     * for the AST node ptr points to.
     */
    // When working with void I can assign it to a particular type
    ASTnode *ast = ptr;
    assert(ast != NULL); // needs to be non null
    switch (ast->ntype) {
        // can turn ptr to a particular type by doing error
        // case switches will establish ntype
        case 0:
            return DUMMY;
        case 1:
            return FUNC_DEF;
        case 2:
            return FUNC_CALL;
        case 3:
            return IF;
        case 4:
            return WHILE;
        case 5:
            return ASSG;
        case 6:
            return RETURN;
        case 7:
            return STMT_LIST;
        case 8:
            return EXPR_LIST;
        case 9:
            return IDENTIFIER;
        case 10:
            return INTCONST;
        case 11:
            return EQ;
        case 12:
            return NE;
        case 13:
            return LE;
        case 14:
            return LT;
        case 15:
            return GE;
        case 16:
            return GT;
        case 17:
            return ADD;
        case 18:
            return SUB;
        case 19:
            return MUL;
        case 20:
            return DIV;
        case 21:
            return UMINUS;
        case 22:
            return AND;
        case 23:
            return OR;

        case 24:
            return LABEL;

        case 25:
            return PARAM;

        case 26:
            return ENTER;

        case 27:
            return LEAVE;

        case 28:
            return GOTO;

        case 29:
            return RETRIEVE;
    }
    errorMessage("ast_node type error was no compatible ntype");
    return 1;
}

char *func_def_name(void *ptr) {
    /*
    * ptr: pointer to an AST for a function definition; func_def_name() returns
    * a pointer to the function name (a string) of the function definition AST that
    * ptr points to. Basically returns pointer to name of function
    */
    ASTnode *ast = ptr;
    return ast->funcName; // func name established in creation of node in required space
}

int func_def_nargs(void *ptr) {
    /*
     * ptr: pointer to an AST for a function definition; func_def_nargs() returns
     * the number of formal parameters for that function.
     */
    ASTnode *ast = ptr;
    return ast->amountofparameters;
}

char *func_def_argname(void *ptr, int n) {
    /*
     * ptr: pointer to an AST for a function definition, n is an integer. If n > 0
     * and n <= no. of arguments for the function, then func_def_argname() returns
     * a pointer to the name (a string) of the nth formal parameter for that function;
     * the first formal parameter corresponds to n == 1.  If the value of n is outside
     * these parameters, the behavior of this function is undefined.
     */
    ASTnode *ast = ptr;
    if (n > 0 && n <= ast->amountofparameters) {
        // since this makes the number of params start at 1....
        return ast->arrayofparameters[n - 1]; // adapt by subtracting to fit array rules i.e 1 = 0 and 2 = 1 etc. etc.
    }
    return "undefined"; // don't know what else to do here lol
}

void *func_def_body(void *ptr) {
    /*
     * ptr: pointer to an AST for a function definition; func_def_body() returns
     * a pointer to the AST that is the function body of the function that ptr
     * points to.
     */
    ASTnode *ast = ptr;
    return ast->child0; // will have child 0 contain the body
}

char *func_call_callee(void *ptr) {
    /*
    * ptr: pointer to an AST node for a function call; func_call_callee() returns
    * a pointer to a string that is the name of the function being called.
    */
    ASTnode *ast = ptr;
    return ast->funcName;
}

void *func_call_args(void *ptr) {
    /*
     * ptr: pointer to an AST node for a function call; func_call_args() returns
     * a pointer to the AST that is the list of arguments to the call.
     */
    ASTnode *ast = ptr;
    return ast->child0; // returns AST argument calls will be in
}

void *stmt_list_head(void *ptr) {
    /*
     * ptr: pointer to an AST node for a statement list; stmt_list_head() returns
     * a pointer to the AST of the statement at the beginning of this list.
     */
    ASTnode *ast = ptr;
    return ast->child0;
}

void *stmt_list_rest(void *ptr) {
    /*
     * ptr: pointer to an AST node for a statement list; stmt_list_rest() returns
     * a pointer to the AST of the rest of this list (i.e., the pointer to the
     * next node in the list).
     */
    ASTnode *ast = ptr;
    return ast->child1;
}

void *expr_list_head(void *ptr) {
    /*
     * ptr: pointer to an AST node for an expression list; expr_list_head() returns
    * a pointer to the AST of the expression at the beginning of this list.
    */
    ASTnode *ast = ptr;
    return ast->child0;
}

void *expr_list_rest(void *ptr) {
    /*
     * ptr: pointer to an AST node for an expression list; expr_list_rest() returns
     * a pointer to the AST of the rest of this list (i.e., the pointer to the
     * next node in the list).
     */
    ASTnode *ast = ptr;
    return ast->child1;
}

char *expr_id_name(void *ptr) {
    /*
     * ptr: pointer to an AST node for an IDENTIFIER; expr_id_name() returns a
     * pointer to the name of the identifier (a string).
     */
    ASTnode *ast = ptr;
    if (ast->ntype == IDENTIFIER) {
        return ast->st_ref->variableName;
    }
    return "undefined";
}

int expr_intconst_val(void *ptr) {
    /*
     * ptr: pointer to an AST node for an INTCONST; expr_intconst_val() returns the
    * integer value of the constant.
    */
    ASTnode *ast = ptr;
    if (ast->ntype == INTCONST) {
        return ast->num;
    }
    return -109890;
}

void *expr_operand_1(void *ptr) {
    /*
     * ptr: pointer to an AST node for an arithmetic or boolean expression.
     * expr_operand_1() returns a pointer to the AST of the first operand.
     */
    ASTnode *ast = ptr;
    return ast->child0; // first operand go into child0
}

void *expr_operand_2(void *ptr) {
    /*
     * ptr: pointer to an AST node for an arithmetic or boolean expression.
     * expr_operand_2() returns a pointer to the AST of the second operand.
     */
    ASTnode *ast = ptr;
    return ast->child1; // second operand I need to go into child1
}

void *stmt_if_expr(void *ptr) {
    /*
     * ptr: pointer to an AST node for an IF statement.  stmt_if_expr() returns
     * a pointer to the AST for the expression tested by the if statement.
     */
    ASTnode *ast = ptr;
    return ast->child0; // store if in child0
}

void *stmt_if_then(void *ptr) {
    /*
     * ptr: pointer to an AST node for an IF statement.  stmt_if_then() returns
     * a pointer to the AST for the then-part of the if statement, i.e., the
     * statement to be executed if the condition is true.
     */
    ASTnode *ast = ptr;
    return ast->child1; // store then in child1
}

void *stmt_if_else(void *ptr) {
    /*
     * ptr: pointer to an AST node for an IF statement.  stmt_if_else() returns
     * a pointer to the AST for the else-part of the if statement, i.e., the
     * statement to be executed if the condition is false.
     */
    ASTnode *ast = ptr;
    return ast->child2; // store else in child2!
}

char *stmt_assg_lhs(void *ptr) {
    /*
     * ptr: pointer to an AST node for an assignment statement.  stmt_assg_lhs()
     * returns a pointer to the name of the identifier on the LHS of the
     * assignment.
     */
    ASTnode *ast = ptr;
    assert(ast != NULL);
    return ast->child0->funcName; // refer to identifier in table at child0
}

void *stmt_assg_rhs(void *ptr) {
    /*
     * ptr: pointer to an AST node for an assignment statement.  stmt_assg_rhs()
     * returns a pointer to the AST of the expression on the RHS of the assignment.
     */
    ASTnode *ast = ptr;
    assert(ast != NULL);
    return ast->child1; // according to desription can just return the node
}

void *stmt_while_expr(void *ptr) {
    /*
     * ptr: pointer to an AST node for a while statement.  stmt_while_expr()
     * returns a pointer to the AST of the expression tested by the while statement.
     */
    ASTnode *ast = ptr;
    return ast->child0; // will have condition and stuff
}

void *stmt_while_body(void *ptr) {
    /*
     * ptr: pointer to an AST node for a while statement.  stmt_while_body()
     * returns a pointer to the AST of the body of the while statement.
     */
    ASTnode *ast = ptr;
    return ast->child1; // will have body of while statement inside of child1
}

void *stmt_return_expr(void *ptr) {
    /*
     * ptr: pointer to an AST node for a return statement.  stmt_return_expr()
     * returns a pointer to the AST of the expression whose value is returned.
     */
    ASTnode *ast = ptr;
    return ast->child2; // child2 will store the return statement for AST
}
