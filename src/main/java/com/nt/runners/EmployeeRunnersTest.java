package com.nt.runners;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Employee_Date_Time;
import com.nt.service.IEmployeeService;
@Component
public class EmployeeRunnersTest  implements CommandLineRunner{
	@Autowired
	private IEmployeeService empService;
	@Override
	public void run(String... args) throws Exception {
		
		/*Employee_Date_Time edt1=new Employee_Date_Time();
		edt1.setEname("latha");
		edt1.setDesg("clerk"
				+ "");
		edt1.setDob(LocalDateTime.of(2001, 10, 20, 12, 30));		
		edt1.setDoj(LocalDate.of(1990, 06, 20));
		edt1.setToj(LocalTime.of(15, 30));
		Employee_Date_Time edt2=new Employee_Date_Time("mahender", "manger", LocalDateTime.of(1980, 12, 19, 1, 30), LocalTime.of(17, 30), LocalDate.of(1970, 12, 25));
		String registerEmployees = empService.registerEmployees(Arrays.asList(edt1,edt2));
		System.out.println(registerEmployees);*/
		
		//********************************************************************************************//
		
		System.out.println(empService.getEmployeeAgesByDesg("manger"));
	
	}

}
