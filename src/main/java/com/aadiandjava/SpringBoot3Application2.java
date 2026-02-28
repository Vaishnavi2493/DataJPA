package com.aadiandjava;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import com.aadiandjava.entity.Employee;
import com.aadiandjava.repository.EmployeeRepository;

@SpringBootApplication
public class SpringBoot3Application2 implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringBoot3Application2.class, args);
		
	}
	
	@Autowired
	EmployeeRepository employeerepository;

	@Override
	public void run(String... args) throws Exception 
	{
		

		Employee emp1  = new Employee(1,"Vishal","Pune",40000.0,"Male","Tester");
		Employee emp2  = new Employee(2,"Amit","Mumbai",45000.0,"Male","Developer");
		Employee emp3  = new Employee(3,"Sneha","Nagpur",42000.0,"Female","HR");
		Employee emp4  = new Employee(4,"Rohit","Nashik",38000.0,"Male","Support");
		Employee emp5  = new Employee(5,"Pooja","Satara",39000.0,"Female","QA");
		Employee emp6  = new Employee(6,"Kiran","Kolhapur",41000.0,"Male","Admin");
		Employee emp7  = new Employee(7,"Neha","Pune",47000.0,"Female","Developer");
		Employee emp8  = new Employee(8,"Rahul","Mumbai",50000.0,"Male","Manager");
		Employee emp9  = new Employee(9,"Priya","Aurangabad",36000.0,"Female","Tester");
		Employee emp10 = new Employee(10,"Sagar","Solapur",43000.0,"Male","Support");

		Employee emp11 = new Employee(11,"Anita","Pune",44000.0,"Female","HR");
		Employee emp12 = new Employee(12,"Mahesh","Mumbai",48000.0,"Male","Developer");
		Employee emp13 = new Employee(13,"Komal","Nagpur",37000.0,"Female","QA");
		Employee emp14 = new Employee(14,"Nikhil","Nashik",52000.0,"Male","Manager");
		Employee emp15 = new Employee(15,"Rutuja","Satara",35000.0,"Female","Tester");
		Employee emp16 = new Employee(16,"Tejas","Kolhapur",46000.0,"Male","Admin");
		Employee emp17 = new Employee(17,"Vaibhav","Pune",49000.0,"Male","Developer");
		Employee emp18 = new Employee(18,"Shweta","Mumbai",41000.0,"Female","Support");
		Employee emp19 = new Employee(19,"Gaurav","Nagpur",53000.0,"Male","Manager");
		Employee emp20 = new Employee(20,"Minal","Solapur",34000.0,"Female","QA");

		Employee emp21 = new Employee(21,"Akash","Pune",55000.0,"Male","Developer");
		Employee emp22 = new Employee(22,"Tanvi","Mumbai",36000.0,"Female","Tester");
		Employee emp23 = new Employee(23,"Ramesh","Nagpur",47000.0,"Male","Admin");
		Employee emp24 = new Employee(24,"Pallavi","Nashik",42000.0,"Female","HR");
		Employee emp25 = new Employee(25,"Deepak","Satara",39000.0,"Male","Support");
		Employee emp26 = new Employee(26,"Snehal","Kolhapur",44000.0,"Female","QA");
		Employee emp27 = new Employee(27,"Ajay","Pune",51000.0,"Male","Manager");
		Employee emp28 = new Employee(28,"Bhakti","Mumbai",37000.0,"Female","Tester");
		Employee emp29 = new Employee(29,"Chetan","Nagpur",48000.0,"Male","Developer");
		Employee emp30 = new Employee(30,"Diksha","Solapur",40000.0,"Female","Admin");

		Employee emp31 = new Employee(31,"Eknath","Pune",45000.0,"Male","Support");
		Employee emp32 = new Employee(32,"Falguni","Mumbai",43000.0,"Female","QA");
		Employee emp33 = new Employee(33,"Ganesh","Nagpur",52000.0,"Male","Manager");
		Employee emp34 = new Employee(34,"Harshada","Nashik",36000.0,"Female","HR");
		Employee emp35 = new Employee(35,"Imran","Satara",47000.0,"Male","Developer");
		Employee emp36 = new Employee(36,"Jyoti","Kolhapur",41000.0,"Female","Tester");
		Employee emp37 = new Employee(37,"Kunal","Pune",49000.0,"Male","Admin");
		Employee emp38 = new Employee(38,"Lata","Mumbai",38000.0,"Female","Support");
		Employee emp39 = new Employee(39,"Manoj","Nagpur",53000.0,"Male","Manager");
		Employee emp40 = new Employee(40,"Nisha","Solapur",35000.0,"Female","QA");

		Employee emp41 = new Employee(41,"Omkar","Pune",56000.0,"Male","Developer");
		Employee emp42 = new Employee(42,"Pratiksha","Mumbai",39000.0,"Female","Tester");
		Employee emp43 = new Employee(43,"Qureshi","Nagpur",45000.0,"Male","Admin");
		Employee emp44 = new Employee(44,"Rachana","Nashik",42000.0,"Female","HR");
		Employee emp45 = new Employee(45,"Sachin","Satara",47000.0,"Male","Support");
		Employee emp46 = new Employee(46,"Trupti","Kolhapur",41000.0,"Female","QA");
		Employee emp47 = new Employee(47,"Umesh","Pune",50000.0,"Male","Manager");
		Employee emp48 = new Employee(48,"Varsha","Mumbai",36000.0,"Female","Tester");
		Employee emp49 = new Employee(49,"Yogesh","Nagpur",48000.0,"Male","Developer");
		Employee emp50 = new Employee(50,"Zoya","Solapur",43000.0,"Female","Admin");

		employeerepository.saveAll(List.of(
		emp1,emp2,emp3,emp4,emp5,emp6,emp7,emp8,emp9,emp10,
		emp11,emp12,emp13,emp14,emp15,emp16,emp17,emp18,emp19,emp20,
		emp21,emp22,emp23,emp24,emp25,emp26,emp27,emp28,emp29,emp30,
		emp31,emp32,emp33,emp34,emp35,emp36,emp37,emp38,emp39,emp40,
		emp41,emp42,emp43,emp44,emp45,emp46,emp47,emp48,emp49,emp50
		));
		
		Sort sort=Sort.by("salary").descending();
		
		employeerepository.findAll(sort).forEach(i->System.err.println(i));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		Optional<Employee> e=employeerepository.findById(1);
//		
//		if(e.isPresent())
//		{
//			System.out.println(e);
//		}
//		
//		else
//		{
//		System.out.println("Employee Not Found....");
//		}
		
//		Iterable<Employee> itr=employeerepository.findAllById(List.of(1,2,3));
//		
//		for(Employee emp:itr)
//		{
//		System.out.println(emp);	
//		}
		
//		employeerepository.findAll();
		
//		boolean b=employeerepository.existsById(50);
//		System.out.println(b);
		
//		long l=employeerepository.count();
//		System.out.println(l);
//		System.err.println("Spring Boot");
		
		
	}

}
