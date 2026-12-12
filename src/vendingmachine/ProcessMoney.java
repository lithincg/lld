package vendingmachine;

public class ProcessMoney extends VendingMachineState{
    public ProcessMoney(VendingMachine vm){
        super(vm);
    }

    @Override
    public void selectItem(String itemId, int qty){
        throw new IllegalStateException("Order already confirmed. Refund to modify items.");
    }

    @Override
    public void confirmOrder(){
        throw new IllegalStateException("Order is already confirmed.");
    }

    @Override
    public void insertMoney(Denomination denomination){
        synchronized (vm){
            vm.getCashVault().merge(denomination, 1, Integer::sum);
            vm.addBalance(denomination.getValue());
            if (vm.getBalance() >= vm.calculateOrderTotal()){
                vm.setState(new DispenseState(vm));
            }
        }
    }

    @Override
    public void dispenseItems(){
        throw new IllegalStateException("Insufficient balance to dispense.");
    }

    @Override
    public void refundMoney(){
        synchronized (vm){
            int refund = vm.getBalance();
            vm.resetTransaction();
            vm.setState(new IdleState(vm));
            System.out.println("Refunded: " + refund);
        }
    }
}