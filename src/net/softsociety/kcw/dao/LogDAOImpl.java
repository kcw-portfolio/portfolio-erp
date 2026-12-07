package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Log;

public class LogDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public void insertOne(Log log) {
		SqlSession session = factory.openSession();
		LogDAO dao = session.getMapper(LogDAO.class);
		dao.insertOne(log);	
		session.commit();
		session.close();
	}

	public List<Log> findAll() {
		SqlSession session = factory.openSession();
		LogDAO dao = session.getMapper(LogDAO.class);
		List<Log> result = dao.findAll();	
		session.close();
		return result;
	}
	
	public Log findOne(int seq) {
		SqlSession session = factory.openSession();
		LogDAO dao = session.getMapper(LogDAO.class);
		Log result = dao.findOne(seq);	
		session.close();
		return result;
	}
	
}
