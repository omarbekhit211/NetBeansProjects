import DS.*;
void main() {

    System.out.println(min2(20,64));
}

double min2(double num1,double num2){
    double result = 0;
    if(num1 <num2) {
        result = num1;
    }
    else{
        result = num2;
    }
    return result;
}