fun operation(num1:Int, num2:Int, operator:Char ):Int{
  if(operator=='+'){
    return num1+num2;
  }else if(operator=='-'){
    return num1-num2;
  }else if(operator=='*'){
     return num1*num2;
  }else if(operator=='/'){
    return num1/num2;
  }
  
return 0;
}
fun main(){
   println( operation(4,5,'+'))
}