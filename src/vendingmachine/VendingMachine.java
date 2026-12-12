package vendingmachine;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class VendingMachine{
    private int balance;
    private final Inventory inventory;
    private final Map<String,Integer> selectedItems;
    private VendingMachineState currentState;
    private final Map<Denomination,Integer> cashVault=new EnumMap<>(Denomination.class);

    public VendingMachine(){
        this.inventory=new Inventory();
        this.selectedItems=new HashMap<>();
        this.currentState=new IdleState(this);
    }

    public synchronized Map<Denomination,Integer> collectMoney(){
        Map<Denomination,Integer> collected=new EnumMap<>(cashVault);
        cashVault.clear();
        return collected;
    }

    public synchronized void loadChange(Denomination denomination,int count){
        cashVault.merge(denomination,count,Integer::sum);
    }

    public void displayItems(){
        for(ItemSlot slot:inventory.getAllSlots()){
            Item item=slot.getItem();
            System.out.printf("%s | %s | Price: %d | Stock: %d%n",
                    item.getItemId(),item.getName(),item.getPrice(),slot.getQuantity());
        }
    }

    public void refillItem(String itemId,int qty){
        inventory.refill(itemId,qty);
    }

    public VendingMachineState getState(){
        return currentState;
    }

    public void setState(VendingMachineState newState){
        this.currentState=newState;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public Map<String,Integer> getSelectedItems(){
        return selectedItems;
    }

    public Map<Denomination,Integer> getCashVault(){
        return cashVault;
    }

    public int getBalance(){
        return balance;
    }

    public void addBalance(int amount){
        this.balance+=amount;
    }

    public int calculateOrderTotal(){
        int total=0;
        for(Map.Entry<String,Integer> entry:selectedItems.entrySet()){
            total+=inventory.getItem(entry.getKey()).getPrice()*entry.getValue();
        }
        return total;
    }

    public void resetTransaction(){
        selectedItems.clear();
        balance=0;
    }
}