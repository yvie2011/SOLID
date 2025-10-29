package DIP.Avant_DIP;

public class OrderProcessor {

    private MysqlDatabase database;
    public OrderProcessor() {
    this.database = new MysqlDatabase();
}
    public void processOrder(String order) {
    database.save(order);
}
}
