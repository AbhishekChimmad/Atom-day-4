class Poweroftwo{
public static Boolean isPowerofTwo(int n){
if(n <= 0){
return false;
}

while(n%2 == 0){
 n = n/2;
}
return n == 1;
}

public static void main(String[] args){
int n = 14;
if(isPowerofTwo(n)){
System.out.println("Power of Two");
} else {
System.out.println("Not a Power of two");
}
}
}