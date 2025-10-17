import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void Reverse(String str) {
        /*Random rand=new Random();
        List<Integer> x = new ArrayList();
        List<Integer> y = new ArrayList();
        List<Integer> xPlusY = new ArrayList(); //a
        List<Integer> xMinusY = new ArrayList();//c

        int p = 4;
        List<Integer> xPlusYLimitedByP = new ArrayList(); //d
        for (int i = 0; i < 5; i++) {
            x.add(rand.nextInt(11)); // 0..10
        }
        for (int i = 0; i < 7; i++) {
            y.add(rand.nextInt(11)); // 0..10
        }

        Collections.sort(x);
        Collections.sort(y);
        Collections.reverse(x);
        Collections.reverse(y);


        System.out.println(x);
        System.out.println(y);
        //de aici incepe ex a)
        xPlusY.addAll(x);
        xMinusY.addAll(y);
        Collections.sort(xPlusY);
        System.out.println("xPlusY" + xPlusY);
        //ex b)
        Set<Integer> zSet = new TreeSet();
        for(Integer value:x){
            if(y.contains(value)){
                zSet.add(value);
            }

        }
        System.out.println(zSet);
        //c)
        for(Integer value:x){
            if(!y.contains(value)){
                zSet.add(value);
            }
        }
        System.out.println(zSet);
        //d)
        for(Integer value:x){
            if(value<=p){
                xPlusYLimitedByP.add(value);
            }
        }
        System.out.println(xPlusYLimitedByP);

        for(Integer value:y){
            if(value<=p){
                xPlusYLimitedByP.add(value);
            }
        }
        System.out.println(xPlusYLimitedByP);*/

        //prob 2
        Student s1 = new Student("Popescu Ion", "311");
        Student s2 = new Student("Alex Bob", "312");
        s1.addNote(8);
        s1.addNote(10);
        s1.addNote(12);
        s2.addNote(9);
        s2.addNote(13);
        s2.addNote(14);



    }
}