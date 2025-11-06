package com.nt.service;

import java.util.List;

import com.nt.entity.Employee_Date_Time;

public interface IEmployeeService {
	public String registerEmployees(List<Employee_Date_Time>list);
	public List<Integer> getEmployeeAgesByDesg(String job);

}
