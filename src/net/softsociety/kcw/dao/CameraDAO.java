package net.softsociety.kcw.dao;

import java.util.List;

import net.softsociety.kcw.vo.Camera;

public interface CameraDAO {

	public List<Camera> findAll();
	public Camera findOne(int seq);
	
}
