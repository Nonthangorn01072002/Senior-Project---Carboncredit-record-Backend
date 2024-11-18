package com.example.carboncredit.service;


import com.example.carboncredit.dto.GetProjectToUpdateDTO;
import com.example.carboncredit.dto.ProjectDTO;
import com.example.carboncredit.model.Project;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface ProjectService {
    Project addProject(ProjectDTO projectDTO) throws Exception;
    List<Project> findProjectById(Map<String,String>map) throws Exception;
    Project findProjectByCidAndPid(Map<String,String>map) throws Exception;
    Project updateProject(GetProjectToUpdateDTO getProjectToUpdateDTO) throws Exception;
    Project updateStatusProject(Map<String,String>map)throws Exception;
    List<Project> findbyCidAndStatus(Map<String,String>map) throws Exception;
    Resource loadFileAsResource(Map<String,String>map) throws Exception;
    List<Project> findProjectByCid(Map<String,String>map) throws Exception;
}
