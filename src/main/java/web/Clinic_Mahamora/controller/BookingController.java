package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.*;
import web.Clinic_Mahamora.entity.BookingEntity;
import web.Clinic_Mahamora.service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Menampilkan semua booking
    @GetMapping
    public List<BookingEntity> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // Menampilkan booking berdasarkan ID
    @GetMapping("/{id}")
    public BookingEntity getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    // Menambahkan booking
    @PostMapping
    public BookingEntity createBooking(@RequestBody BookingEntity booking) {
        return bookingService.createBooking(booking);
    }

    // Mengubah booking
    @PutMapping("/{id}")
    public BookingEntity updateBooking(@PathVariable Long id,
                                       @RequestBody BookingEntity booking) {
        return bookingService.updateBooking(id, booking);
    }

    // Menghapus booking
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "Booking berhasil dihapus";
    }
}