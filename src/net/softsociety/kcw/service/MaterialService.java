package net.softsociety.kcw.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.dao.MaterialDAOImpl;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.Material;

public class MaterialService {

	MaterialDAOImpl dao = new MaterialDAOImpl();

	
	public List<Material> findAll(Material mat) {
		List<Material> result = dao.findAll(mat);
		return result;
	}

	
	public Material findOne(int seq) {
		Material result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Material material) {
		boolean result = dao.insertOne(material);
		return result;
	}

	
	public boolean updateOne(Material material) {
		boolean result = dao.updateOne(material);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		boolean result = dao.deleteOne(seq);
		return result;
	}

	public List<Material> findAllNoUse() {
		List<Material> result = dao.findAllNoUse();
		return result;
	}

}
