package com.example.carboncredit.repository;

import com.example.carboncredit.model.ReplacementBoughtCertificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReplacementBoughtCertificateRepository extends JpaRepository<ReplacementBoughtCertificate, Integer> {
    List<ReplacementBoughtCertificate> findByReplacementCompanyCompanyId(Integer id);
    ReplacementBoughtCertificate getReplacementBoughtCertificateBycertificateId(Integer id);
}
