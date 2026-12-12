package vendingmachine;

public class ItemSlot{
    private final Item item;
    private int quantity;

    public ItemSlot(Item item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    public Item getItem(){
        return item;
    }
    public int getQuantity(){
        return quantity;
    }

    public void addQuantity(int qty){
        this.quantity += qty;
    }

    public boolean deductQuantity(int qty){
        if (qty <= 0 || this.quantity < qty) return false;
        this.quantity -= qty;
        return true;
    }
}
