package com.busora.config;

import com.busora.model.*;
import com.busora.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Automatically initializes seed data on application startup if database is empty.
 * Guarantees zero-friction demonstration during college viva/project presentations.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final RouteRepository routeRepository;
    private final BusRepository busRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final PaymentRepository paymentRepository;

    public DataInitializer(UserRepository userRepository,
                           RouteRepository routeRepository,
                           BusRepository busRepository,
                           SeatRepository seatRepository,
                           BookingRepository bookingRepository,
                           PassengerRepository passengerRepository,
                           PaymentRepository paymentRepository) {
        this.userRepository = userRepository;
        this.routeRepository = routeRepository;
        this.busRepository = busRepository;
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.count() > 0 && busRepository.count() > 0) {
            log.info("FREEALLA database already initialized with {} users and {} buses. Skipping seed.", userRepository.count(), busRepository.count());
            return;
        }

        log.info("Initializing FREEALLA database with sample data...");

        // 1. Create Default Users
        User admin = new User("System Administrator", "admin@busora.com", "admin123", "+91 9876543210", Role.ADMIN);
        User rahul = new User("Rahul Sharma", "rahul@busora.com", "user123", "+91 9822012345", Role.USER);
        User priya = new User("Priya Patel", "priya@busora.com", "user123", "+91 9833054321", Role.USER);

        userRepository.saveAll(List.of(admin, rahul, priya));

        // 2. Create Popular Karnataka Routes (Real World Highway Network)
        Route r1 = new Route("Bengaluru", "Mysuru", 145.0, 2.5);
        Route r2 = new Route("Bengaluru", "Mangaluru", 350.0, 7.5);
        Route r3 = new Route("Bengaluru", "Hubballi", 410.0, 7.0);
        Route r4 = new Route("Bengaluru", "Belagavi", 505.0, 8.5);
        Route r5 = new Route("Mysuru", "Udupi", 310.0, 6.5);
        Route r6 = new Route("Bengaluru", "Davanagere", 260.0, 4.5);
        Route r7 = new Route("Hubballi", "Bengaluru", 410.0, 7.0);
        Route r8 = new Route("Mangaluru", "Bengaluru", 350.0, 7.5);
        Route r9 = new Route("Bengaluru", "Shivamogga", 300.0, 5.5);
        Route r10 = new Route("Shivamogga", "Bengaluru", 300.0, 5.5);
        Route r11 = new Route("Bengaluru", "Gokarna", 490.0, 8.5);
        Route r12 = new Route("Bengaluru", "Kalaburagi", 570.0, 9.5);
        Route r13 = new Route("Bengaluru", "Chikkamagaluru", 245.0, 4.5);
        Route r14 = new Route("Mangaluru", "Udupi", 55.0, 1.2);
        Route r15 = new Route("Mysuru", "Bengaluru", 145.0, 2.5);

        routeRepository.saveAll(List.of(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15));

        // 3. Create Specialized Buses using OOPS Subclasses (Karnataka Parody Edition)
        List<Bus> buses = new ArrayList<>();

        // Bus 1: Namma Airavata Express (AC Sleeper on Bengaluru - Mysuru)
        SleeperBus b1 = new SleeperBus("KA-01-FA-1008", "Namma Airavata (Strictly Paid)", BusType.AC_SLEEPER, 28,
                750.00, LocalTime.of(6, 30), LocalTime.of(9, 0), r1,
                "WiFi, USB Charging, Clean Blankets, Mineral Water, GPS Tracking (Illi Free Alla Guru!)");
        b1.setRating(4.9);
        buses.add(b1);

        // Bus 2: Guru Rajahamsa Express (AC Seater on Bengaluru - Mysuru)
        ACBus b2 = new ACBus("KA-05-FA-2020", "Guru Luxury Rajahamsa", BusType.AC_SEATER, 32,
                350.00, LocalTime.of(8, 0), LocalTime.of(10, 30), r1,
                "Pushback Seats, USB Charging, Kannada FM, Punctuality Guaranteed");
        b2.setRating(4.7);
        buses.add(b2);

        // Bus 3: Karavali Diamond Sleeper (AC Sleeper on Bengaluru - Mangaluru)
        SleeperBus b3 = new SleeperBus("KA-19-FA-3344", "Karavali Diamond Sleeper", BusType.AC_SLEEPER, 28,
                850.00, LocalTime.of(21, 30), LocalTime.of(5, 0), r2,
                "AC, Bed Roll, Pillow, Live GPS, Shiradi Ghat Smooth Air Suspension");
        b3.setRating(4.9);
        buses.add(b3);

        // Bus 4: North Karnataka Express (AC Seater on Bengaluru - Hubballi)
        ACBus b4 = new ACBus("KA-25-FA-5566", "North KA Express (Payment Compulsory)", BusType.AC_SEATER, 32,
                680.00, LocalTime.of(7, 0), LocalTime.of(14, 0), r3,
                "Air Conditioned, Charging Port, Tea Break at Sira, Wide Legroom");
        b4.setRating(4.6);
        buses.add(b4);

        // Bus 5: Kunda City Multi-Axle Volvo (AC Sleeper on Bengaluru - Belagavi)
        SleeperBus b5 = new SleeperBus("KA-22-FA-7788", "Kunda City Multi-Axle Volvo", BusType.AC_SLEEPER, 28,
                980.00, LocalTime.of(20, 0), LocalTime.of(4, 30), r4,
                "Luxury Sleeper Berths, Reading Light, Clean Linen, GPS Tracking");
        b5.setRating(4.8);
        buses.add(b5);

        // Bus 6: Benne Dosa Superfast AC (AC Seater on Bengaluru - Davanagere)
        ACBus b6 = new ACBus("KA-17-FA-9900", "Benne Dosa Superfast AC", BusType.AC_SEATER, 32,
                520.00, LocalTime.of(6, 0), LocalTime.of(10, 30), r6,
                "AC, Reclining Seats, Davanagere Stop, USB Phone Charging");
        b6.setRating(4.5);
        buses.add(b6);

        // Bus 7: Coastal Non-AC SuperDeluxe (Non-AC Seater on Mysuru - Udupi)
        NonACBus b7 = new NonACBus("KA-20-FA-4411", "Coastal Non-AC SuperDeluxe", BusType.NON_AC_SEATER, 36,
                420.00, LocalTime.of(13, 0), LocalTime.of(19, 30), r5,
                "Fresh Breeze, Luggage Hold, Clean Interiors, First Aid Kit");
        b7.setRating(4.3);
        buses.add(b7);

        // Bus 8: Hubballi Return Airavata (AC Sleeper on Hubballi - Bengaluru)
        SleeperBus b8 = new SleeperBus("KA-25-FA-8899", "Hubballi Return Airavata", BusType.AC_SLEEPER, 28,
                820.00, LocalTime.of(22, 0), LocalTime.of(5, 0), r7,
                "Clean Blankets, Water Bottle, GPS, Smooth Highway Drive");
        b8.setRating(4.7);
        buses.add(b8);

        // Bus 9: Jog Falls Sleeper Express (AC Sleeper on Bengaluru - Shivamogga)
        SleeperBus b9 = new SleeperBus("KA-14-FA-5522", "Jog Falls Multi-Axle Sleeper", BusType.AC_SLEEPER, 28,
                650.00, LocalTime.of(22, 30), LocalTime.of(4, 0), r9,
                "AC, Clean Linens, USB Fast Charger, Direct NH-69 Route");
        b9.setRating(4.8);
        buses.add(b9);

        // Bus 10: Om Beach Sunset Cruise (AC Sleeper on Bengaluru - Gokarna)
        SleeperBus b10 = new SleeperBus("KA-30-FA-7711", "Gokarna Beachliner Sleeper", BusType.AC_SLEEPER, 28,
                920.00, LocalTime.of(21, 0), LocalTime.of(6, 30), r11,
                "Sleeper Berths, Reading Lamp, Mineral Water, Coastal Air Ride");
        b10.setRating(4.9);
        buses.add(b10);

        // Bus 11: Kalyana Karnataka Superfast (AC Seater on Bengaluru - Kalaburagi)
        ACBus b11 = new ACBus("KA-32-FA-8844", "Kalyana KA Superfast AC", BusType.AC_SEATER, 32,
                880.00, LocalTime.of(19, 30), LocalTime.of(5, 0), r12,
                "Air Conditioned, Pushback Seats, NH-50 Highway Drive");
        b11.setRating(4.6);
        buses.add(b11);

        // Bus 12: Coffee Hills Express (AC Seater on Bengaluru - Chikkamagaluru)
        ACBus b12 = new ACBus("KA-18-FA-1234", "Coffee Hills Highway Express", BusType.AC_SEATER, 32,
                480.00, LocalTime.of(7, 30), LocalTime.of(12, 0), r13,
                "Chilled AC, Scenic Hassan Route, Fresh Coffee Stop");
        b12.setRating(4.7);
        buses.add(b12);

        // Bus 13: Coastal Highway Shuttle (Non-AC Seater on Mangaluru - Udupi)
        NonACBus b13 = new NonACBus("KA-20-FA-9955", "Coastal Flyover Rapid", BusType.NON_AC_SEATER, 36,
                95.00, LocalTime.of(9, 0), LocalTime.of(10, 15), r14,
                "Quick Coastal Hop, NH-66 Four-Lane Speed, Clean Seats");
        b13.setRating(4.4);
        buses.add(b13);

        // Bus 14: Mysuru Expressway Bullet (AC Seater on Mysuru - Bengaluru)
        ACBus b14 = new ACBus("KA-09-FA-6677", "Mysuru Expressway Bullet", BusType.AC_SEATER, 32,
                320.00, LocalTime.of(16, 0), LocalTime.of(18, 30), r15,
                "NH-275 10-Lane Expressway, Pushback Seats, Ultra Punctual");
        b14.setRating(4.9);
        buses.add(b14);

        busRepository.saveAll(buses);

        // 4. Generate Seats for each bus
        for (Bus bus : buses) {
            List<Seat> seats = new ArrayList<>();
            int total = bus.getTotalSeats();
            boolean isSleeper = bus.getBusType() == BusType.AC_SLEEPER || bus.getBusType() == BusType.NON_AC_SLEEPER;

            for (int i = 1; i <= total; i++) {
                String seatNum;
                String deck = "LOWER";
                String seatClassification = isSleeper ? "SLEEPER" : "SEATER";

                if (isSleeper) {
                    if (i <= total / 2) {
                        seatNum = "L" + i;
                        deck = "LOWER";
                    } else {
                        seatNum = "U" + (i - (total / 2));
                        deck = "UPPER";
                    }
                } else {
                    seatNum = "S" + i;
                }

                Seat s = new Seat(seatNum, deck, seatClassification, bus);
                if (i == 3 || i == 4) {
                    s.setLadiesReserved(true);
                }
                // Pre-book couple seats for realistic visual representation
                if (i == 5 || i == 6) {
                    s.setBooked(true);
                }
                seats.add(s);
            }
            seatRepository.saveAll(seats);
        }

        // 5. Create Initial Sample Booking for Rahul Sharma
        Bus demoBus = buses.get(0);
        Booking demoBooking = new Booking(
            "FREEALLA-20261114-8841",
            rahul,
            demoBus,
            LocalDate.now().plusDays(2),
            1680.00,
            336.00,
            1344.00,
            "FREEALLA20"
        );

        List<Seat> bus1Seats = seatRepository.findByBusIdOrderBySeatNumberAsc(demoBus.getId());
        Seat bookedSeat1 = bus1Seats.get(4); // L5
        Seat bookedSeat2 = bus1Seats.get(5); // L6
        bookedSeat1.setBooked(true);
        bookedSeat2.setBooked(true);

        Passenger p1 = new Passenger("Rahul Sharma", 24, "MALE", bookedSeat1);
        Passenger p2 = new Passenger("Aman Verma", 25, "MALE", bookedSeat2);
        demoBooking.addPassenger(p1);
        demoBooking.addPassenger(p2);

        Payment payment = new Payment("TXN-UPI-993412089", "UPI", 1344.00, PaymentStatus.SUCCESS);
        demoBooking.setPayment(payment);

        bookingRepository.save(demoBooking);

        log.info("FREEALLA sample data successfully initialized! Ready for testing.");
    }
}

