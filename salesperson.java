public class salesperson {
    private int salespersonID;
    private String name;
 
    public salesperson(int var1, String var2) {
       this.salespersonID = var1;
       this.name = var2;
    }
 
    public int getSalespersonID() {
       return this.salespersonID;
    }
 
    public String getName() {
       return this.name;
    }
}