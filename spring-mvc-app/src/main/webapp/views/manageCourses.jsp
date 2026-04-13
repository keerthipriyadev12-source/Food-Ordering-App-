<%@page import="com.advjava.springmvcapp.model.Coursemaster"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Courses</title>
</head>
<body>
       <h1>Add or Edit Courses</h1>
       
                  <%!
                     String id="";
                     String coursename="";
                     String description="";
                     String duration="";
                     String mainmodules="";
                     String action = "saveNewCourse";
                  %>
                  <%
                    Coursemaster course =(Coursemaster) request.getAttribute("course");
                    if(course !=null){
                    	id= course.getId().toString();
                    	coursename= course.getCoursename();
                    	description = course.getDescription();
                    	duration = course.getDuration().toString();
                    	mainmodules= course.getMainmodules();
                    	action="updateCourse";
                    }
                  %>
                  
                  <h3>Add or Edit Courses</h3>
                  <form action='<%= action %>' method="post">
                     <input type ="hidden" name="id" value='<%= id %>' /> <br/>
                       CourseName : <input type ="text" name="coursename"/> <br/>
                      Description : <input type ="text" name="description"/> <br/>
                       Duration   : <input type ="text" name="duration"/> <br/>
                       Main Modules : <input type ="text" name="mainmodules"/> <br/>
                       <input type ="submit" value="Save/Update" /> 
                  </form>
            
       
        
</body>
</html>