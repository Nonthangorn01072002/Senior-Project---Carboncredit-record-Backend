package com.example.carboncredit.service;

import com.example.carboncredit.dto.GetProjectToUpdateDTO;
import com.example.carboncredit.dto.ProjectDTO;
import com.example.carboncredit.model.Project;
import com.example.carboncredit.repository.CompanyRepository;
import com.example.carboncredit.repository.ProjectRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import com.example.carboncredit.model.Project;
import com.example.carboncredit.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService{

    private final CompanyRepository companyRepository;
    private final ProjectRepository projectRepository;
    private final ReplacementServiceImpl replacementServiceImpl;

    public ProjectServiceImpl(CompanyRepository companyRepository, ProjectRepository projectRepository, ReplacementServiceImpl replacementServiceImpl) {
        this.companyRepository = companyRepository;
        this.projectRepository = projectRepository;
        this.replacementServiceImpl = replacementServiceImpl;
    }


    @Override
    public Project addProject(ProjectDTO projectDTO) throws IOException {
        Project project = new Project();
        try{

            if (projectDTO.getAttachFile() != null) {
                String fileName = projectDTO.getRepalcementProjectName() + "_" + System.currentTimeMillis() + ".pdf";
                String filePath = "uploads" + File.separator + fileName;

                File directory = new File("uploads");
                if (!directory.exists()) {
                    directory.mkdirs();
                }
                Files.write(Paths.get(filePath), projectDTO.getAttachFile());
                project.setAttachFile(filePath);
            }
            project.setRepalcementProjectName(projectDTO.getRepalcementProjectName());
            project.setStartDate(projectDTO.getStartDate());
            project.setEndDate(projectDTO.getEndDate());
            project.setLocation(projectDTO.getLocation());
            project.setTotalReduceCarbonFootprint(projectDTO.getTotalReduceCarbonFootprint());
            project.setReplacementProjectStatus(projectDTO.getReplacementProjectStatus());
            project.setCertificateNumber(projectDTO.getCertificateNumber());
            project.setCertificateCanUseOn(projectDTO.getCertificateCanUseOn());
            project.setRpType(projectDTO.getRpType());
            project.setCompany(projectDTO.getCompany());
            return projectRepository.save(project);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Project> findProjectById(Map<String, String> map) throws IOException {
        try{
            int id = Integer.parseInt(map.get("companyId"));
            return projectRepository.getProjectByCompanyCompanyId(id);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Project findProjectByCidAndPid(Map<String,String>map) throws Exception {
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            int pid = Integer.parseInt(map.get("projectId"));
            return projectRepository.getProjectByCompanyCompanyIdAndProjectId(cid,pid);
        }catch ( Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Project updateProject(GetProjectToUpdateDTO getProjectToUpdateDTO) throws Exception {
        try {
            Project p = projectRepository.getProjectByCompanyCompanyIdAndProjectId(
                    getProjectToUpdateDTO.getCompanyId(), getProjectToUpdateDTO.getProjectId());

            p.setRepalcementProjectName(getProjectToUpdateDTO.getRepalcementProjectName());
            p.setEndDate(getProjectToUpdateDTO.getEndDate());
            p.setLocation(getProjectToUpdateDTO.getLocation());
            p.setTotalReduceCarbonFootprint(getProjectToUpdateDTO.getTotalReduceCarbonFootprint());
            p.setReplacementProjectStatus(getProjectToUpdateDTO.getReplacementProjectStatus());
            p.setCertificateNumber(getProjectToUpdateDTO.getCertificateNumber());
            p.setRpType(getProjectToUpdateDTO.getRpType());


            if (getProjectToUpdateDTO.getAttachFile() != null) {
                // กำหนดชื่อไฟล์และ path สำหรับบันทึกไฟล์ใหม่
                String fileName = getProjectToUpdateDTO.getRepalcementProjectName() + "_" + System.currentTimeMillis() + ".pdf";
                String filePath = "uploads" + File.separator + fileName;

                // สร้างโฟลเดอร์ถ้ายังไม่มี
                File directory = new File("uploads");
                if (!directory.exists()) {
                    directory.mkdirs();
                }
                Files.write(Paths.get(filePath), getProjectToUpdateDTO.getAttachFile());
                p.setAttachFile(filePath);
            }

            // บันทึกการเปลี่ยนแปลงของ Project
            return projectRepository.save(p);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    @Override
    public Project updateStatusProject(Map<String, String> map) throws Exception {
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            int pid = Integer.parseInt(map.get("projectId"));
            String status = map.get("status");
            Project p = projectRepository.getProjectByCompanyCompanyIdAndProjectId(cid,pid);
            p.setReplacementProjectStatus(status);
            return projectRepository.save(p);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Project> findbyCidAndStatus(Map<String, String> map) throws Exception {
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            String status = map.get("status");
            return projectRepository.findByCompanyCompanyIdAndReplacementProjectStatus(cid,status);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Resource loadFileAsResource(Map<String,String>map) throws Exception {
        Project project = projectRepository.findByProjectId(Integer.parseInt(map.get("projectId")));

        if (project != null && project.getAttachFile() != null) {
            Path filePath = Paths.get(project.getAttachFile()).toAbsolutePath().normalize();

            try {
                Resource resource = new UrlResource(filePath.toUri());
                if (resource.exists() && resource.isReadable()) {
                    return resource;
                } else {
                    throw new Exception("File not found or not readable: " + project.getAttachFile());
                }
            } catch (MalformedURLException e) {
                throw new Exception("Error occurred while converting path to URL", e);
            }

        } else {
            throw new Exception("Project not found with ID " + map.get("projectId"));
        }
    }

    @Override
    public List<Project> findProjectByCid(Map<String, String> map) throws Exception {
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            return projectRepository.getProjectByCompanyCompanyId(cid);
        }catch ( Exception e){
            e.printStackTrace();
            return null;
        }
    }


}
