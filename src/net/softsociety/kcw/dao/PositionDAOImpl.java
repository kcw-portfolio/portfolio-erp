package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.Material;
import net.softsociety.kcw.vo.Position;

public class PositionDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public List<Position> findAll(Position pos) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		List<Position> list = dao.findAll(pos);
		session.close();

		return list;
	}

	public Position findOne(int seq) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		Position result = dao.findOne(seq);
		session.close();

		return result;
	}

	public boolean insertOne(Position position) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		boolean result = dao.insertOne(position);
		session.commit();
		session.close();

		return result;
	}

	public boolean updateOne(Position position) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		boolean result = dao.updateOne(position);
		session.commit();
		session.close();

		return result;
	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();

		return result;
	}

	public List<Position> findAllByDeleteCondition(int seq) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		List<Position> result = dao.findAllByDeleteCondition(seq);
		session.close();

		return result;
	}

	public Position findOneByName(String name) {
		SqlSession session = factory.openSession();
		PositionDAO dao = session.getMapper(PositionDAO.class);
		Position result = dao.findOneByName(name);
		session.close();

		return result;
	}
	
}
