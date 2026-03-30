package genericsIntro;

import java.util.ArrayList;
import java.util.*;

public class exercitiiGenerics {

    public static class Exercitiu<T>{
        private T value;

        public Exercitiu(T value){
            this.value=value;
        }

        public T getValue(){
            return value;
        }

        public void setValue(T value){
            this.value=value;
        }

        public void printTwice(T value){
            System.out.println(value);
            System.out.println(value);
        }

        public static <T extends Comparable<T>> T max(T a, T b){
            if(a.compareTo(b)>=0)
                return a;
            else
                return b;
        }

        public int countElements(List<T> lista){
            return lista.size();
        }
//metoda reparata
        public static<T> void copy(List<? extends T> src, List<? super T> dest) {
    for (T o : src) {
        dest.add(o);   // ❌ errorr
    }
}

    }

    public static class Stack<T>{
        private List<T> vect=new ArrayList<T>();

        public Stack(){}
        public Stack(List<T> vect) {
            this.vect = vect;
        }

        public boolean isEmpty(){
            return vect.isEmpty();
        }

        public void push(T element){
            vect.add(vect.size(), element);
        }

        public T Pop(){
            if(!isEmpty()){
            var element=vect.get(vect.size()-1);
            vect.remove(vect.size()-1);
            return element;}
            return null;
        }

        public T Peek(){
            return vect.get(vect.size()-1);
        }

    }

    public static void main(String[] args) {

        System.out.println("Exemple clasa statica:");
        var e1=new Exercitiu<Integer>(3);
        var e2=new Exercitiu<Integer>(10);
        e1.setValue(5);

        System.out.println("Valoare e1: "+e1.getValue());

        e1.printTwice(5);

        System.out.println("Comparatie intre 5 si 10");
        System.out.println(e1.max(5,10));

        System.out.println("Verificare Stack:");

        var s1=new Stack<Integer>();

        s1.push(3);
        s1.push(10);
        s1.push(7);

        System.out.println("Verificam daca lista este empty: "+ s1.isEmpty());

        System.out.println("Pop:"+ s1.Pop());

        System.out.println("Pop2: "+s1.Pop());

        System.out.println("Peek: "+ s1.Peek());
    }
    }


