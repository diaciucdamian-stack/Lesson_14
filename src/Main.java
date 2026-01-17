//polimorfism = aceeasi nmetoda poate sa aiba comportamente diferite in functie de obiectul care il foloseste

//abstractizarea = ascundem detaliile simple si expunem doar esentialul(clasele abstracte nu pot fi declarate direct, metodele abstracte trebuie implementate de clasele copil)

//sa se creeze o clasa abstracta angajat, cu metoda abstracta calculateSalary ,clasele manager si programator trebuie sa mosteneasca din clasa angajat

//sa se foloseasca polimorfismul cu clasa de baza figura cu metoda Aria si cu clasele copil cerc si dreptunghi

//de creeat o clasa abstracta mesaj care contine metoda abstracta send, de creeat clasele copil email si sms si de aratat abstractizarea
public class Main {
    public static void main(String[] args){
    /*    Student s1 = new Student();
        s1.setName("Ana");
        s1.setGrade(10);

        System.out.println("Student name is " + s1.getName());
        System.out.println("Student grade is " + s1.getGrade());




        Animal[] animals = { new Animal(), new Dog(), new Cat()};

        for(Animal a : animals){
            a.sound();
        }



        Payment p1 = new Card();
        Payment p2 = new Cash();
        Payment p3 = new PayPal();

        p1.processPayment(50.0);
        p2.processPayment(125.5);
        p3.processPayment(140);


        Angajat a1 = new Manager();
        Angajat a2 = new Programator();

        a1.calculateSalary(2000);
        a2.calculateSalary(1500);



        Figura[] figuri = {new Figura(), new Cerc(), new Dreptunghi()};
        for (Figura F : figuri){
            F.Aria();
        }

     */
        Mesaj m1 = new Email();
        Mesaj m2 = new SMS();

        m1.send("Buna ziua!");
        m2.send("Buna seara!");
    }
}