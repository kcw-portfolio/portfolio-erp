package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.Position;
import net.softsociety.kcw.vo.Storage;
import net.softsociety.kcw.vo.StorageChart;
import net.softsociety.kcw.vo.StorageJoin;

public class StorageDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public List<Storage> findAll() {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		List<Storage> list = dao.findAll();
		session.close();
		return list;
	}

	public Storage findOne(int seq) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		Storage result = dao.findOne(seq);
		session.close();
		return result;
	}

	public boolean insertOne(Storage storage) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		boolean result = dao.insertOne(storage);
		session.commit();
		session.close();
		return result;
	}

	public boolean updateOne(Storage storage) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		boolean result = dao.updateOne(storage);
		session.commit();
		session.close();
		return result;

	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();
		return result;
	}

	public List<StorageJoin> findJoinAll(StorageJoin storage) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		List<StorageJoin> list = dao.findJoinAll(storage);
		session.close();
		return list;
	}

	public StorageJoin findJoinOne(int seq) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		StorageJoin result = dao.findJoinOne(seq);
		session.close();
		return result;
	}

	public Storage findOneByMaterialSeq(int seq) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		Storage result = dao.findOneByMaterialSeq(seq);
		session.close();
		return result;
	}

	public boolean adjustValue(int seq) {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		boolean result = dao.adjustValue(seq);
		session.commit();
		session.close();
		return result;
	}

	public List<StorageChart> getStorageChart() {
		SqlSession session = factory.openSession();
		StorageDAO dao = session.getMapper(StorageDAO.class);
		List<StorageChart> result = dao.getStorageChart();
		session.close();
		return result;
	}

}
