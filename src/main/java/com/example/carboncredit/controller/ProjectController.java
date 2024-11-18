package com.example.carboncredit.controller;

import com.example.carboncredit.dto.GetProjectToUpdateDTO;
import com.example.carboncredit.dto.ResponseObj;
import com.example.carboncredit.model.Project;
import com.example.carboncredit.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping("/listProjectByCompanyId")
    public ResponseEntity<ResponseObj> getListCompany(@RequestBody Map<String, String> map) {
        try {
            List<Project> project = projectService.findProjectById(map);
            return new ResponseEntity<>(new ResponseObj(true, "Get list project :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Get list project fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/getProjectDetail")
    public ResponseEntity<ResponseObj> getProjectDetailByCidAndPid(@RequestBody Map<String, String> map) {
        try {
            Project project = projectService.findProjectByCidAndPid(map);
            return new ResponseEntity<>(new ResponseObj(true, "Get project :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Get project detail fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/updateProject")
    public ResponseEntity<ResponseObj> updateProject(@RequestBody GetProjectToUpdateDTO getProjectToUpdateDTO) {
        try {
            Project project = projectService.updateProject(getProjectToUpdateDTO);
            return new ResponseEntity<>(new ResponseObj(true, "Update project complete :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Update project fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/updateStatusProject")
    public ResponseEntity<ResponseObj> updateStatusProject(@RequestBody Map<String, String> map) {
        try {
            Project project = projectService.updateStatusProject(map);
            return new ResponseEntity<>(new ResponseObj(true, "Update Status project complete :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Update Status project fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/findProjectByCidandStatus")
    public ResponseEntity<ResponseObj> findProjectByCidandStatus(@RequestBody Map<String, String> map) {
        try {
            List<Project> project = projectService.findbyCidAndStatus(map);
            return new ResponseEntity<>(new ResponseObj(true, "Find project complete :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Find project fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/downloadfile")
    public ResponseEntity<Resource> downloadFile(@RequestBody Map<String, String> map) {
        try {
            // เรียกใช้ service เพื่อนำเข้า Resource จาก projectId ที่ระบุใน map
            Resource resource = projectService.loadFileAsResource(map);

            // ตรวจสอบว่ามี resource หรือไม่
            if (resource.exists() && resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build(); // ถ้าไม่พบไฟล์
            }
        } catch (Exception e) {
            e.printStackTrace(); // แสดง stack trace
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null); // ใช้ Internal Server Error
        }
    }


    @PostMapping("/findProjectByCid")
    public ResponseEntity<ResponseObj> findProjectByCid(@RequestBody Map<String, String> map) {
        try {
            List<Project> project = projectService.findProjectByCid(map);
            return new ResponseEntity<>(new ResponseObj(true, "Find project complete :) ", project), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ResponseObj(false, "Find project fail :< ", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
