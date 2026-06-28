
import com.hospital.hms.entity.Appointment;
import com.hospital.hms.entity.Billing;
import com.hospital.hms.repository.BillingRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository apptRepo;
    private final BillingRepository     billRepo;

    public AppointmentService(AppointmentRepository apptRepo,
                              BillingRepository billRepo) {
        this.apptRepo = apptRepo;
        this.billRepo = billRepo;
    }

    public Appointment book(Appointment a) {
        return apptRepo.save(a);
    }

    public List<Appointment> getAll()              { return apptRepo.findAll(); }
    public Appointment       getById(Long id)      { return apptRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Appointment not found: " + id)); }

    // When appointment is completed → auto-create a bill
    public Appointment complete(Long apptId) {
        Appointment a = getById(apptId);
        a.setStatus("Completed");
        apptRepo.save(a);

        // Auto-generate bill from consultation fee
        Billing bill = Billing.builder()
                .patient(a.getPatient())
                .billDate(LocalDate.now())
                .consultationFee(a.getDoctor().getConsultationFee())
                .medicineCost(0.0)
                .testCharges(0.0)
                .bedCharges(0.0)
                .totalAmount(a.getDoctor().getConsultationFee())
                .paymentStatus("Pending")
                .build();
        billRepo.save(bill);

        return a;
    }

    public List<Appointment> getByPatient(Long patientId) {
        return apptRepo.findByPatient_PatientId(patientId);
    }
}