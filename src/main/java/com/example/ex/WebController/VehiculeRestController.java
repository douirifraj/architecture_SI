package com.example.ex.WebController;
import com.example.ex.Domain.Vehicule;
import com.example.ex.Services.IVehiculeServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("vehicule")
@RequiredArgsConstructor
public class VehiculeRestController {
    private final IVehiculeServices iVehiculeServices;
    @PostMapping("add")
    Vehicule create(@RequestBody Vehicule vehicule){
        return iVehiculeServices.add(vehicule);
    }


}
