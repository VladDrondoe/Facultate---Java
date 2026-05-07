package org.example;
import java.io.FileWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
@Retention(RetentionPolicy.RUNTIME)
@interface Info2 {
    String author();
    String version();
}

@Info2(author = "Demo Author", version = "1.0")
class Student{
   String name;
   int age;
   int id;
   private int secret;

    public Student(int age, String name, int id) {
        this.age = age;
        this.name = name;
        this.id = id;
        secret=1;
    }

    public Student(){
        this.age=0;
        this.name="N/A";
        this.id=0;
        secret=0;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id=" + id +
                '}';
    }

    public void sayHello(){
        System.out.println("Hello "+ name);
    }

    private void secretMehtod(){
        System.out.println("This is a private method");
    }

}
public class Seminar11exxercitii {

    void inspect(Object obj) {
        Class<?> clazz = obj.getClass();

        System.out.println("Declared fields and values:");

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            try {
                field.setAccessible(true);

                System.out.println(
                        field.getType().getSimpleName() +
                                " " +
                                field.getName() +
                                " = " +
                                field.get(obj)
                );

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }

    void inspect2(Object obj) {
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        StringBuilder json = new StringBuilder();
        json.append("{");

        for (int i = 0; i < fields.length; i++) {
            try {
                fields[i].setAccessible(true);

                json.append("\"")
                        .append(fields[i].getName())
                        .append("\":");

                Object value = fields[i].get(obj);

                if (value instanceof String) {
                    json.append("\"")
                            .append(value)
                            .append("\"");
                } else {
                    json.append(value);
                }

                if (i < fields.length - 1) {
                    json.append(",");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        json.append("}");

        System.out.println(json);
        try {
            FileWriter writer = new FileWriter("student.json");
            writer.write(json.toString());
            writer.close();

            System.out.println("JSON saved.");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args){
        Class<?> studentClass = Student.class;

        System.out.println("Class name:");
        System.out.println(studentClass.getName());
        System.out.println();

        if (studentClass.isAnnotationPresent(Info2.class)) {
            Info2 info = studentClass.getAnnotation(Info2.class);

            System.out.println("Annotation data:");
            System.out.println("Author: " + info.author());
            System.out.println("Version: " + info.version());
            System.out.println();
        }

        System.out.println("Declared fields:");
        Field[] fields = studentClass.getDeclaredFields();

        for (Field field : fields) {
            System.out.println(field.getType().getSimpleName() + " " + field.getName());
        }

        System.out.println("Constructors:");
        Constructor<?>[] constructors = studentClass.getDeclaredConstructors();

        for (Constructor<?> constructor : constructors) {
            System.out.println(constructor);
        }

        System.out.println();

        System.out.println("Declared methods:");
        Method[] methods = studentClass.getDeclaredMethods();

        for (Method method : methods) {
            System.out.println(method.getReturnType().getSimpleName() + " " + method.getName());
        }

        System.out.println();
try {
    Constructor<?> constructor = studentClass.getConstructor(int.class,String.class,int.class);
    Object personObject = constructor.newInstance(20,"Vlad",1);
    System.out.println("Created object:");
    System.out.println(personObject);
    System.out.println();

    Method sayHelloMethod = studentClass.getMethod("sayHello");
    sayHelloMethod.invoke(personObject);

    System.out.println();

    Field secretField = studentClass.getDeclaredField("secret");
    secretField.setAccessible(true);

    System.out.println("Original private secret field:");
    System.out.println(secretField.get(personObject));

    secretField.set(personObject, 0);

    System.out.println("Modified secret field:");
    System.out.println(secretField.get(personObject));

    System.out.println("Modified object:");
    System.out.println(personObject);

    Method secretMethod = studentClass.getDeclaredMethod("secretMehtod");
    secretMethod.setAccessible(true);

    System.out.println("Calling private method:");
    secretMethod.invoke(personObject);

    //8.Constructor selection
    //8.1
    Constructor<?> constructor2 = studentClass.getConstructor(int.class,String.class,int.class);
    Object personObject2= constructor.newInstance(20,"Andrei",1);
    System.out.println("Created object:");
    System.out.println(personObject2);
    System.out.println();

    //8.2
    Constructor<?> constructor3 = studentClass.getConstructor();
    Object personObject3= constructor.newInstance(20,"Radu",3);
    System.out.println("Created object:");
    System.out.println(personObject3);
    System.out.println();

    //9
    Seminar11exxercitii s = new Seminar11exxercitii();
    s.inspect(personObject);

    //s10
    s.inspect2(personObject);
}
catch (Exception e){
    e.printStackTrace();

}
    }
}
