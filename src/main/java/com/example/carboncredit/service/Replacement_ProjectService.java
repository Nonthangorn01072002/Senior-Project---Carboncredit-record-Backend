package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddProjectDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.model.ReplacementProject;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface Replacement_ProjectService {
    ReplacementProject addReplacementProject(MultipartFile attachFile, Map<String, String> map) throws Exception;
    ReplacementProject addReplacementProjectByDTO(AddProjectDTO addProjectDTO, String contextPath) throws Exception;
    RemainingCertificateDTO remaingCertificateProjectByCetificateId(Map<String,String>map) throws Exception;
}
