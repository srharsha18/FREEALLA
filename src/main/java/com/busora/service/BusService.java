package com.busora.service;

import com.busora.dto.BusDTO;
import com.busora.exception.ResourceNotFoundException;
import com.busora.model.Bus;
import com.busora.model.Seat;
import com.busora.repository.BusRepository;
import com.busora.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BusService {

    private final BusRepository busRepository;
    private final SeatRepository seatRepository;

    @Autowired
    public BusService(BusRepository busRepository, SeatRepository seatRepository) {
        this.busRepository = busRepository;
        this.seatRepository = seatRepository;
    }

    private String normalizeCityName(String city) {
        if (city == null) return "";
        String c = city.trim();
        String lower = c.toLowerCase();
        if (lower.equals("bangalore") || lower.equals("bengaluru")) return "Bengaluru";
        if (lower.equals("mysore") || lower.equals("mysuru")) return "Mysuru";
        if (lower.equals("mangalore") || lower.equals("mangaluru")) return "Mangaluru";
        if (lower.equals("hubli") || lower.equals("hubballi")) return "Hubballi";
        if (lower.equals("belgaum") || lower.equals("belagavi")) return "Belagavi";
        if (lower.equals("shimoga") || lower.equals("shivamogga")) return "Shivamogga";
        if (lower.equals("gulbarga") || lower.equals("kalaburagi")) return "Kalaburagi";
        return c;
    }

    public List<BusDTO> searchBuses(String fromCity, String toCity, LocalDate date,
                                    String busTypeFilter, Double maxPrice, Boolean acOnly) {
        List<Bus> buses;

        if (fromCity != null && !fromCity.trim().isEmpty() &&
            toCity != null && !toCity.trim().isEmpty()) {
            String normFrom = normalizeCityName(fromCity);
            String normTo = normalizeCityName(toCity);
            buses = busRepository.searchBusesByCities(normFrom, normTo);
            if (buses.isEmpty() && (!normFrom.equalsIgnoreCase(fromCity.trim()) || !normTo.equalsIgnoreCase(toCity.trim()))) {
                buses = busRepository.searchBusesByCities(fromCity.trim(), toCity.trim());
            }
        } else if (fromCity != null && !fromCity.trim().isEmpty()) {
            buses = busRepository.searchBusesBySingleCity(normalizeCityName(fromCity));
        } else if (toCity != null && !toCity.trim().isEmpty()) {
            buses = busRepository.searchBusesBySingleCity(normalizeCityName(toCity));
        } else {
            buses = busRepository.findByActiveTrue();
        }

        return buses.stream()
            .filter(b -> {
                if (busTypeFilter != null && !busTypeFilter.equalsIgnoreCase("ALL")) {
                    if (!b.getBusType().name().equalsIgnoreCase(busTypeFilter)) {
                        return false;
                    }
                }
                if (acOnly != null && acOnly) {
                    if (!b.getBusType().name().contains("AC")) {
                        return false;
                    }
                }
                if (maxPrice != null && maxPrice > 0) {
                    if (b.getBaseFare() > maxPrice) {
                        return false;
                    }
                }
                return true;
            })
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    public Bus getBusById(Long id) {
        return busRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Bus not found with ID: " + id));
    }

    public List<Seat> getSeatsForBus(Long busId) {
        // Verify bus exists
        getBusById(busId);
        return seatRepository.findByBusIdOrderBySeatNumberAsc(busId);
    }

    public BusDTO convertToDTO(Bus bus) {
        BusDTO dto = new BusDTO();
        dto.setId(bus.getId());
        dto.setBusNumber(bus.getBusNumber());
        dto.setOperatorName(bus.getOperatorName());
        dto.setBusType(bus.getBusType());
        dto.setCategoryBadge(bus.getCategoryBadge());
        dto.setComfortLevel(bus.getComfortLevel());
        dto.setTotalSeats(bus.getTotalSeats());
        int availableSeats = bus.getTotalSeats();
        try {
            int unbooked = seatRepository.countByBusIdAndBookedFalse(bus.getId());
            availableSeats = (unbooked > 0) ? unbooked : bus.getAvailableSeatsCount();
        } catch (Exception e) {
            availableSeats = bus.getTotalSeats();
        }
        dto.setAvailableSeats(availableSeats);
        dto.setBaseFare(bus.getBaseFare());
        dto.setDynamicFare(bus.calculateDynamicFare(1));
        dto.setDepartureTime(bus.getDepartureTime());
        dto.setArrivalTime(bus.getArrivalTime());
        dto.setRating(bus.getRating());
        dto.setAmenities(bus.getAmenitiesList());
        dto.setActive(bus.isActive());

        if (bus.getRoute() != null) {
            dto.setRouteId(bus.getRoute().getId());
            dto.setSourceCity(bus.getRoute().getSourceCity());
            dto.setDestinationCity(bus.getRoute().getDestinationCity());
            dto.setDistanceKm(bus.getRoute().getDistanceKm());
            dto.setDurationHours(bus.getRoute().getEstimatedDurationHours());
        }

        return dto;
    }
}
