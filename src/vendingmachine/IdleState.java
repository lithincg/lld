package vendingmachine;

public class IdleState extends VendingMachineState{
    public IdleState(VendingMachine vm){
        super(vm);
    }

    @Override
    public void selectItem(String itemId,int qty){
        synchronized(vm){
            int currentQty=vm.getSelectedItems().getOrDefault(itemId,0);
            if(!vm.getInventory().isItemAvailable(itemId,currentQty+qty)){
                throw new IllegalArgumentException("Item unavailable or insufficient stock: "+itemId);
            }
            vm.getSelectedItems().merge(itemId,qty,Integer::sum);
        }
    }

    @Override
    public void confirmOrder(){
        synchronized(vm){
            if(vm.getSelectedItems().isEmpty()){
                throw new IllegalStateException("Select at least one item before confirming.");
            }
            vm.setState(new ProcessMoney(vm));
        }
    }

    @Override
    public void insertMoney(Denomination denomination){
        throw new IllegalStateException("Confirm your order before inserting money.");
    }

    @Override
    public void dispenseItems(){
        throw new IllegalStateException("Confirm order and pay before dispensing.");
    }

    @Override
    public void refundMoney(){
        synchronized(vm){
            vm.resetTransaction();
        }
    }
}