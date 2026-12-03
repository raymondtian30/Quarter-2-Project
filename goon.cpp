#include <iostream>
#include <fstream>


int main(){

    std::ofstream outfile("example.txt");
    int length = 100000000;

    for(int i = 0; i < length; i++ ){
        outfile << "diggi\n";
    }

    outfile.close();

}