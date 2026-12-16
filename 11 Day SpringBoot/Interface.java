
interface Message{
    void send(String mesg);
}

class Email implements Message{
    public void send(String mesg){
        System.out.println("Email sent: " + mesg);
    };
}

class Sms implements Message{
    public void send(String mesg){
        System.out.println("SMS sent: " + mesg);
    };
}

public class Interface {
    private final Message sender;

    Interface(Message sender){
        this.sender = sender;
    }
    public void notify(String mesg) {
        sender.send(mesg);
    }
}
