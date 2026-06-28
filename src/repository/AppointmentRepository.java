package com.hospital.hms.repository;

import com.hospital.hms.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatient_PatientId(Long patientId);

    List<Appointment> findByDoctor_DoctorId(Long doctorId);

    List<Appointment> findByStatus(String status);

    // Lab Query 4: Appointments per department this month
    @Query(value = """
        SELECT d.dept_name, COUNT(a.appt_id) AS total_appts
        FROM appointment a
        JOIN doctor doc ON a.doctor_id = doc.doctor_id
        JOIN department d ON doc.dept_id = d.dept_id
        WHERE EXTRACT(MONTH FROM a.appt_date) = EXTRACT(MONTH FROM CURRENT_DATE)
        GROUP BY d.dept_name
        ORDER BY total_appts DESC
        """, nativeQuery = true)
    List<Object[]> getAppointmentsPerDepartmentThisMonth();
}