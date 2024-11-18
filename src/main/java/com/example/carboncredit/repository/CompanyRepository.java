package com.example.carboncredit.repository;


import com.example.carboncredit.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Integer> {
    Company getCompanyByCompanyNameEquals (String companyName);
    Company getCompanyByUsernameEquals (String username);
    List<Company> getCompanyByCompanyActiveStatusEquals(String companyActiveStatus);
    Company getCompanyByCompanyIdEquals(int companyId);
    Company getCompanyByCompanyId(int companyId);

}
