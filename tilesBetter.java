package Java_Homework_Problem_of_Day_14;

public class tilesBetter {
    public static int tilePlace(int n,  int m1, int m2, int m3){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }

        int mPlace = tilePlace(n-1, m1, m2, m3);
        int m1Place = tilePlace(n-m1,  m1, m2, m3);
        int m2Place = tilePlace(n-m2,  m1, m2, m3);
        int m3Place = tilePlace(n-m3,  m1, m2, m3);

        return mPlace + m1Place + m2Place + m3Place;
    }
    public static void main(String[] args) {
        int n=6, m1=1, m2= 2, m3=  3;
        int total = tilePlace(n, m1, m2, m3);
        System.out.println(total);
    }
}
