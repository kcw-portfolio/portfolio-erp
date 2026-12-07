package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.UserInfo;

public interface EmployeeDAO {
	public List<Employee> findAll();
	public Employee findOne(int seq);
	public Employee findOneById(String id);
	public boolean insertOne(Employee employee);
	public boolean updateOne(Employee employee);
	public boolean deleteOne(int seq);
	public List<EmployeeJoin> findJoinAll(EmployeeJoin employee);
	public EmployeeJoin findJoinOne(int seq);
	public List<EmployeeJoin> findAllByDeleteCondition(int seq);
	public List<Employee> findAllByPositionSeq(int seq);
	public boolean updateAllBySeq(Map<String, Integer> map);
	public List<Employee> findAllSecurity();
	public UserInfo findOneUserInfo(@Param("id") String id, @Param("pwd") String pwd);
}
