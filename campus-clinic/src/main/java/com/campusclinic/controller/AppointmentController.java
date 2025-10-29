package com.campusclinic.controller;

import com.campusclinic.model.Appointment;
import com.campusclinic.model.Doctor;
import com.campusclinic.model.User;
import com.campusclinic.service.AppointmentService;
import com.campusclinic.service.DoctorService;
import com.campusclinic.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public String viewAllAppointments(Model model) {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        model.addAttribute("listAppointments", appointments);
        return "appointments";
    }

    @GetMapping("/showNewAppointmentForm")
    public String showNewAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("listUsers", userService.getAllUsers());
        model.addAttribute("listDoctors", doctorService.getAllDoctors());
        return "add_appointment";
    }

    @PostMapping("/saveAppointment")
    public String saveAppointment(@ModelAttribute("appointment") Appointment appointment,
                                  @RequestParam("userId") Long userId,
                                  @RequestParam("doctorId") Long doctorId) {
        User user = userService.getUserById(userId);
        Doctor doctor = doctorService.getDoctorById(doctorId);

        appointment.setUser(user);
        appointment.setDoctor(doctor);
        appointment.setStatus("Scheduled");

        appointmentService.saveAppointment(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable("id") Long id, Model model) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        model.addAttribute("appointment", appointment);
        model.addAttribute("listUsers", userService.getAllUsers());
        model.addAttribute("listDoctors", doctorService.getAllDoctors());
        return "edit_appointment";
    }

    @PostMapping("/updateAppointment")
    public String updateAppointment(@ModelAttribute("appointment") Appointment appointment,
                                    @RequestParam("userId") Long userId,
                                    @RequestParam("doctorId") Long doctorId) {
        User user = userService.getUserById(userId);
        Doctor doctor = doctorService.getDoctorById(doctorId);

        appointment.setUser(user);
        appointment.setDoctor(doctor);

        appointmentService.saveAppointment(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/deleteAppointment/{id}")
    public String deleteAppointment(@PathVariable("id") Long id) {
        appointmentService.deleteAppointment(id);
        return "redirect:/appointments";
    }

    @PostMapping("/updateStatus/{id}")
    public String updateAppointmentStatus(@PathVariable("id") Long id,
                                          @RequestParam String status) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment != null) {
            appointment.setStatus(status);
            appointmentService.saveAppointment(appointment);
        }
        return "redirect:/appointments";
    }
}