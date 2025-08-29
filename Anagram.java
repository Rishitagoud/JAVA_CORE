class Anagram{
    public static void main(String args[]){
        String s1="ad";
        String s2="bc";
        s1=s1.toLowerCase(); //to convert uppercase to lowercase
        s2=s2.toLowerCase(); //to convert uppercase to lowercase
        s1=s1.replace(" ",""); //to remove spaces
        s2=s2.replace(" ",""); //to remove spaces
        if(s1.length()!=s2.length()){
            System.out.println("Not Anagram");
            return;
        }
        int s1Sum=0;
        int s2Sum=0;
        int s1Prod=1;
        int s2Prod=1;
        for(int i=0;i<s1.length();i++){
            s1Sum=s1Sum + s1.charAt(i); //to add ASCII value
            s2Sum=s2Sum + s2.charAt(i);
            s1Prod=s1Prod * s1.charAt(i); //To multiply ASCII value
            s2Prod=s2Prod * s2.charAt(i);
        }
        System.out.println(s1Sum);
        System.out.println(s2Sum);
        System.out.println(s1Prod);
        System.out.println(s2Prod);
        if(s1Sum==s2Sum && s1Prod==s2Prod){
            System.out.println("Anagram");
        }else{
            System.out.println("Not an Anagram");
        }
    }
}
        