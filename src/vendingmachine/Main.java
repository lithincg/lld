package vendingmachine;

public class Main {
    public static void main(String[] args) {
        VendingMachine vm = new VendingMachine();

        // 1. Seed inventory
        vm.getInventory().addItem("A1", "Coke", 40, 5);
        vm.getInventory().addItem("A2", "Lays", 20, 3);
        vm.getInventory().addItem("B1", "Snickers", 50, 2);

        System.out.println("=== Initial Inventory ===");
        vm.displayItems();

        // 2. Happy path: select multiple items -> confirm -> pay -> dispense
        System.out.println("\n=== Test 1: Happy Path Purchase ===");
        vm.getState().selectItem("A1", 2); // 80
        vm.getState().selectItem("A2", 1); // 20 -> Total = 100
        vm.getState().confirmOrder();

        vm.getState().insertMoney(Denomination.FIFTY);
        vm.getState().insertMoney(Denomination.HUNDRED); // Total inserted = 150 -> transitions to DispenseState
        vm.getState().dispenseItems(); // Dispenses items, returns 50 change, resets to IdleState

        System.out.println("\n=== Inventory After Purchase ===");
        vm.displayItems();

        // 3. Refund flow
        System.out.println("\n=== Test 2: Payment Refund ===");
        vm.getState().selectItem("B1", 1); // 50
        vm.getState().confirmOrder();
        vm.getState().insertMoney(Denomination.TWENTY);
        vm.getState().refundMoney(); // Refunds 20, resets to IdleState

        // 4. Edge cases (insufficient stock & invalid state action)
        System.out.println("\n=== Test 3: Edge Cases ===");
        try {
            vm.getState().selectItem("B1", 10); // Only 2 in stock
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected stock error: " + e.getMessage());
        }

        try {
            vm.getState().insertMoney(Denomination.TEN); // Still in IdleState
        } catch (IllegalStateException e) {
            System.out.println("Caught expected state error: " + e.getMessage());
        }
    }
}