package net.softsociety.kcw.ui;

import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import net.sourceforge.jdatepicker.impl.UtilDateModel;

public interface CanvasHolder {

	JPanel makeControlSet();
	JPanel makeIndividualSet();
	Map<Integer, JTextField> getMap1();
	Map<Integer, Object[]> getMap2();
	Map<Integer, JTextField> getMap3();
	Map<Integer, JComboBox<String>> getMap4();
	Map<Integer, UtilDateModel> getMap5();
	JButton getDeletebut3();
	JButton getUpdateBut3();
	JButton getExecuteBut();
	JButton getInsertBut3();
	JButton getInvinitbut();
	JButton getLogbut3();
	JButton getSearchbut();
	String[] getHeader();
	int[] getEditable();
	Object[][] getContent(Object obj);
	boolean insertOne(String status, Object[] pan1, int[] editable);
	boolean updateOne(String status, Object[] pan1, int[] editable);
	boolean deleteOne(int seq);
	void logToggle(boolean flag);
}
