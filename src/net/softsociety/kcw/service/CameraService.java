package net.softsociety.kcw.service;

import java.util.List;

import net.softsociety.kcw.dao.CameraDAOImpl;
import net.softsociety.kcw.vo.Camera;

public class CameraService {

	CameraDAOImpl dao = new CameraDAOImpl();
	
	
	public List<Camera> findAll() {
		List<Camera> result = dao.findAll();
		return result;
	}

	
	public Camera findOne(int seq) {
		Camera result = dao.findOne(seq);
		return result;
	}

}
