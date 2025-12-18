package lab5;

public class lab5 {
    public static void  isUpper(char c){
        if (Character.isUpperCase(c)){
            System.out.print("\n1.Буква заглавная '"+c+"'");
        }
        else  System.out.print("\n1.Буква не заглавная '"+c+"'");
    }
    public static  void isLower(char c){
        if (Character.isLowerCase(c)){
            System.out.print("\n2.Буква не заглавная '"+c+"'");
        }
        else  System.out.print("\n2.Буква заглавная '"+c+"'");
    }
    public static void  toggleCase(char c){
       if(Character.isUpperCase(c)){
           c=Character.toLowerCase(c);
           System.out.print("\n3.'"+c+"'");
       }
       else  {c=Character.toUpperCase(c);
        System.out.print("\n3.'"+c+"'");}

    }
    public static void main(String[] args) {
         char c='А';
         char c1='о';
         isUpper(c); isUpper(c1);
         isLower(c); isLower(c1);
         toggleCase(c); toggleCase(c1);
    }
}
