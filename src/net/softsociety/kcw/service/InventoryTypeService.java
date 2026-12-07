package net.softsociety.kcw.service;

import java.util.List;

import javax.swing.JOptionPane;

import net.softsociety.kcw.dao.InventoryDAOImpl;
import net.softsociety.kcw.dao.InventoryTypeDAOImpl;
import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Position;

public class InventoryTypeService {

	InventoryTypeDAOImpl dao = new InventoryTypeDAOImpl();
	InventoryDAOImpl invDao = new InventoryDAOImpl();

	
	public List<InventoryType> findAll(InventoryType inventory) {
		List<InventoryType> result = dao.findAll(inventory);
		return result;
	}

	
	public InventoryType findOne(int seq) {
		InventoryType result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(InventoryType inventoryType) {
		boolean result = dao.insertOne(inventoryType);
		return result;
	}

	
	public boolean updateOne(InventoryType inventoryType) {
		boolean result = dao.updateOne(inventoryType);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		// inventory check
		List<InventoryType> temp1 = invDao.findAllByTypeSeq(seq);
		if (!temp1.isEmpty()) {
			JOptionPane.showMessageDialog(null, "you need backfill");
			return false;
		}
		boolean result = dao.deleteOne(seq);
		return result;
	}

	public List<InventoryType> findAllByDeleteCondition(int seq) {
		List<InventoryType> result = dao.findAllByDeleteCondition(seq);
		return result;
	}

	public InventoryType findOneByTypeName(String name) {
		InventoryType result = dao.findOneByTypeName(name);
		return result;
	}

}
