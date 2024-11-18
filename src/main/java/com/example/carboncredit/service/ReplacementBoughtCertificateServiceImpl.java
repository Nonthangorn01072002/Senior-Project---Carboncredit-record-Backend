package com.example.carboncredit.service;

import com.example.carboncredit.dto.AddReplacementCertificateDTO;
import com.example.carboncredit.dto.RemainingCertificateDTO;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Emission;
import com.example.carboncredit.model.Replacement;
import com.example.carboncredit.model.ReplacementBoughtCertificate;
import com.example.carboncredit.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReplacementBoughtCertificateServiceImpl implements ReplacementBoughtCertificateService {


    private final EmissionRepository emissionRepository;
    private ReplacementServiceImpl replacementServiceImpl;
    private ProjectRepository projectRepository;
    private CompanyRepository companyRepository;
    private ReplacementProjectRepository reProjectRepository;
    private ReplacementBoughtCertificateRepository replacementBoughtCertificateRepository;

    public ReplacementBoughtCertificateServiceImpl(EmissionRepository emissionRepository, ReplacementServiceImpl replacementServiceImpl, ProjectRepository projectRepository, CompanyRepository companyRepository, ReplacementProjectRepository reProjectRepository, ReplacementBoughtCertificateRepository replacementBoughtCertificateRepository) {
        this.emissionRepository = emissionRepository;
        this.replacementServiceImpl = replacementServiceImpl;
        this.projectRepository = projectRepository;
        this.companyRepository = companyRepository;
        this.reProjectRepository = reProjectRepository;
        this.replacementBoughtCertificateRepository = replacementBoughtCertificateRepository;
    }

    @Override
    @Transactional
    public ReplacementBoughtCertificate addReplacementCertificate(AddReplacementCertificateDTO addReplacementCertificateDTO) throws Exception {
        try{
            ReplacementBoughtCertificate certificate = new ReplacementBoughtCertificate();
            Company company = companyRepository.getCompanyByCompanyId(addReplacementCertificateDTO.getCompanyId());

            certificate.setReplacement(replacementServiceImpl.addReplacementByCertificate(company,addReplacementCertificateDTO.getCreateOnDate(),addReplacementCertificateDTO.getName()));

            String fileName = addReplacementCertificateDTO.getName() + "_" + System.currentTimeMillis() + ".jpg";

            String filePath = "src/main/resources/uploads/"+ fileName;

            File directory = new File("src/main/resources/uploads");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            Files.write(Paths.get(filePath), addReplacementCertificateDTO.getCertificateImage());
            System.out.println("File saved at: " + filePath);


            certificate.setCarboonCreditTotal(addReplacementCertificateDTO.getCarbonCreditTotal());
            certificate.setCertificategetDate(addReplacementCertificateDTO.getCertificategetDate());
            certificate.setCertificateImage(filePath.toString());
            certificate.setRBCType("n");

            return replacementBoughtCertificateRepository.save(certificate);
        }catch(Exception e ){
            e.printStackTrace();
            return null;
        }

    }

    @Override
    public List<ReplacementBoughtCertificate> findReplacementByCid(Map<String, String> map) throws Exception{
        try{
            int cid = Integer.parseInt(map.get("companyId"));
            List<ReplacementBoughtCertificate> reBC = replacementBoughtCertificateRepository.findByReplacementCompanyCompanyId(cid);
            return reBC;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public RemainingCertificateDTO remaingCertificateByCetificateId(Map<String, String> map) throws Exception {
        try{
            int certificateId = Integer.parseInt(map.get("replacementBoughtCertificateId"));

            ReplacementBoughtCertificate rpBC = replacementBoughtCertificateRepository.getReplacementBoughtCertificateBycertificateId(certificateId);
            List<Emission> emissionList = emissionRepository.getEmissionByReplacementReplacementId(rpBC.getReplacement().getReplacementId());
            Map<String, String> monthAndYear = new HashMap<>();
            Double totalCarbonCreditUse = 0.0;
            Double remainingCarbonCredit = 0.0;
            // สร้างแผนที่ monthAndYear ที่มีการแมปเดือนกับปี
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
            remainingCarbonCredit = rpBC.getCarboonCreditTotal() - totalCarbonCreditUse;
            RemainingCertificateDTO remaing = new RemainingCertificateDTO(
                    remainingCarbonCredit,
                    rpBC.getReplacement().getReplacementName()
            );
            return remaing;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
