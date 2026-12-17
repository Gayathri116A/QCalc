package com.crio.qcalc;

public class StandardCalculator {

    //add
    private int result;

    public void add(int num1, int num2){
        result = num1+num2;
    }

    public int getResult() {
return result;
    }

    private void setResult(int value){
this.result=value;
    }

    
public void clearResult(){
    result = 0;
}


public void printResult(){
    System.out.println("Standard Calculator Result:"+ getResult());
}

//subtract

public void subtract(int num1, int num2){
    result = num1-num2;
}

// public int getResult() {
// return result;
// }

// private void setResult(int value){
// this.result=value;
// }


// public void clearResult(){
// result = 0;
// }


// public void printResult(){
// System.out.println("Standard Calculator Result:"+ getResult());
// }


//multiply


public void multiply(int num1, int num2){
    result = num1*num2;
}

// public int getResult() {
// return result;
// }

// private void setResult(int value){
// this.result=value;
// }


// public void clearResult(){
// result = 0;
// }


// public void printResult(){
// System.out.println("Standard Calculator Result:"+ getResult());
// }


//divide


public void divide(int num1, int num2){
    result = num1/num2;
}

// public int getResult() {
// return result;
// }

// private void setResult(int value){
// this.result=value;
//}


// public void clearResult(){
// result = 0;
// }


// public void printResult(){
// System.out.println("Standard Calculator Result:"+ getResult());
// }
    


public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
    }
}


    // public int add(int num1, int num2){
    //     return num1+num2;


    // }


    // public int subtract(int num1, int num2){
    //     return num1-num2;
        
    // }
    
    
    // public int multiply(int num1, int num2){
    //     return num1*num2;
        

    // }
    
    
    // public int divide(int num1, int num2){
    //     return num1/num2;
        
    // }


    



