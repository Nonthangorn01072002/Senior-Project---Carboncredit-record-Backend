package com.example.carboncredit.repository;

import com.example.carboncredit.model.Admin;
import com.example.carboncredit.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
    Project getProjectByCompanyCompanyIdAndStartDateAndEndDate(int id,String startdate,String enddate);
    List<Project> getProjectByCompanyCompanyId(int id);
    Project getProjectByCompanyCompanyIdAndProjectId(int cid,int pid);
    List<Project> findByCompanyCompanyIdAndReplacementProjectStatus(int id,String status);
    Project findByProjectId(int id);
}
