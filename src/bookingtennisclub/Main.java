package bookingtennisclub;

public class Main {
    public static void main(String[] args) {
        Session session = new Session("Morning tennis", 10);
        assert session.book(5);
        assert session.getAvailable() == 5;

        assert !session.cancel(6);
        assert session.getAvailable() == 5;
    }
}
