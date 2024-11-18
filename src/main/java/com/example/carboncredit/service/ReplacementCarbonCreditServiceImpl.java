package com.example.carboncredit.service;

import com.example.carboncredit.dto.EmissionResultByMonthYearDTO;
import com.example.carboncredit.dto.ReduceEmissionDTO;
import com.example.carboncredit.model.Company;
import com.example.carboncredit.model.Replacement;
import com.example.carboncredit.model.ReplacementCarbonCredit;
import com.example.carboncredit.repository.CompanyRepository;
import com.example.carboncredit.repository.ReplacementCarbonCreditRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ReplacementCarbonCreditServiceImpl implements ReplacementCarbonCreditService{

    private final ReplacementCarbonCreditRepository replacementCarbonCreditRepository;
    private final EmissionServiceImpl emissionServiceImpl;
    private final CompanyRepository companyRepository;
    private final ReplacementServiceImpl replacementServiceImpl;
    private final CompanyServiceImpl companyServiceImpl;

    public ReplacementCarbonCreditServiceImpl(ReplacementCarbonCreditRepository replacementCarbonCreditRepository, EmissionServiceImpl emissionServiceImpl, CompanyRepository companyRepository, ReplacementServiceImpl replacementService, CompanyServiceImpl companyServiceImpl) {
        this.replacementCarbonCreditRepository = replacementCarbonCreditRepository;
        this.emissionServiceImpl = emissionServiceImpl;
        this.companyRepository = companyRepository;
        this.replacementServiceImpl = replacementService;
        this.companyServiceImpl = companyServiceImpl;
    }


    @Override
    public ReplacementCarbonCredit addReplacementCarbonCredit(Map<String,String>map)throws Exception {
        int companyId = Integer.parseInt(map.get("companyId"));
        String currentMonth = map.get("month");
        String currentYear = map.get("year");
        double reduce = Double.parseDouble(map.get("reduce"));
        String lastMonth = map.get("lastMonth");
        String lastYear = map.get("lastYear");
        Company company = companyServiceImpl.updateCompanyAddTotalCarboncreditUseForServiceCall(reduce,companyId);
        Replacement replacement = replacementServiceImpl.addReplacementByCertificate(company,currentMonth+"-"+currentYear,"ได้รับคาร์บอนเครดิต");

        ReplacementCarbonCredit rpc = new ReplacementCarbonCredit(
                currentYear,
                currentMonth,
                lastYear,
                lastMonth,
                reduce,
                "no",
                "no",
                replacement
        );
        return replacementCarbonCreditRepository.save(rpc);

    }

    @Override
    public ReduceEmissionDTO showReduceEmissionDTO(Map<String, String> map) throws Exception {
        try {
            int cmid = Integer.parseInt(map.get("companyId"));
            String currentMonth = map.get("month");
            String currentYear = map.get("year");
            double reduce = 0.0;

            EmissionResultByMonthYearDTO currentEmission = emissionServiceImpl.calulateReduceEmissionByCompanyId(currentMonth, currentYear, cmid);

            int formatIntegerMonth = Integer.parseInt(currentMonth);
            String formatStringMonth;
            String formatStringYear = currentYear;

            if (formatIntegerMonth == 1) {
                int formatIntegerYear = Integer.parseInt(currentYear);
                int lastYear = formatIntegerYear - 1;

                int lastMonth = 12;
                formatStringMonth = String.valueOf(lastMonth);
                formatStringYear = String.valueOf(lastYear);
            } else {
                int lastMonth = formatIntegerMonth - 1;
                formatStringMonth = String.valueOf(lastMonth);
            }

            EmissionResultByMonthYearDTO lastEmission = emissionServiceImpl.calulateReduceEmissionByCompanyId(formatStringMonth, formatStringYear, cmid);

            if (lastEmission.getTotal() == 0.0) {
                reduce = currentEmission.getTotal();
//                return new ReduceEmissionDTO(
//                        currentEmission.getMonth(),
//                        currentEmission.getYear(),
//                        formatStringMonth,
//                        formatStringYear,
//                        0,
//                        "Test Field"
//                );
                return ReduceEmissionDTO
                        .builder()
                        .cm(Integer.parseInt(currentEmission.getMonth()))
                        .cy(Integer.parseInt(currentEmission.getYear()))
                        .lm(Integer.parseInt(formatStringMonth))
                        .ly(Integer.parseInt(formatStringYear))
                        .reducepoint(0)
                        .build();
            }

            reduce = lastEmission.getTotal() - currentEmission.getTotal();
            return ReduceEmissionDTO
                    .builder()
                    .cm(Integer.parseInt(currentEmission.getMonth()))
                    .cy(Integer.parseInt(currentEmission.getYear()))
                    .lm(Integer.parseInt(formatStringMonth))
                    .ly(Integer.parseInt(formatStringYear))
                    .reducepoint(reduce)
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }




}
