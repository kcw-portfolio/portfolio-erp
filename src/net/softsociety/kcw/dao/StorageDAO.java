package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.vo.Storage;
import net.softsociety.kcw.vo.StorageChart;
import net.softsociety.kcw.vo.StorageJoin;

public interface StorageDAO {
	
	public List<Storage> findAll();
	public Storage findOne(int seq);
	public boolean insertOne(Storage storage);
	public boolean updateOne(Storage storage);
	public boolean deleteOne(int seq);
	public List<StorageJoin> findJoinAll(StorageJoin storage);
	public StorageJoin findJoinOne(int seq);
	public Storage findOneByMaterialSeq(int seq);
	public boolean adjustValue(int seq);
	public List<StorageChart> getStorageChart();

}
