#include <iostream>
#include <fstream>

int main(){
int length = 5;
std::ofstream outFile("thing.txt");

for(int i = 0; i < 1000000;i++){
    
    // Creates or overwrites example.txt
    if (outFile.is_open()) {
        outFile << "diggi!" << std::endl;
        
    }
}




}

