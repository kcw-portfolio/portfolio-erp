package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryJoin;
import net.softsociety.kcw.vo.InventoryType;

public interface InventoryDAO {
	public List<Inventory> findAll();
	public Inventory findOne(int seq);
	public boolean insertOne(Inventory inventory);
	public boolean updateOne(Inventory inventory);
	public boolean deleteOne(int seq);
	public List<InventoryJoin> findJoinAll(InventoryJoin inventory);
	public InventoryJoin findJoinOne(int seq);
	public List<Inventory> findAllByContactSeq(int seq);
	public boolean updateAllBySeq(Map<String, Integer> map);
	public List<Inventory> findAllByStorageSeq(int seq);
	public List<InventoryType> findAllByTypeSeq(int seq);
	public boolean updateAllByTypeSeq(Map<String, Integer> map);
}
