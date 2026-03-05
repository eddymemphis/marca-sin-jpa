package com.demo.marcamanagement.controller;

import com.demo.marcamanagement.model.Marca;
import com.demo.marcamanagement.service.MarcaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    @Autowired
    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    // List all products
    @GetMapping
    public String listMarcas(Model model) {
        model.addAttribute("marcas", marcaService.getAllMarcas());
        return "marcas/list";
    }

    // Show form to create a new product
    @GetMapping("/new")
    public String showNewMarcaForm(Model model) {
        model.addAttribute("marca", new Marca());
        return "marcas/form";
    }

    // Save a new product
    @PostMapping
    public String saveMarca(@ModelAttribute Marca marca, RedirectAttributes redirectAttributes) {
        marcaService.saveMarca(marca);
        redirectAttributes.addFlashAttribute("message", "Marca guardada con éxito");
        return "redirect:/marcas";
    }

    // Show form to edit a product
    @GetMapping("/edit/{id}")
    public String showEditMarcaForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Marca> optionalMarca = marcaService.getMarcaById(id);

        if (optionalMarca.isPresent()) {
            model.addAttribute("marca", optionalMarca.get());
            return "marcas/form";
        } else {
            redirectAttributes.addFlashAttribute("error", "Marca no encontrada");
            return "redirect:/marcas";
        }
    }

    // Update a product
    @PostMapping("/update")
    public String updateMarca(@ModelAttribute Marca marca, RedirectAttributes redirectAttributes) {
        boolean updated = marcaService.updateMarca(marca);

        if (updated) {
            redirectAttributes.addFlashAttribute("message", "Marca actualizada con éxito");
        } else {
            redirectAttributes.addFlashAttribute("error", "Error al actualizar la Marca");
        }

        return "redirect:/marcas";
    }

    // View a product
    @GetMapping("/view/{id}")
    public String viewMarca(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Marca> optionalMarca = marcaService.getMarcaById(id);

        if (optionalMarca.isPresent()) {
            model.addAttribute("marca", optionalMarca.get());
            return "marcas/view";
        } else {
            redirectAttributes.addFlashAttribute("error", "Marca no encontrada");
            return "redirect:/marcas";
        }
    }

    // Delete a product
    @GetMapping("/delete/{id}")
    public String deleteMarca(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = marcaService.deleteMarca(id);

        if (deleted) {
            redirectAttributes.addFlashAttribute("message", "Marca eliminado con éxito");
        } else {
            redirectAttributes.addFlashAttribute("error", "Error al eliminar la Marca");
        }

        return "redirect:/marcas";
    }
}