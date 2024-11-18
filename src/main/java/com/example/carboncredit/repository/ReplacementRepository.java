package com.example.carboncredit.repository;

import com.example.carboncredit.model.Admin;
import com.example.carboncredit.model.Replacement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReplacementRepository extends JpaRepository<Replacement, Integer> {

    Replacement getReplacementByReplacementId(int replacementId);
    Replacement getReplacementByCompanyCompanyIdAndReplacementCreateOnDate(int companyId,String replacementCreateOnDate);
    Replacement getReplacementByCompanyCompanyIdAndReplacementCreateOnDateAndReplacementName( int companyId,String replacementCreateOnDate,String replacementName);

}
