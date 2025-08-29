class Lowercase{
    public static void main(String args[]){
        String s="LEtter";
        System.out.println("Original string: "+s);
        String s1=s;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)>=65 && s1.charAt(i)<=90){
                char ch=(char)(s1.charAt(i)+32);
                System.out.print(ch);
            }
            else{
                System.out.print(s1.charAt(i));
            }
        }
        System.out.println();
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)>=97 && s1.charAt(i)<=122){
                char ch=(char)(s1.charAt(i)-32);
                System.out.print(ch);
            }
            else{
                System.out.print(s1.charAt(i));
            }
        }
    }
}

        