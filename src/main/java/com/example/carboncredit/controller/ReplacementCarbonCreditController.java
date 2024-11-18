package com.example.carboncredit.controller;

import com.example.carboncredit.dto.ReduceEmissionDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.model.Project;
import com.example.carboncredit.model.ReplacementCarbonCredit;
import com.example.carboncredit.service.ReplacementCarbonCreditService;
import com.example.carboncredit.service.ReplacementCarbonCreditServiceImpl;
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
@RequestMapping("/replacementCarbonCreditController")
public class ReplacementCarbonCreditController {

    @Autowired
    private ReplacementCarbonCreditService replacementCarbonCreditService;

    @PostMapping("/displayReduceCarbonCredit")
    public ResponseEntity<ResponseObj> displayReduceCarbonCredit(@RequestBody Map<String, String> map) {
        try {
            ReduceEmissionDTO reduceEmissionDTO = replacementCarbonCreditService.showReduceEmissionDTO(map);
            return new ResponseEntity<>(new ResponseObj(true, "Here your reduce :  ", reduceEmissionDTO), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Reduce Error", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/addCarbonCredit")
    public ResponseEntity<ResponseObj> addCarbonCredit(@RequestBody Map<String, String> map) {
        try {
            ReplacementCarbonCredit replacementCarbonCredit = replacementCarbonCreditService.addReplacementCarbonCredit(map);
            return new ResponseEntity<>(new ResponseObj(true, "Here your reduce :  ", replacementCarbonCredit), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Reduce Error", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
