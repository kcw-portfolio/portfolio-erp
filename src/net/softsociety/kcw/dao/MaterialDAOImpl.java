package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Material;

public class MaterialDAOImpl {
	SqlSessionFactory factory = OracleSessionFactory.getSqlSessionFactory();

	public List<Material> findAll(Material mat) {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		List<Material> list = dao.findAll(mat);
		session.close();

		return list;
	}
	
	public Material findOne(int seq) {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		Material result = dao.findOne(seq);
		session.close();

		return result;
	}

	public boolean insertOne(Material material) {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		boolean result = dao.insertOne(material);
		session.commit();
		session.close();

		return result;
	}

	public boolean updateOne(Material material) {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		boolean result = dao.updateOne(material);
		session.commit();
		session.close();

		return result;
	}

	public boolean deleteOne(int seq) {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		boolean result = dao.deleteOne(seq);
		session.commit();
		session.close();

		return result;
	}

	public List<Material> findAllNoUse() {
		SqlSession session = factory.openSession();
		MaterialDAO dao = session.getMapper(MaterialDAO.class);
		List<Material> result = dao.findAllNoUse();
		session.close();

		return result;
	}
	

}
