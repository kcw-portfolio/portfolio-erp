package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Position;

public interface InventoryTypeDAO {
	public List<InventoryType> findAll(InventoryType inventory);
	public InventoryType findOne(int seq);
	public boolean insertOne(InventoryType inventoryType);
	public boolean updateOne(InventoryType inventoryType);
	public boolean deleteOne(int seq);
	public List<InventoryType> findAllByDeleteCondition(int seq);
	public InventoryType findOneByTypeName(String name);
}
