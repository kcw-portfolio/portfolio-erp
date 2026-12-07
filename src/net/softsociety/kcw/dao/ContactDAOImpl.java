package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.ContactJoin;
import net.softsociety.kcw.vo.EmployeeJoin;

public class ContactDAOImpl {
	
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public List<Contact> findAll() {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		List<Contact> list = dao.findAll();
		session.close();
		
		return list;
	}

	public Contact findOne(int seq) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		Contact result = dao.findOne(seq);
		session.close();
		
		return result;
	}

	public boolean insertOne(Contact contact) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		boolean result = dao.insertOne(contact);
		session.commit();
		session.close();

		return result;
	}

	public boolean updateOne(Contact contact) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		boolean result = dao.updateOne(contact);
		session.commit();
		session.close();

		return result;
	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();

		return result;
	}

	public List<ContactJoin> findJoinAll(ContactJoin contact) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		List<ContactJoin> list = dao.findJoinAll(contact);
		session.close();

		return list;
	}

	public ContactJoin findJoinOne(int seq) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		ContactJoin result = dao.findJoinOne(seq);
		session.close();

		return result;
	}

	public List<Contact> findAllByEmployeeSeq(int seq) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		List<Contact> result = dao.findAllByEmployeeSeq(seq);
		session.close();

		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		boolean result = dao.updateAllBySeq(map);
		session.commit();
		session.close();

		return result;
	}

	public List<Contact> findAllByDeleteCondition(int seq) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		List<Contact> result = dao.findAllByDeleteCondition(seq);
		session.close();

		return result;
	}

	public Contact findOneByCompanyName(String name) {
		SqlSession session = factory.openSession();
		ContactDAO dao = session.getMapper(ContactDAO.class);
		Contact result = dao.findOneByCompanyName(name);
		session.close();

		return result;
	}
}
