package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryJoin;
import net.softsociety.kcw.vo.InventoryType;

public class InventoryDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	StorageDAOImpl stoDao = new StorageDAOImpl();

	public List<Inventory> findAll() {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		List<Inventory> list = dao.findAll();
		session.close();

		return list;
	}

	public Inventory findOne(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		Inventory result = dao.findOne(seq);
		session.close();

		return result;
	}

	public boolean insertOne(Inventory inventory) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		boolean result = dao.insertOne(inventory);
		session.commit();
		stoDao.adjustValue(inventory.getStorageSeq());
		session.close();

		return result;
	}

	public boolean updateOne(Inventory inventory) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		boolean result = false;

		Inventory inv = dao.findOne(inventory.getSeq());
		result = dao.updateOne(inventory);
		session.commit();
		stoDao.adjustValue(inv.getStorageSeq());

		session.close();

		return result;
	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		boolean result = false;
		Inventory inv = dao.findOne(seq);
		result = dao.deleteOne(seq);
		session.commit();
		stoDao.adjustValue(inv.getStorageSeq());
		session.close();

		return result;
	}

	public List<InventoryJoin> findJoinAll(InventoryJoin inventory) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		List<InventoryJoin> list = dao.findJoinAll(inventory);
		session.close();

		return list;
	}

	public InventoryJoin findJoinOne(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		InventoryJoin result = dao.findJoinOne(seq);
		session.close();

		return result;
	}

	public List<Inventory> findAllByContactSeq(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		List<Inventory> result = dao.findAllByContactSeq(seq);
		session.close();

		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		boolean result = dao.updateAllBySeq(map);
		session.commit();
		session.close();

		return result;
	}

	public List<Inventory> findAllByStorageSeq(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		List<Inventory> result = dao.findAllByStorageSeq(seq);
		session.close();

		return result;
	}

	public List<InventoryType> findAllByTypeSeq(int seq) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		List<InventoryType> result = dao.findAllByTypeSeq(seq);
		session.close();

		return result;
	}

	public boolean updateAllByTypeSeq(Map<String, Integer> map) {
		SqlSession session = factory.openSession();
		InventoryDAO dao = session.getMapper(InventoryDAO.class);
		boolean result = dao.updateAllByTypeSeq(map);
		session.commit();
		session.close();

		return result;
	}

}
