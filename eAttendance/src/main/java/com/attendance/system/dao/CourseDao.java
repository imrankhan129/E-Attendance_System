package com.attendance.system.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.attendance.system.model.Course;

@Repository
public interface CourseDao extends JpaRepository<Course, Integer> {
	boolean existsByCourseNameIgnoreCase(String courseName);

}
