package sample;

public class App {

    public static void main(String[] args) {

        TaxiService service = new TaxiService(4);

        service.bookTaxi(1, Location.A, Location.B, 9);
        service.bookTaxi(2, Location.B, Location.D, 9);
        service.bookTaxi(3, Location.B, Location.C, 12);
        service.bookTaxi(4, Location.A, Location.F, 12);
     
        service.displayTaxiDetails();
    }
}