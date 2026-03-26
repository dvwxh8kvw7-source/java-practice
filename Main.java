class Person {
    private String name;
    private int age;

    void introduce() {
        System.out.println("私は" + name + "です。年齢は" + age + "です。");
    }
public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
public String getName() {
        return this.name;
    }
public void setName(String name) {
        this.name = name;
    }
public int getAge() {
        return this.age;
    }
public void setAge(int age) {
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println("Ruri");
        System.out.println(5+3);
        
        String name = "Ruri";
        int age = 24;

        System.out.println(name);
        System.out.println(age);

        System.out.println(name + "は" +age + "です");
        if (age >= 20) {
        System.out.println("お酒のめる");
        } else {
        System.out.println("まだ飲めない");
        }
        
        int score = 75;
        if (score >= 80) {
        System.out.println("優秀");
        } else if (score >= 60) {
        System.out.println("合格");
        } else {
        System.out.println("不合格");
        }
        
        if (name.equals("Ruri")){
        System.out.println("本人です");
        } else {
        System.out.println("別人です");
        }

        for (int i = 0; i < 5; i++) {
        System.out.println(i);
        }
        for (int i = 1; i<= 3; i++) {
        System.out.println("Ruri");
        }
        for (int i = 1; i <= 10; i++) {
        if (i % 2 == 0) {
        System.out.println(i + "は偶数");
        }
        }
        
        for (int i = 10; i>= 1; i--) {
        System.out.println(i);
        }

        int[] numbers = {10, 50, 30};
        int max = numbers[0];

        for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] > max) {
        max = numbers[i];
        }
        }
        System.out.println(max);

        int smaller = getSmaller(10, 20);  //
        System.out.println(smaller);

        Person p = new Person("Ruri",24);
        System.out.println(p.getName()); // Ruri
        p.setName("Akari");
        p.setAge(25);
        p.introduce();//私はAkariです。年齢は25です。

        Person[] people = {
        new Person("Ruri", 24),
        new Person("Akari", 25),
        new Person("Yuki", 22)
    };

    // 一番年齢が高い人を探す
        Person oldest = people[0]; // とりあえず最初の人を基準にする

        for (int i = 1; i < people.length; i++) {
        if (people[i].getAge() > oldest.getAge()) {
        oldest = people[i];
    }
}

// 結果を表示
        for (int i = 0; i < people.length; i++) {
        people[i].introduce();
}
        System.out.println("一番年齢が高い人：");
        oldest.introduce();
        
        for (int i = 0; i < people.length; i++) {
    if (people[i].getAge() >= 20) {
        people[i].introduce();
    }
}
    Person youngest = people[0]; // とりあえず最初の人を基準にする

    for (int i = 1; i < people.length; i++) {
    if (people[i].getAge() < youngest.getAge()) {
        youngest = people[i];
    }
}

    System.out.println("一番年齢が低い人：");
    youngest.introduce();
    }

public static int getSmaller(int a, int b) {
        return a < b ? a : b;

    }
}