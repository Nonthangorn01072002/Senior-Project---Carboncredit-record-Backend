package com.example.carboncredit.controller;

import com.example.carboncredit.dto.AddEmissionRequestDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.model.Emission;
import com.example.carboncredit.model.Replacement;
import com.example.carboncredit.service.ReplacementService;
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
@RequestMapping("/replacement")
public class ReplacementController {

    @Autowired
    private ReplacementService replacementService;

    @PostMapping("/findReplacementByRID")
    public ResponseEntity<ResponseObj> findReplacementByReplacementId(@RequestBody Map<String,String> map){
        try{
            Replacement replacement = replacementService.findReplacementByReplacementId(map);
            return new ResponseEntity<>(new ResponseObj(true,"Request Complete",replacement), HttpStatus.OK);
        }catch (Exception e){
            if(e instanceof NullPointerException){
                return new ResponseEntity<>(new ResponseObj(false,"Emission not found",null),HttpStatus.CONFLICT);
            }
        }
        return new ResponseEntity<>(new ResponseObj(false,"Add Emission fail",null),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
