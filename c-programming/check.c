#include <stdio.h>
#include <stdint.h>

#define READ 1
#define WRITE 2
#define EXEC 4

int permissions = READ | WRITE;

void checkers();

int main(){

    int reg = 8;
    int n = 2;

    printf("%d\n", reg |= (1U << n));
    printf("%d\n", reg &= ~(1U << n));
    printf("%d\n", reg ^= (1U << n));
    
    if (reg & (1U << n)){}

}

void checkers(){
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