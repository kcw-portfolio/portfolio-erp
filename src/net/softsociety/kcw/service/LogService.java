package net.softsociety.kcw.service;

import java.util.List;

import net.softsociety.kcw.dao.LogDAOImpl;
import net.softsociety.kcw.vo.Log;

public class LogService {
	
	LogDAOImpl dao = new LogDAOImpl();

	
	public List<Log> findAll() {
		List<Log> result = dao.findAll();
		return result;
	}
	
	
	public Log findOne(int seq) {
		Log result = dao.findOne(seq);
		return result;
	}
	
	
	public void insertOne(Log log) {
		dao.insertOne(log);
	}

}
