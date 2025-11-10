package com.attendance.system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.attendance.system.model.Mapping;
import com.attendance.system.model.MappingWrapper;
import com.attendance.system.service.MappingService;

@RestController
@RequestMapping("mapping")
public class MappingController {

    @Autowired
    private MappingService mappingService;

    @RequestMapping
    public ModelAndView manage() {
        return new ModelAndView("mapping")
                .addObject("mappingList", mappingService.getAll().getBody());
    }

    @GetMapping("get")
    public ResponseEntity<MappingWrapper> getMappingsList() {
        return mappingService.getAll();
    }

    /**
     * ✅ Add a new mapping (course + semester + subject + faculty)
     * This ensures that a subject is mapped with only one semester.
     */
    @PostMapping("add")
    public ResponseEntity<String> addMapping(
            @RequestParam("courseId") Integer courseId,
            @RequestParam("semesterId") Integer semesterId,
            @RequestParam("subjectId") Integer subjectId,
            @RequestParam("facultyId") Long facultyId) {

        return mappingService.addMapping(courseId, semesterId, subjectId, facultyId);
    }

    @DeleteMapping("delete/{mid}")
    public ResponseEntity<Integer> deleteMapping(@PathVariable @NonNull Integer mid) {
        return mappingService.deleteMapping(mid);
    }
}
