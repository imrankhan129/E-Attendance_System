package com.attendance.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.attendance.system.model.Subject;
import com.attendance.system.service.SubjectService;
import com.attendance.system.service.CourseService;
import com.attendance.system.service.SemesterService;

@RestController
@RequestMapping("subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private SemesterService semesterService;

    /**
     * Load the Manage Subjects page with all subjects, courses, and semesters
     */
    @RequestMapping
    public ModelAndView subject() {
        return new ModelAndView("subjects")
                .addObject("subjectList", subjectService.getAllSubjects().getBody())
                .addObject("courseList", courseService.getAllCources().getBody())
                .addObject("semesterList", semesterService.getAllSemesters().getBody());
    }

    /**
     * Add a new subject linked to a specific course and semester
     */
    @PostMapping("add")
    public ResponseEntity<String> addSubject(
            @RequestParam("subjectName") String subjectName,
            @RequestParam("courseId") Integer courseId,
            @RequestParam("semesterId") Integer semesterId) {

        return subjectService.addSubject(subjectName, courseId, semesterId);
    }

    /**
     * Get all subjects
     */
    @GetMapping("get")
    public ResponseEntity<List<Subject>> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    /**
     * Get a specific subject by ID
     */
    @GetMapping("get/{sid}")
    public ResponseEntity<Subject> getSubject(@PathVariable @NonNull Integer sid) {
        return subjectService.getSubject(sid);
    }

    /**
     * Update an existing subject name
     */
    @PutMapping("update/{sid}")
    public ResponseEntity<String> updateSubject(
            @PathVariable @NonNull Integer sid,
            @RequestParam("updSubject") String subjectName) {

        return subjectService.updateSubject(sid, subjectName);
    }

    /**
     * Delete a subject by ID
     */
    @DeleteMapping("delete/{sid}")
    public ResponseEntity<Integer> deleteSubject(@PathVariable @NonNull Integer sid) {
        return subjectService.deleteSubject(sid);
    }
}
