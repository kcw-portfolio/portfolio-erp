package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.ContactJoin;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.UserInfo;

public class EmployeeDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public List<Employee> findAll() {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		List<Employee> list = dao.findAll();
		session.close();
		return list;
	}

	public Employee findOne(int seq) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		Employee result = dao.findOne(seq);
		session.close();
		return result;
	}

	public boolean insertOne(Employee employee) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		boolean result = dao.insertOne(employee);
		session.commit();
		session.close();
		return result;
	}

	public boolean updateOne(Employee employee) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		boolean result = dao.updateOne(employee);
		session.commit();
		session.close();
		return result;
	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();
		return result;
	}

	public List<EmployeeJoin> findJoinAll(EmployeeJoin employee) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		List<EmployeeJoin> list = dao.findJoinAll(employee);
		session.close();
		return list;
	}

	public EmployeeJoin findJoinOne(int seq) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		EmployeeJoin result = dao.findJoinOne(seq);
		session.close();
		return result;
	}

	public Employee findOneById(String id) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		Employee result = dao.findOneById(id);
		session.close();
		return result;
	}

	public List<EmployeeJoin> findAllByDeleteCondition(int seq) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		List<EmployeeJoin> result = dao.findAllByDeleteCondition(seq);
		session.close();
		return result;
	}

	public List<Employee> findAllByPositionSeq(int seq) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		List<Employee> result = dao.findAllByPositionSeq(seq);
		session.close();
		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		boolean result = dao.updateAllBySeq(map);
		session.commit();
		session.close();
		return result;
	}

	public List<Employee> findAllSecurity() {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		List<Employee> result = dao.findAllSecurity();
		session.close();
		return result;
	}

	public UserInfo findOneUserInfo(String id, String pwd) {
		SqlSession session = factory.openSession();
		EmployeeDAO dao = session.getMapper(EmployeeDAO.class);
		UserInfo result = dao.findOneUserInfo(id, pwd);
		session.close();
		return result;
	}

}
