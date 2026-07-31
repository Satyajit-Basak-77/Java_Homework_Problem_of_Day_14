// this code will print combinations of letters dependent of the order of the character. 
package Java_Homework_Problem_of_Day_14;

import java.util.HashSet;

public class uniquePermutation {
    public static void perm(String str, String Permutation, HashSet<String> setOfstr){
        if(str.length() == 0){
        if(!setOfstr.contains(Permutation)){
            setOfstr.add(Permutation);
            System.out.print(Permutation + " ");
        }
        return;
    }
        for(int i=0; i<str.length(); i++){
            char currChar = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i+1);
            perm(newStr, Permutation+currChar, setOfstr );
        }
    }

    public static void main(String[] args) {
        String str = "xyz";
        HashSet <String> setofstr = new HashSet<>();
        perm(str, "", setofstr);
    }
}