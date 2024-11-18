package com.example.carboncredit.controller;

import com.example.carboncredit.dto.AddProjectDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.model.Replacement;
import com.example.carboncredit.model.ReplacementProject;
import com.example.carboncredit.service.Replacement_ProjectService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/replacementProject")
public class ReplacementProjectController {

    @Autowired
    private Replacement_ProjectService replacementProjectService;

    @PostMapping("/addSuuuuuperProject")
    public ResponseEntity<ResponseObj> addProject(
            @RequestParam("attachFile") MultipartFile attachFile,
            @RequestParam Map<String, String> map) {
        try {

            ReplacementProject replacementProject = replacementProjectService.addReplacementProject(attachFile, map);

            return new ResponseEntity<>(new ResponseObj(true, "Request Complete", replacementProject), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Add Project failed: " + e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/addProject")
    public ResponseEntity<ResponseObj> addProjectDTO(@RequestBody AddProjectDTO addProjectDTO, HttpServletRequest request) {
        try {
            ReplacementProject replacementProject = replacementProjectService.addReplacementProjectByDTO(addProjectDTO,request.getServletPath());
            return new ResponseEntity<>(new ResponseObj(true, "Request Complete ", replacementProject), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Add Project failed: " + e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/remainProject")
    public ResponseEntity<ResponseObj> remainProject(@RequestBody Map<String, String> map) {
        try {
            RemainingCertificateDTO remainingCertificateDTO = replacementProjectService.remaingCertificateProjectByCetificateId(map);
            return new ResponseEntity<>(new ResponseObj(true, "Request Complete ", remainingCertificateDTO), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Add Project failed: " + e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
