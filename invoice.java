import java.util.Date;
import java.util.List;

public class invoice {
    private int invoiceID;
    private Date date;
    private double finalPrice;
    private double tax;
    private customer customer;
    private salesperson salesperson;
    private vehicle vehicle;
    private TradeInVehicle tradeInVehicle;
    private List<option> options;

    public invoice(int invoiceID, Date date, double finalPrice, double tax,
                   customer customer, salesperson salesperson, vehicle vehicle,
                   TradeInVehicle tradeInVehicle, List<option> options) {
        this.invoiceID = invoiceID;
        this.date = date;
        this.finalPrice = finalPrice;
        this.tax = tax;
        this.customer = customer;
        this.salesperson = salesperson;
        this.vehicle = vehicle;
        this.tradeInVehicle = tradeInVehicle;
        this.options = options;
    }
}
