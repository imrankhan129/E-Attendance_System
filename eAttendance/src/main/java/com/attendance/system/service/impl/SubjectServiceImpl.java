package com.attendance.system.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.attendance.system.dao.CourseDao;
import com.attendance.system.dao.SemesterDao;
import com.attendance.system.dao.SubjectDao;
import com.attendance.system.model.Course;
import com.attendance.system.model.Semester;
import com.attendance.system.model.Subject;
import com.attendance.system.service.SubjectService;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectDao subjectDao;

    @Autowired
    private CourseDao courseDao;

    @Autowired
    private SemesterDao semesterDao;

    /**
     * ✅ Add a new subject (linked to one course + one semester)
     */
    @Override
    public ResponseEntity<String> addSubject(@NonNull String subjectName, Integer courseId, Integer semesterId) {
        try {
            if (subjectName == null || subjectName.trim().isEmpty()) {
                return new ResponseEntity<>("<p class='text-danger'>Subject name cannot be empty!</p>", HttpStatus.BAD_REQUEST);
            }

            Course course = courseDao.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course not found"));

            Semester semester = semesterDao.findById(semesterId)
                    .orElseThrow(() -> new RuntimeException("Semester not found"));

            // ✅ Prevent duplicate subject in the same course + semester
            boolean exists = subjectDao.existsBySubjectNameIgnoreCaseAndCourseAndSemester(subjectName.trim(), course, semester);
            if (exists) {
                return new ResponseEntity<>("<p class='text-danger'>Subject already exists for this course and semester!</p>", HttpStatus.BAD_REQUEST);
            }

            Subject subject = new Subject();
            subject.setSubjectName(subjectName.trim());
            subject.setCourse(course);
            subject.setSemester(semester);

            subjectDao.save(subject);

            return new ResponseEntity<>("<p class='text-success'>Subject added successfully!</p>", HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("<p class='text-danger'>Error: " + e.getMessage() + "</p>", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * ✅ Update an existing subject
     */
    @Override
    public ResponseEntity<String> updateSubject(@NonNull Integer sid, String subjectName) {
        try {
            Subject subject = subjectDao.findById(sid)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));

            if (subjectName == null || subjectName.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("<p class='text-danger'>Subject name cannot be empty!</p>");
            }

            if (!subjectName.trim().equalsIgnoreCase(subject.getSubjectName())) {
                subject.setSubjectName(subjectName.trim());
                subjectDao.save(subject);
                return ResponseEntity.ok("<p class='text-success'>Subject updated successfully!</p>");
            } else {
                return ResponseEntity.badRequest().body("<p class='text-warning'>No changes detected!</p>");
            }

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("<p class='text-danger'>Error: " + e.getMessage() + "</p>");
        }
    }

    /**
     * ✅ Get all subjects
     */
    @Override
    public ResponseEntity<List<Subject>> getAllSubjects() {
        List<Subject> list = subjectDao.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    /**
     * ✅ Get subject by ID
     */
    @Override
    public ResponseEntity<Subject> getSubject(@NonNull Integer sid) {
        return subjectDao.findById(sid)
                .map(subject -> new ResponseEntity<>(subject, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * ✅ Delete subject by ID
     */
    @Override
    public ResponseEntity<Integer> deleteSubject(@NonNull Integer sid) {
        try {
            subjectDao.deleteById(sid);
            return new ResponseEntity<>(sid, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(0, HttpStatus.BAD_REQUEST);
        }
    }
}
