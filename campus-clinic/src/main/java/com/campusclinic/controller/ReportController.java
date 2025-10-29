package com.campusclinic.controller;

import com.campusclinic.model.Appointment;
import com.campusclinic.service.AppointmentService;
import com.campusclinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/doctorusage")
    public String generateDoctorUsageReport(Model model) {
        List<Appointment> allAppointments = appointmentService.getAllAppointments();

        Map<String, Long> doctorAppointmentCount = allAppointments.stream()
                .collect(Collectors.groupingBy(
                        appointment -> appointment.getDoctor().getName(),
                        Collectors.counting()
                ));

        model.addAttribute("doctorUsage", doctorAppointmentCount);
        return "doctor_usage_report";
    }

    @GetMapping("/patientvisits")
    public String generatePatientVisitsReport(Model model) {
        List<Appointment> allAppointments = appointmentService.getAllAppointments();

        Map<String, Long> patientVisitCount = allAppointments.stream()
                .collect(Collectors.groupingBy(
                        appointment -> appointment.getUser().getName(),
                        Collectors.counting()
                ));

        model.addAttribute("patientVisits", patientVisitCount);
        return "patient_visits_report";
    }
}