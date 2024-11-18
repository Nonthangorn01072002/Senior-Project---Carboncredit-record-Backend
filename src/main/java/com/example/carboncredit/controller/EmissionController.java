package com.example.carboncredit.controller;

import com.example.carboncredit.dto.*;
import com.example.carboncredit.model.Emission;
import com.example.carboncredit.service.EmissionService;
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
@RequestMapping("/emission")
public class EmissionController {

    @Autowired
    private EmissionService emissionService;

    @PostMapping("/getListEmissionByCompanyId")
    public ResponseEntity<ResponseObj> getListEmission(@RequestBody Map<String,String>map){
        try{
            List<Emission> emissionList = emissionService.getEmissionByCompanyID(map);

            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emissionList), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/addEmission")
    public ResponseEntity<ResponseObj> addEmission(@RequestBody List<AddEmissionRequestDTO> emissionRequestDTO){
        try{
            List<Emission> emissionList = emissionService.addEmission((List<AddEmissionRequestDTO>) emissionRequestDTO);
            return new ResponseEntity<>(new ResponseObj(true,"Add Emission Completed",emissionList),HttpStatus.OK);
        }catch (Exception e){
            if(e instanceof NullPointerException){
                return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.CONFLICT);
            }
        }
        return new ResponseEntity<>(new ResponseObj(false,"Add Emission fail",null),HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PostMapping("/summaryEmission")
    public ResponseEntity<ResponseObj> summaryEmission(@RequestBody Map<String,String>map){
        try{
            List<EmissionResultDTO> emission = (List<EmissionResultDTO>) emissionService.getEmissionResultByCompanyId(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/findEmissionbyCmidYearMonth")
    public ResponseEntity<ResponseObj> searchEmissionbyCmidYearMonth(@RequestBody Map<String,String>map){
        try{
            List<Emission> emission = (List<Emission>) emissionService.findListEmissionByYearMonthCompanyId(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/updateEmission")
    public ResponseEntity<ResponseObj> updateEmission(@RequestBody List<UpdateEmissionRequestDTO> updateEmissionRequestDTOS){
        try{
            List<Emission> emissionList = emissionService.updateEmission((List<UpdateEmissionRequestDTO>) updateEmissionRequestDTOS);
            return new ResponseEntity<>(new ResponseObj(true,"Add Emission Completed",emissionList),HttpStatus.OK);
        }catch (Exception e){
            if(e instanceof NullPointerException){
                return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.CONFLICT);
            }
        }
        return new ResponseEntity<>(new ResponseObj(false,"Add Emission fail",null),HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PostMapping("/companyRanking")
    public ResponseEntity<ResponseObj> searchEmissionbyYearMonth(@RequestBody Map<String,String>map){
        try{
            List<EmissionResultByMonthYearDTO> emission = (List<EmissionResultByMonthYearDTO>) emissionService.getEmissionResultByYearMonth(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/firstEmission")
    public ResponseEntity<ResponseObj> getfirstEmission(@RequestBody Map<String,String>map){
        try{
            Emission emission = emissionService.getFirstEmissionByCIDmonthYear(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/updateReplacementByEmission")
    public ResponseEntity<ResponseObj> updateReplacementByEmission(@RequestBody Map<String,String>map){
        try{
            List<Emission> emission = emissionService.updateReplacementForEmission(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/summaryEmissionPerYear")
    public ResponseEntity<ResponseObj> summaryEmissionPerYear(@RequestBody Map<String,String>map){
        try{
            List<EmissionResultDTO> emission = (List<EmissionResultDTO>) emissionService.summaryPerYear(map);
            return new ResponseEntity<>(new ResponseObj(true,"Here you Emission list :D",emission), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
