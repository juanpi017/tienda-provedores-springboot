package com.example.tienda.controllers;


import com.example.tienda.models.provedoresModel;
import com.example.tienda.services.proveedoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping(path = "api/proveedores")
public class proveedoresController {

    @Autowired
    private proveedoresService proveedoresService;

    //crate or update
    @PostMapping
    public void saveupdate(@RequestBody provedoresModel proveedoresModel) {
        proveedoresService.saveOrUpdate(proveedoresModel);
    }

    //read
    @GetMapping
    public List<provedoresModel> getAllProveedores (){
        return proveedoresService.getProveedores();
    }

    //read By id
    @GetMapping("/{proveedorId}")
    public Optional<provedoresModel> getProveedorById(@PathVariable("proveedorId") Long proveedorId) {
        return proveedoresService.getProveedor(proveedorId);
    }

    //delete By id
    @DeleteMapping("/{proveedorId}")
    public void deleteproveedor(@PathVariable("proveedorId") Long proveedorId){
        proveedoresService.deleteProveedor(proveedorId);
    }

}
