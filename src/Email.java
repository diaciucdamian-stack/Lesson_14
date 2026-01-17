public class Email extends Mesaj{
    @Override
    void send(String mesaj){
        System.out.println("Mesajul trimis prin Email este: " + mesaj);
    }
}
