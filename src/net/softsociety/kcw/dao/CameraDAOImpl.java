package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Camera;
import net.softsociety.kcw.vo.Log;

public class CameraDAOImpl {
	
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();
	
	public List<Camera> findAll() {
		SqlSession session = factory.openSession();
		CameraDAO dao = session.getMapper(CameraDAO.class);
		List<Camera> result = dao.findAll();	
		session.close();
		return result;
	}
	
	public Camera findOne(int seq) {
		SqlSession session = factory.openSession();
		CameraDAO dao = session.getMapper(CameraDAO.class);
		Camera result = dao.findOne(seq);	
		session.close();
		return result;
	}

}
