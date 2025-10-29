package com.campusclinic.controller;

import com.campusclinic.model.Doctor;
import com.campusclinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public String viewAllDoctors(Model model) {
        model.addAttribute("listDoctors", doctorService.getAllDoctors());
        return "doctors";
    }

    @GetMapping("/showNewDoctorForm")
    public String showNewDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add_doctor";
    }

    @PostMapping("/saveDoctor")
    public String saveDoctor(@ModelAttribute("doctor") Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        model.addAttribute("doctor", doctor);
        return "edit_doctor";
    }

    @GetMapping("/deleteDoctor/{id}")
    public String deleteDoctor(@PathVariable(value = "id") long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/doctors";
    }
}