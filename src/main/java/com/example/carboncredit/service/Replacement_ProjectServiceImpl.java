package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddProjectDTO;
import com.example.carboncredit.dto.ProjectDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.model.*;
import com.example.carboncredit.repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.ServletContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class Replacement_ProjectServiceImpl implements Replacement_ProjectService {

    private final ProjectServiceImpl projectServiceImpl;
    private final ReplacementRepository replacementRepository;
    private final ReplacementProjectRepository replacementProjectRepository;
    private ReplacementServiceImpl replacementServiceImpl;
    private ProjectRepository projectRepository;
    private CompanyRepository companyRepository;
    private ReplacementProjectRepository reProjectRepository;
    private EmissionRepository emissionRepository;

    public Replacement_ProjectServiceImpl(ProjectServiceImpl projectServiceImpl, ReplacementRepository replacementRepository, ReplacementProjectRepository replacementProjectRepository, ReplacementServiceImpl replacementServiceImpl, ProjectRepository projectRepository, CompanyRepository companyRepository, ReplacementProjectRepository reProjectRepository, EmissionRepository emissionRepository) {
        this.projectServiceImpl = projectServiceImpl;
        this.replacementRepository = replacementRepository;
        this.replacementProjectRepository = replacementProjectRepository;
        this.replacementServiceImpl = replacementServiceImpl;
        this.projectRepository = projectRepository;
        this.companyRepository = companyRepository;
        this.reProjectRepository = reProjectRepository;
        this.emissionRepository = emissionRepository;
    }

    @Override
    public ReplacementProject addReplacementProject(MultipartFile attachFile, Map<String, String> map) throws Exception {
        try {
            int companyId = Integer.parseInt(map.get("companyId"));
            double totalReduceCarbonFootprint = Double.parseDouble(map.get("totalReduceCarbonFootprint"));
            String replacementProjectStatus = map.get("replacementProjectStatus");
            String rpType = map.get("rpType");
            String certificateNumber = map.get("certificateNumber");
            String certificateCanUseOn = map.get("certificateCanUseOn");
            String endDate = map.get("endDate");
            String startDate = map.get("startDate");
            String location = map.get("location");
            String replacementProjectName = map.get("replacementProjectName");
            byte[] pdfData = attachFile.getBytes();

            Company company = companyRepository.getCompanyByCompanyIdEquals(companyId);
            if (company == null) {
                throw new EntityNotFoundException("Company not found with ID " + companyId);
            }

            ProjectDTO project = new ProjectDTO(
                    replacementProjectName,
                    pdfData,
                    startDate,
                    endDate,
                    location,
                    totalReduceCarbonFootprint,
                    replacementProjectStatus,
                    certificateNumber,
                    certificateCanUseOn,
                    rpType,
                    company
            );

            projectServiceImpl.addProject(project);
            replacementServiceImpl.addReplacementByOneMap(company, startDate, replacementProjectName);

            Project findProject = projectRepository.getProjectByCompanyCompanyIdAndStartDateAndEndDate(companyId, startDate,endDate);
            Replacement findReplacement = replacementRepository.getReplacementByCompanyCompanyIdAndReplacementCreateOnDate(companyId, startDate);
            if (findProject == null || findReplacement == null) {
                throw new EntityNotFoundException("Project or Replacement not found for company " + companyId);
            }

            ReplacementProject replacementProject = new ReplacementProject(totalReduceCarbonFootprint, findProject, findReplacement);
            return reProjectRepository.save(replacementProject);

        } catch (IOException e) {
            throw new Exception("Error processing file: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public ReplacementProject addReplacementProjectByDTO(AddProjectDTO addProjectDTO, String contextPath) throws Exception {
        try {
            // add Project ---> add Replacement ---> find project class ---> find replacement class ---> add Replacement Project ---> save ReplacementProject
            System.out.println(addProjectDTO.getCompanyId());
            Company company = companyRepository.getCompanyByCompanyId(addProjectDTO.getCompanyId());
            System.out.println("Context Path: " + contextPath);

            String fileName = addProjectDTO.getReplacementProjectName() + "_" + System.currentTimeMillis() + ".pdf";

            String filePath = "src/main/resources/uploads/"+ fileName;

            File directory = new File("src/main/resources/uploads");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            Files.write(Paths.get(filePath), addProjectDTO.getAttachFile());
            System.out.println("File saved at: " + filePath);

            Project p = new Project();
            p.setRepalcementProjectName(addProjectDTO.getReplacementProjectName());
            p.setAttachFile(filePath);
            p.setStartDate(addProjectDTO.getStartDate());
            p.setEndDate(addProjectDTO.getEndDate());
            p.setLocation(addProjectDTO.getLocation());
            p.setTotalReduceCarbonFootprint(addProjectDTO.getTotalReduceCarbonFootprint());
            p.setReplacementProjectStatus(addProjectDTO.getReplacementProjectStatus());
            p.setCertificateNumber(addProjectDTO.getCertificateNumber());
            p.setCertificateCanUseOn(addProjectDTO.getCertificateCanUseOn());
            p.setRpType(addProjectDTO.getRpType());
            p.setCompany(company);

            ReplacementProject replacementProject = new ReplacementProject(
                    addProjectDTO.getTotalReduceCarbonFootprint(),
                    projectRepository.save(p),
                    replacementServiceImpl.addReplacementByOneMap(company, addProjectDTO.getStartDate(), addProjectDTO.getReplacementProjectName()));
            return reProjectRepository.save(replacementProject);

        } catch (IOException e) {
            throw new Exception("Error processing file: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public RemainingCertificateDTO remaingCertificateProjectByCetificateId(Map<String, String> map) throws Exception {
        try{
            int projectId = Integer.parseInt(map.get("projectId"));

            ReplacementProject rpP = replacementProjectRepository.getReplacementProjectByProjectProjectId(projectId);
            List<Emission> emissionList = emissionRepository.getEmissionByReplacementReplacementId(rpP.getReplacement().getReplacementId());
            Map<String, String> monthAndYear = new HashMap<>();
            Double totalCarbonCreditUse = 0.0;
            Double remainingCarbonCredit = 0.0;

            for (Emission emission : emissionList) {
                String year = monthAndYear.get(emission.getMonth());
                if (year == null || !year.equals(emission.getYear())) {
                    monthAndYear.put(emission.getMonth(), emission.getYear());
                }
            }


            for (Map.Entry<String, String> entry : monthAndYear.entrySet()) {
                List<Emission> resultEachMonth = emissionList.stream()
                        .filter(i -> i.getMonth().equals(entry.getKey()) && i.getYear().equals(entry.getValue()))
                        .collect(Collectors.toList());
                if (!resultEachMonth.isEmpty()) {
                    totalCarbonCreditUse += resultEachMonth.get(0).getTotalCarbonCreditUse();
                }
            }
            remainingCarbonCredit = rpP.getProject().getTotalReduceCarbonFootprint() - totalCarbonCreditUse;
            RemainingCertificateDTO remaing = new RemainingCertificateDTO(
                    remainingCarbonCredit,
                    rpP.getReplacement().getReplacementName()
            );
            return remaing;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }


}
