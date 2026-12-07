package net.softsociety.kcw.dao;

import java.util.List;

import net.softsociety.kcw.vo.Log;

public interface LogDAO {

	public void insertOne(Log log);
	public List<Log> findAll();
	public Log findOne(int seq);
}
