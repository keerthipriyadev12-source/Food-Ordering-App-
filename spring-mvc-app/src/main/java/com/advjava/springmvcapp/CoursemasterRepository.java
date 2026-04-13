package com.advjava.springmvcapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.advjava.springmvcapp.model.Coursemaster;
@Repository
public interface CoursemasterRepository extends JpaRepository<Coursemaster, Integer> {

}
