package vendingmachine;

public abstract class VendingMachineState {
    protected final VendingMachine vm;

    protected VendingMachineState(VendingMachine vm) {
        this.vm = vm;
    }

    public abstract void selectItem(String itemId, int qty);
    public abstract void confirmOrder();
    public abstract void insertMoney(Denomination denomination);
    public abstract void dispenseItems();
    public abstract void refundMoney();
}