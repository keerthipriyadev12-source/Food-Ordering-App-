package com.advjava.springmvcapp.model;

import java.io.Serializable;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Component
@Entity
@Table(name="coursemaster2")
public class Coursemaster implements Serializable {

	private static final long serialVersionUID = 1L;
       
	
	 private Integer id;
	
	 private String coursename;
	 private String description;
	 private Integer duration;
	 private String mainmodules;
	 
	 @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 public Integer getId() {
		return id;
	}
	 
	 public void setId(Integer id) {
		 this.id = id;
	 }
	 public String getCoursename() {
		 return coursename;
	 }
	 public void setCoursename(String coursename) {
		 this.coursename = coursename;
	 }
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 public Integer getDuration() {
		 return duration;
	 }
	 public void setDuration(Integer duration) {
		 this.duration = duration;
	 }
	 public String getMainmodules() {
		 return mainmodules;
	 }
	 public void setMainmodules(String mainmodules) {
		 this.mainmodules = mainmodules;
	 }
	
}
