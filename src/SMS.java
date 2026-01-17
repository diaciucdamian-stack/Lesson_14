public class SMS extends Mesaj{
    @Override
    void send(String mesaj){
        System.out.println("Mesajul trimis prin SMS este: " + mesaj);
    }
}
