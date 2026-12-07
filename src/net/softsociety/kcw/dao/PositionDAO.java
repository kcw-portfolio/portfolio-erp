package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.vo.Position;

public interface PositionDAO {
	public List<Position> findAll(Position pos);
	public Position findOne(int seq);
	public boolean insertOne(Position position);
	public boolean updateOne(Position position);
	public boolean deleteOne(int seq);
	public List<Position> findAllByDeleteCondition(int seq);
	public Position findOneByName(String name);
}
