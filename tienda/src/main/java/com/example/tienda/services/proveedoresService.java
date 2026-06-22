package com.example.tienda.services;

import com.example.tienda.models.provedoresModel;
import com.example.tienda.repositories.IUproveedores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class proveedoresService {
    @Autowired
     IUproveedores IUproveedores;

    //Create or update
    public void saveOrUpdate(provedoresModel proveedoresModel){
        IUproveedores.save(proveedoresModel);
    }
    //read
    public List<provedoresModel> getProveedores(){
        return IUproveedores.findAll();
    }

    //read by id
    public Optional<provedoresModel> getProveedor(Long id){
        return IUproveedores.findById(id);

    }

    //delete by id
    public void deleteProveedor(Long id){
        IUproveedores.deleteById(id);
    }

}
