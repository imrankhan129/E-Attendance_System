package com.attendance.system.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.attendance.system.model.Subject;
import com.attendance.system.model.Course;
import com.attendance.system.model.Semester;

@Repository
public interface SubjectDao extends JpaRepository<Subject, Integer> {

    // ✅ Check for duplicates (same name + same course + same semester)
    boolean existsBySubjectNameIgnoreCaseAndCourseAndSemester(
        String subjectName, Course course, Semester semester
    );
}
