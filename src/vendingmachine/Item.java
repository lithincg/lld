package vendingmachine;

public class Item {
    private int price;
    private final String itemId;
    private String name;
    public Item(int price,String itemId,String name){
        this.price=price;
        this.name=name;
        this.itemId=itemId;
    }

    public String getItemId() {
        return itemId;
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }
}
