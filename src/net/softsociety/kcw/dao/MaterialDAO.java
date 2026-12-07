package net.softsociety.kcw.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import net.softsociety.kcw.vo.Material;

public interface MaterialDAO {
	public List<Material> findAll(Material mat);
	public Material findOne(int seq);
	public boolean insertOne(Material material);
	public boolean updateOne(Material material);
	public boolean deleteOne(int seq);
	public List<Material> findAllNoUse();
}
