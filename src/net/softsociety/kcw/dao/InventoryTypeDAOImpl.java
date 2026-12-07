package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Position;

public class InventoryTypeDAOImpl implements InventoryTypeDAO {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	@Override
	public List<InventoryType> findAll(InventoryType inventory) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		List<InventoryType> list = dao.findAll(inventory);
		session.close();

		return list;
	}

	@Override
	public InventoryType findOne(int seq) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		InventoryType result = dao.findOne(seq);
		session.close();

		return result;
	}

	@Override
	public boolean insertOne(InventoryType inventoryType) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		boolean result = dao.insertOne(inventoryType);
		session.commit();
		session.close();

		return result;
	}

	@Override
	public boolean updateOne(InventoryType inventoryType) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		boolean result = dao.updateOne(inventoryType);
		session.commit();
		session.close();

		return result;
	}

	@Override
	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();

		return result;
	}

	public List<InventoryType> findAllByDeleteCondition(int seq) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		List<InventoryType> result = dao.findAllByDeleteCondition(seq);
		session.close();

		return result;
	}

	public InventoryType findOneByTypeName(String name) {
		SqlSession session = factory.openSession();
		InventoryTypeDAO dao = session.getMapper(InventoryTypeDAO.class);
		InventoryType result = dao.findOneByTypeName(name);
		session.close();

		return result;
	}
	

}
