#include <stdio.h>
#include <stdint.h>

#define READ 1
#define WRITE 2
#define EXEC 4

int permissions = READ | WRITE;

int main(){

    if (permissions & READ){
        printf("Read allowed\n");
    }
    if (permissions & WRITE){
        printf("Write allowed\n");
    }
    if (permissions & EXEC){
        printf("Execute allowed");
    }
}