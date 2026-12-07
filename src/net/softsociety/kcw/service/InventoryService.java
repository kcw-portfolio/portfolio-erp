package net.softsociety.kcw.service;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.dao.InventoryDAOImpl;
import net.softsociety.kcw.dao.StorageDAOImpl;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryJoin;
import net.softsociety.kcw.vo.InventoryType;

public class InventoryService {

	InventoryDAOImpl dao = new InventoryDAOImpl();

	
	public List<Inventory> findAll() {
		List<Inventory> result = dao.findAll();
		return result;
	}

	
	public Inventory findOne(int seq) {
		Inventory result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Inventory inventory) {
		boolean result = dao.insertOne(inventory);
		return result;
	}

	
	public boolean updateOne(Inventory inventory) {
		boolean result = dao.updateOne(inventory);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		boolean result = dao.deleteOne(seq);
		return result;
	}

	
	public List<InventoryJoin> findJoinAll(InventoryJoin inventory) {
		List<InventoryJoin> result = dao.findJoinAll(inventory);
		return result;
	}

	
	public InventoryJoin findJoinOne(int seq) {
		InventoryJoin result = dao.findJoinOne(seq);
		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		boolean result = dao.updateAllBySeq(map);
		return result;
	}

	public boolean updateAllByTypeSeq(Map<String, Integer> map) {
		boolean result = dao.updateAllByTypeSeq(map);
		return result;
	}

}
