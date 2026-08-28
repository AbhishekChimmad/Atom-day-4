class PowerofFour{
public static Boolean isPowerofFour(int n){

if( n <= 0){
return false;
}

while( n % 4 == 0){
n = n/4;
}
return n == 1;
}


public static void main(String[] args){
int n = 65;
if(isPowerofFour(n)){
System.out.println("power of Four");
} else {
System.out.println("not a Power of Four");
}
}
}