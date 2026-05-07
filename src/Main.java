import javax.naming.ldap.Control;
import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var list=new ArrayList<String>(List.of("Vlad","Ceva","Ion","Cornel","Javra"));
        System.out.println(list +"\n");

        list.remove(2);
        System.out.println("Removed 3rd name "+list +"\n");

        List<Integer> list2=new ArrayList<>(List.of(1,5,3,2,1,10,5,2,12,30));
        int s=0;
        for(var i: list2){
            s+=i;
        }
        System.out.println("Suma: "+s+"\n");
        System.out.println("Media: "+s*1.0/list2.size()+"\n");

        System.out.println("Vectorul normal: "+list2);
        for(int i=0;i<list2.size()/2;i++){
            Collections.swap(list2,i,list2.size()-1-i);
        }

        System.out.println("Vectorul inversat: "+list2+"\n");

        String sentence="Ana are mere, si merele Anei erau rosii";
        var set=new HashSet<String>();

        for(var world:sentence.replaceAll("[^a-zA-Z ]", "").split(" "))
            set.add(world);

        System.out.println("setul "+set+"\n");

        sentence="apple banana apple orange banana apple";
        var map=new HashMap<String,Integer>();
        for(String world:sentence.replaceAll("[^a-zA-Z ]", "").split(" "))
            map.put(world, map.getOrDefault(world, 0) + 1);
        //map.get(world,map.getOrDefault(world,1)+1);

        System.out.println("Numarul de apariti al fiecarui cuvant: "+map+"\n");

        var map2=new HashMap<String,String>();
        map2.put("Popescu","12053");
        map2.put("Caca","075426");
        map2.put("Maca","035123");
        map2.put("Laca","083215");

        var scanner=new Scanner(System.in);
        System.out.println("Baga tata un nume: ");
        String nume=scanner.nextLine();


        System.out.println(map2.getOrDefault(nume,"Nu exista"));
        scanner.close();

        var studenti=new ArrayList<Student>(List.of(new Student("Vlad",10),
        new Student("Darius",7),
                new Student("Razvan",8)));
        for(var i : studenti)
            System.out.println(i.name);

        Collections.sort(studenti);

        for(var i : studenti)
            System.out.println(i.name);

        System.out.println(studenti.get(0).name);

        studenti.sort(Comparator.comparingInt((Student s1)-> s1.grade).reversed().thenComparing(s1->s1.name));

        System.out.println(studenti);

        studenti.add(new Student("Vlad",10));
       var set2=new HashSet<Student>(studenti);
       studenti=new ArrayList<Student>(set2);
        for(var i : studenti)
            System.out.println(i.name);

    }
}