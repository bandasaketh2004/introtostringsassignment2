class SpaceRectanglePattern2{
   public static void main(String[] args){
     int lines=5;
     int spaces=lines-1;
     int stars=2;
     for(int i=1;i<=lines;i++){
      for(int j=1;j<=spaces;j++){
        System.out.print("-");
   }
    for(int k=1;k<=stars;k++){

       System.out.print("*");
  }
  for(int j=1;j<=spaces;j++){
        System.out.print("-");

      
  }
  for(int j=1;j<=spaces;j++){
        System.out.print("-");
   }
    for(int k=1;k<=stars;k++){

       System.out.print("*");
  }
  for(int j=1;j<=spaces;j++){
        System.out.print("-");

      
  }

   stars+=2;
   spaces--;
   System.out.println();
}
 }
}