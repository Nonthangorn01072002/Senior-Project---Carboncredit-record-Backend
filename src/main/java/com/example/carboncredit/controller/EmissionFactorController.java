package com.example.carboncredit.controller;

import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.exception.EmissionFactorNnotFoundException;
import com.example.carboncredit.model.EmissionFactor;
import com.example.carboncredit.service.EmissionFactorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/emissionFactor")
public class EmissionFactorController {

    @Autowired
    private EmissionFactorService emissionFactorService;

    @PostMapping("/getEmissionFactorListByType")
    public ResponseEntity<ResponseObj> getEmissionFactorByType(@RequestBody Map<String,String> map){
        try{
            List<EmissionFactor> emissionFactorList = emissionFactorService.getEmissionFactorByType(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission Factor list :D ",emissionFactorList), HttpStatus.OK);
        } catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(false,"Emission Factor Not Found ",null),HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/getEmissionFactorList")
    public ResponseEntity<ResponseObj> getEmissionFactor(){
        try{
            List<EmissionFactor> emissionFactorList = emissionFactorService.getAllEmissionFactor();
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission Factor list :D ",emissionFactorList), HttpStatus.OK);
        } catch (Exception e){
            return new ResponseEntity<>(new ResponseObj(false,"Emission Factor Not Found ",null),HttpStatus.NOT_FOUND);
        }
    }
}
