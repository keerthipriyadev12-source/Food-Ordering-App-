package com.advjava.springmvcapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.advjava.springmvcapp.CoursemasterRepository;
import com.advjava.springmvcapp.dto.CourseDto;
import com.advjava.springmvcapp.model.Coursemaster;

@Service
public class CoursemasterService implements ProjService{
    
	@Autowired
	CoursemasterRepository repo;
	
	@SuppressWarnings("unchecked")
	@Override
	public <T> T save(T dto) {
		
		CourseDto courseDto = (CourseDto)dto;
		
		Coursemaster course = new Coursemaster();
		course.setCoursename(courseDto.getCoursename());
		course.setDescription(courseDto.getDescription());
		course.setDuration(courseDto.getDuration());
		course.setMainmodules(courseDto.getMainmodules());
		
		course= repo.save(course);
		if(course.getId() >0) {
			courseDto.setId(course.getId());
		}
		return (T) courseDto;
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> T update(T model) {
		Coursemaster course =(Coursemaster) model;
		if(course.getId()== null || course.getId() ==0)
		return (T) model;
		
			  return(T) repo.save(course);
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> T delete(T model) {
		Coursemaster course =(Coursemaster) model;
		if(course.getId()== null || course.getId() ==0)
		return (T) model;
		
         return(T) repo.save(course);
		
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> T findById(Integer id) {
       return(T) repo.findById(id);
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> List<T> findAll() {
		List<Coursemaster> courses= repo.findAll();
		return (List<T>) courses;
	}

}
