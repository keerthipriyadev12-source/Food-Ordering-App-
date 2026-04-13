package com.advjava.springmvcapp.service;

import java.util.List;

public interface ProjService {
 
	 public <T> T   save(T model);
	 public <T> T   update(T model);
	 public <T> T   delete(T model);
	 
	 public <T> T findById(Integer id);
	 public <T> List<T> findAll();
}
