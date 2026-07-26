package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.BookingEntity;
import web.Clinic_Mahamora.repository.BookingRepository;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Menampilkan semua booking
    public List<BookingEntity> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Menampilkan booking berdasarkan ID
    public BookingEntity getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking tidak ditemukan"));
    }

    // Menambahkan booking
    public BookingEntity createBooking(BookingEntity booking) {

        // Status default saat booking dibuat
        booking.setStatus("Menunggu Konfirmasi");

        return bookingRepository.save(booking);
    }

    // Mengubah booking
    public BookingEntity updateBooking(Long id, BookingEntity booking) {

        BookingEntity existingBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking tidak ditemukan"));

        existingBooking.setName(booking.getName());
        existingBooking.setEmail(booking.getEmail());
        existingBooking.setPhone(booking.getPhone());
        existingBooking.setTreatment(booking.getTreatment());
        existingBooking.setDate(booking.getDate());
        existingBooking.setDoctor(booking.getDoctor());
        existingBooking.setMessage(booking.getMessage());
        existingBooking.setStatus(booking.getStatus());

        return bookingRepository.save(existingBooking);
    }

    // Menghapus booking
    public void deleteBooking(Long id) {

        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking tidak ditemukan"));

        bookingRepository.delete(booking);
    }
}