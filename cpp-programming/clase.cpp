#include <string>
#include <iostream>

class Car{
    public:
        std::string brand;
        int year;
};

int main(){
    Car carvan;

    carvan.year = 3;

    std::cout << carvan.year;
}