#include <stdio.h>
#include <string.h>
#include <stdlib.h>
struct node {
    int val;
    struct node *next;
} *hd = NULL;




int sumdigit(char *str) {
    int sum = 0;
    int currNum = 0;
    while (*str != '\0') {
        currNum = *str - '0';
        sum += currNum;
        str++;
    }
    return sum;

}

void append(char *s1, char *s2){
    while (*s1 != '\0') {
        s1++;
    }

    while (*s2 != '\0') {
        *s1 = *s2;
        s1++, s2++;
    }
    *s1='\0';
    return;
}

int strToInt(char *str) {
    int result;
    result = 0;
    for (int i = 0; i < strlen(str); i++) {
        result = (result * 10) + (str[i] - '0');
    }
    return result;
}


int main() {
    int num;
    while (scanf("%d", &num) != EOF) {
        printf("%d\n", num);
        return 0;
    }
}
