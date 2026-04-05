public class typess {
    public static void main(String[]args){
        boolean isPassed = true;
        long count = 12;
        int countInt = (int)count;
         byte marks = 13;
         short studentsCount = 1235;

         float pi = 3.14f;

         float secondPi = 3.1435665775f;

        System.out.println(pi);
        System.out.println(secondPi);

        char myLetter = 'a';
        System.out.println(myLetter);
    // kyuki yha pr humne int ko byte me convert kiya ha aur uska 127 se zyada value ha to wo overflow ho jayega aur uska result -106 aayega 
        int age = 150;
        byte newAge = (byte)age;
        System.out.println(newAge);

    }
    
}
