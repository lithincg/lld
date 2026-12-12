package vendingmachine;

import java.util.EnumMap;
import java.util.Map;

public class DispenseState extends VendingMachineState{
    public DispenseState(VendingMachine vm){
        super(vm);
    }

    @Override
    public void selectItem(String itemId,int qty){
        throw new IllegalStateException("Dispensing in progress.");
    }

    @Override
    public void confirmOrder(){
        throw new IllegalStateException("Dispensing in progress.");
    }

    @Override
    public void insertMoney(Denomination denomination){
        throw new IllegalStateException("Payment already complete.");
    }

    @Override
    public void dispenseItems(){
        synchronized(vm){
            int totalCost=vm.calculateOrderTotal();
            int changeAmount=vm.getBalance()-totalCost;
            Map<Denomination,Integer> changeReturned=calculateAndDeductChange(changeAmount);

            for(Map.Entry<String,Integer> entry:vm.getSelectedItems().entrySet()){
                vm.getInventory().dispense(entry.getKey(),entry.getValue());
            }

            vm.resetTransaction();
            vm.setState(new IdleState(vm));
            System.out.println("Items dispensed. Change returned: "+changeReturned);
        }
    }

    @Override
    public void refundMoney(){
        synchronized(vm){
            int refund=vm.getBalance();
            vm.resetTransaction();
            vm.setState(new IdleState(vm));
            System.out.println("Refunded: "+refund);
        }
    }

    private Map<Denomination,Integer> calculateAndDeductChange(int changeAmount){
        Map<Denomination,Integer> changeToReturn=new EnumMap<>(Denomination.class);
        Denomination[] denoms=Denomination.values();

        for(int i=denoms.length-1;i>=0&&changeAmount>0;i--){
            Denomination d=denoms[i];
            int used=Math.min(vm.getCashVault().getOrDefault(d,0),changeAmount/d.getValue());
            if(used>0){
                changeToReturn.put(d,used);
                changeAmount-=used*d.getValue();
            }
        }

        if(changeAmount>0){
            throw new IllegalStateException("Insufficient change in machine. Call refundMoney().");
        }

        changeToReturn.forEach((d,count)->vm.getCashVault().merge(d,-count,Integer::sum));
        return changeToReturn;
    }
}