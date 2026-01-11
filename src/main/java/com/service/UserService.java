package com.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.DTO.Finance;
import com.model.Manager;
import com.model.User;
import com.repository.ManagerRepository;
import com.repository.UserRepository;
import com.repository.ValidateRepository;
import com.security.JwtUtils;

@Service
public class UserService {

	@Autowired
	ValidateRepository validateRepository;
	
	@Autowired
	ManagerRepository managerRepo;
	
	@Autowired
	ValidateService service;
	
	@Autowired
	 JwtUtils jwtUtils;
	
	@Autowired
	private UserRepository repo;

	public User setamount(User user) {

		return repo.save(user);
	}

	public Finance getbyid(UUID id)   {
      
		User user = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));

		int total_expenditure_in_month = user.getHouse_expenditure() + user.getFood_expenditure()
				+ user.getMedical_expenditure() + user.getMobile_expenditure() + user.getTravel_expenditure();

		int total_balance_in_month = user.getTotal_salary() - total_expenditure_in_month;

		int total_expenditure_in_year = (total_expenditure_in_month * 12);

		int total_balance_in_year = (total_balance_in_month * 12);
		int total_savings_in_month = (user.getTotal_salary() / 10);
		int total_savings_in_year = (total_savings_in_month * 12);

		Finance f = new Finance(user.getId(), user.getName(), user.getTotal_salary(), total_expenditure_in_month,
				total_expenditure_in_year, total_balance_in_month, total_balance_in_year, total_savings_in_month,
				total_savings_in_year);
		return f;

	}

	public List<Finance> getalldata() {

		List<User> user = repo.findAll();
		ArrayList<Finance> al = new ArrayList<>();
 
		for (User us : user) {

			int total_expenditure_in_month = us.getHouse_expenditure() + us.getFood_expenditure()
					+ us.getMedical_expenditure() + us.getMobile_expenditure() + us.getTravel_expenditure();

			int total_balance_in_month = (us.getTotal_salary() - total_expenditure_in_month);

			int total_expenditure_in_year = (total_expenditure_in_month * 12);

			int total_balance_in_year = (total_balance_in_month * 12);

			int total_savings_in_month = (us.getTotal_salary() / 10);
			int total_savings_in_year = (total_savings_in_month * 12);

			Finance f = new Finance(us.getId(), us.getName(), us.getTotal_salary(), total_expenditure_in_month,
					total_balance_in_month, total_expenditure_in_year, total_balance_in_year, total_savings_in_month,
					total_savings_in_year);
			al.add(f);
		}

		return al;

	}

	public String deleteById(UUID id) {
		repo.deleteById(id);
		return "Deleted Successfully";
	}

	public User updateuser(UUID id, User user) {
		User res = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));

		res.setHouse_expenditure(user.getHouse_expenditure());
		res.setFood_expenditure(user.getFood_expenditure());
		res.setMedical_expenditure(user.getMedical_expenditure());
		res.setMobile_expenditure(user.getMobile_expenditure());
		res.setName(user.getName());
		res.setTotal_salary(user.getTotal_salary());
		res.setTravel_expenditure(user.getTravel_expenditure());
		return repo.save(res);
	}

	public List<HighestSalary> highestsalary() {
		return repo.findByHighestSalary();
	}

	public User updateone(UUID id, Map<String, Object> obj) {
		User resp = repo.findById(id).orElseThrow(()  -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));

		if (obj.containsKey("name")) {
			resp.setName((String) obj.get("name"));
		}
		 if(obj.containsKey("total_salary")) {
			resp.setTotal_salary((Integer)obj.get("total_salary"));
		}
		if(obj.containsKey("house_expenditure")) {
			resp.setHouse_expenditure((Integer)obj.get("house_expenditure"));
		}
		
		if(obj.containsKey("food_expenditure")) {
			resp.setFood_expenditure((Integer)obj.get("food_expenditure"));
		}
		
		if(obj.containsKey("medical_expenditure")) {
			resp.setMedical_expenditure((Integer)obj.get("medical_expenditure"));
		}
		
		 if(obj.containsKey("mobile_expenditure")) {
			resp.setMobile_expenditure((Integer)obj.get("mobile_expenditure"));
		}
		
		 if(obj.containsKey("travel_expenditure")) {
			resp.setTravel_expenditure((Integer)obj.get("travel_expenditure"));
		}
		
		return repo.save(resp);
	}

	   public Manager addDetails(Manager manager) {
		  User user = repo.findById(manager.getUser_id()).orElseThrow(() -> new RuntimeException("User Not Found"));
		  manager.setUser_name(user.getName()); 
			return managerRepo.save(manager);
	   }

	   public List<Manager> show_managers(Manager manager) {
		return managerRepo.findAll();
	   }

	   public Optional<User> getuser(String token) {
		   String name = jwtUtils.extractname(token);
		  return repo.findByName(name);
		   
		
	   }

}
