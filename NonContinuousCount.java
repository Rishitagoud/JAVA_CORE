import java.util.Scanner;
class NumCount{
public staic int countNum(int no){
if(no==0){
return 1;
}
return 1+countNum(no/10);
}
}