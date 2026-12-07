package net.softsociety.kcw.service;

import java.util.List;

import javax.swing.JOptionPane;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.config.OracleSessionFactory;
import net.softsociety.kcw.dao.StorageDAOImpl;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.Position;
import net.softsociety.kcw.vo.Storage;
import net.softsociety.kcw.vo.StorageJoin;

public class StorageService {

	StorageDAOImpl dao = new StorageDAOImpl();

	
	public List<Storage> findAll() {
		List<Storage> result = dao.findAll();
		return result;
	}

	
	public Storage findOne(int seq) {
		Storage result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Storage storage) {
		Storage temp = dao.findOneByMaterialSeq(storage.getMaterialSeq());
		if(temp != null) {
			JOptionPane.showMessageDialog(null, "material already exists");
			return false;
		}
		boolean result = dao.insertOne(storage);
		return result;
	}
	
	
	public Storage findOneByMaterialSeq(int seq) {
		Storage result = dao.findOneByMaterialSeq(seq);
		return result;
	}

	
	public boolean updateOne(Storage storage) {
		boolean result = dao.updateOne(storage);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		boolean result = dao.deleteOne(seq);
		return result;
	}

	
	public List<StorageJoin> findJoinAll(StorageJoin storage) {
		List<StorageJoin> result = dao.findJoinAll(storage);
		return result;
	}

	
	public StorageJoin findJoinOne(int seq) {
		StorageJoin result = dao.findJoinOne(seq);
		return result;
	}

}
