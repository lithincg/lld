package parkinglot;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingLotSystem lot = new ParkingLotSystem();
        EntryPoint entryGate = new EntryPoint(lot);
        ExitPoint exitGate = new ExitPoint(lot);

        Vehicle car = new Car(VehicleType.CAR, "KA-01-AB-1234");
        Vehicle bike = new Motorcycle(VehicleType.MOTORCYCLE, "KA-01-XY-9999");
        Vehicle truck = new Truck(VehicleType.TRUCK, "KA-01-TR-0001");

        System.out.println("Available Cars before: " + lot.getAvailableSpots(VehicleType.CAR));

        Ticket carTicket = entryGate.inbound(car);
        Ticket bikeTicket = entryGate.inbound(bike);
        Ticket truckTicket = entryGate.inbound(truck);

        System.out.println("Parked Car at: " + carTicket.getSpot().getSpotId() + " | Ticket: " + carTicket.getTicketId());
        System.out.println("Parked Bike at: " + bikeTicket.getSpot().getSpotId() + " | Ticket: " + bikeTicket.getTicketId());
        System.out.println("Parked Truck at: " + truckTicket.getSpot().getSpotId() + " | Ticket: " + truckTicket.getTicketId());
        System.out.println("Available Cars after entry: " + lot.getAvailableSpots(VehicleType.CAR));

        System.out.println("\n--- Exiting Car ---");
        System.out.println(exitGate.outbound(carTicket));
        System.out.println("Car spot still occupied? " + carTicket.getSpot().getStatus());
        System.out.println("Available Cars after exit: " + lot.getAvailableSpots(VehicleType.CAR));

        // Concurrent multi-gate test (2 entry gates + 2 exit gates across 4 threads)
        EntryPoint gate1 = new EntryPoint(lot);
        EntryPoint gate2 = new EntryPoint(lot);
        ExitPoint exit1 = new ExitPoint(lot);
        ExitPoint exit2 = new ExitPoint(lot);

        int n = 20;
        Set<String> assignedSpots = ConcurrentHashMap.newKeySet();
        List<Ticket> concurrentTickets = java.util.Collections.synchronizedList(new java.util.ArrayList<>());
        CountDownLatch entryLatch = new CountDownLatch(n);

        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            for (int i = 0; i < n; i++) {
                final int id = i;
                pool.submit(() -> {
                    EntryPoint gate = (id % 2 == 0) ? gate1 : gate2;
                    Ticket t = gate.inbound(new Car(VehicleType.CAR, "KA-02-" + id));
                    if (t != null) {
                        assignedSpots.add(t.getSpot().getSpotId());
                        concurrentTickets.add(t);
                    }
                    entryLatch.countDown();
                });
            }
            entryLatch.await();

            System.out.println("\n--- Concurrent Entry (" + n + " cars) ---");
            System.out.println("Unique spots assigned: " + assignedSpots.size() + " (expected " + n + ")");
            System.out.println("Available Cars after burst: " + lot.getAvailableSpots(VehicleType.CAR));

            CountDownLatch exitLatch = new CountDownLatch(concurrentTickets.size());
            for (int i = 0; i < concurrentTickets.size(); i++) {
                final int id = i;
                pool.submit(() -> {
                    ExitPoint exit = (id % 2 == 0) ? exit1 : exit2;
                    exit.outbound(concurrentTickets.get(id));
                    exitLatch.countDown();
                });
            }
            exitLatch.await();

            System.out.println("Available Cars after concurrent exit: " + lot.getAvailableSpots(VehicleType.CAR));
        }
    }
}
