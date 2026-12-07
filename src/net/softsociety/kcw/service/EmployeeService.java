package net.softsociety.kcw.service;

import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import net.softsociety.kcw.dao.ContactDAOImpl;
import net.softsociety.kcw.dao.EmployeeDAOImpl;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.UserInfo;

public class EmployeeService {

	EmployeeDAOImpl dao = new EmployeeDAOImpl();
	ContactDAOImpl conDao = new ContactDAOImpl();

	
	public List<Employee> findAll() {
		List<Employee> result = dao.findAll();
		return result;
	}

	
	public Employee findOne(int seq) {
		Employee result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Employee employee) {
		Employee temp = dao.findOneById(employee.getId());
		if(temp != null) {
			JOptionPane.showMessageDialog(null, "id already exists");
			return false;
		}
		boolean result = dao.insertOne(employee);
		return result;
	}

	
	public boolean updateOne(Employee employee) {
		boolean result = dao.updateOne(employee);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		//contact check
		List<Contact> temp1 = conDao.findAllByEmployeeSeq(seq);
		if(!temp1.isEmpty()) {
			JOptionPane.showMessageDialog(null, "you need backfill");
			return false;
		}
		boolean result = dao.deleteOne(seq);
		return result;
	}

	
	public List<EmployeeJoin> findJoinAll(EmployeeJoin employee) {
		List<EmployeeJoin> result = dao.findJoinAll(employee);
		return result;
	}

	
	public EmployeeJoin findJoinOne(int seq) {
		EmployeeJoin result = dao.findJoinOne(seq);
		return result;
	}

	
	public Employee findOneById(String id) {
		Employee result = dao.findOneById(id);
		return result;
	}

	public List<EmployeeJoin> findAllByDeleteCondition(int seq) {
		// TODO Auto-generated method stub
		List<EmployeeJoin> result = dao.findAllByDeleteCondition(seq);
		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		boolean result = dao.updateAllBySeq(map);
		return result;
	}

	public List<Employee> findAllSecurity() {
		List<Employee> result = dao.findAllSecurity();
		return result;
	}

	
	public UserInfo findOneUserInfo(String id, String pwd) {
		UserInfo result = dao.findOneUserInfo(id, pwd);
		return result;
	}

}
