package uz.pdp.warehouse.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.warehouse.model.Warehouse;
import uz.pdp.warehouse.service.WarehouseService;

import java.util.List;

@Controller

@RequestMapping({"/home", "/"})
@RequiredArgsConstructor
public class HomeController {

    private final WarehouseService warehouseService;

    @GetMapping
    public ModelAndView index() {
        List<Warehouse> warehouses = warehouseService.getAll();

        ModelAndView modelAndView = new ModelAndView("index");
        modelAndView.addObject("warehouses", warehouses);
        return modelAndView;
    }
}
