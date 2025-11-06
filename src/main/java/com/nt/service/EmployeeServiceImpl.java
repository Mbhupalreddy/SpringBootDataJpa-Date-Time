package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee_Date_Time;
import com.nt.repository.IEmployeeRepository;
@Service
public class EmployeeServiceImpl implements IEmployeeService {
	@Autowired
	private	IEmployeeRepository empRepo;

	@Override
	public String registerEmployees(List<Employee_Date_Time> list) {
		List<Employee_Date_Time> saveemp = empRepo.saveAll(list);
		return list.size()+"Records are saved!!"+saveemp;
	}

	@Override
	public List<Integer> getEmployeeAgesByDesg(String job) {
		List<Integer> employeeAgesByDesg = empRepo.getEmployeeAgesByDesg(job);
		return employeeAgesByDesg;
	}

}
