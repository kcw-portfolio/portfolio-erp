package net.softsociety.kcw.service;

import java.util.List;

import javax.swing.JOptionPane;

import net.softsociety.kcw.dao.EmployeeDAOImpl;
import net.softsociety.kcw.dao.PositionDAOImpl;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.Position;

public class PositionService {

	PositionDAOImpl dao = new PositionDAOImpl();
	EmployeeDAOImpl empDao = new EmployeeDAOImpl();

	
	public List<Position> findAll(Position pos) {
		List<Position> result = dao.findAll(pos);
		return result;
	}

	
	public Position findOne(int seq) {
		Position result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Position position) {
		boolean result = dao.insertOne(position);
		return result;
	}

	
	public boolean updateOne(Position position) {
		boolean result = dao.updateOne(position);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		//employee check
		List<Employee> temp1 = empDao.findAllByPositionSeq(seq);
		if(!temp1.isEmpty()) {
			JOptionPane.showMessageDialog(null, "you need backfill");
			return false;
		}
		boolean result = dao.deleteOne(seq);
		return result;
	}

	public List<Position> findAllByDeleteCondition(int seq) {
		List<Position> result = dao.findAllByDeleteCondition(seq);
		return result;
	}

	public Position findOneByName(String name) {
		Position result = dao.findOneByName(name);
		return result;
	}

}
