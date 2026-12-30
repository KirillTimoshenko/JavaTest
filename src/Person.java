public class Person implements TestInterface {

    private int age;
    private String name;
    private String city;

    public Person(String name, int age, String city) {
        this.name = name;
        this.city = city;
        this.age = age;
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.age;
    }

    public String getCity(){
        return this.city;
    }

    public String geCity(int regionCode) {
        return this.city + regionCode;
    }

    @Override
    public String sayHello() {
        return "HI, my name is " + this.name;
    }

}