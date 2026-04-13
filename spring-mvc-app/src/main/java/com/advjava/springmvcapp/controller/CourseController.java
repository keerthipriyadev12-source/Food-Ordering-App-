package com.advjava.springmvcapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.advjava.springmvcapp.dto.CourseDto;
import com.advjava.springmvcapp.model.Coursemaster;
import com.advjava.springmvcapp.service.CoursemasterService;



@Controller
@RequestMapping("/course")
public class CourseController {
     
	
	@Autowired
	CoursemasterService courseService;
	
	@GetMapping("/list")
	 public ModelAndView getCourseList() {
		
		List<Coursemaster> courses= courseService.findAll();
		
		ModelAndView mv= new ModelAndView("courseList");
		mv.addObject("courses", courses);
		return mv;
		
	}
	@GetMapping("/addNewCourse")
	public ModelAndView addNewCourse() {
		return new ModelAndView("manageCourses");
	}
	
	@PostMapping("/saveNewCourse")
	public ModelAndView saveNewCourse(CourseDto course) {
		
		course = courseService.save(course);
		ModelAndView mv= null;
		
	  if(course.getId() >0) {
		 mv= new ModelAndView("courseList");
	  }
	  else {
		  mv= new ModelAndView("courseList");
		  mv.addObject("msg","Error in saving course");
		 
	  }
		
            return mv;
		
	}	
	
}

