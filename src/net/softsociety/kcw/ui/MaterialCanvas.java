package net.softsociety.kcw.ui;

import java.awt.Font;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;

import net.softsociety.kcw.service.MaterialService;
import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Material;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class MaterialCanvas implements CanvasHolder {

	public MaterialCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private MaterialService matSer = new MaterialService();

	private JPanel panel2;
	private JPanel panel3;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;

	private JTextField materialNameField;

	private Map<Integer, JTextField> map1 = new HashMap<>();
	private Map<Integer, Object[]> map2 = new HashMap<>();
	private Map<Integer, JTextField> map3 = new HashMap<>();
	private Map<Integer, JComboBox<String>> map4 = new HashMap<>();
	private Map<Integer, UtilDateModel> map5 = new HashMap<>();

	@Override
	public JPanel makeControlSet() {
		panel2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel2.setBounds(339, 73, 611, 117);
		panel2.setLayout(null);

		searchbut = new JButton("SEARCH");
		searchbut.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		searchbut.setBounds(499, 10, 100, 30);
		panel2.add(searchbut);

		invinitbut = new JButton("INITIALIZE");
		invinitbut.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		invinitbut.setBounds(384, 10, 100, 30);
		panel2.add(invinitbut);

		deletebut3 = new JButton("DELETE");
		deletebut3.setBounds(12, 8, 100, 30);
		panel2.add(deletebut3);
		deletebut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		
		logbut3 = new JButton("LOG");
		logbut3.setBounds(127, 8, 100, 30);
		logbut3.setVisible(false);
		panel2.add(logbut3);
		logbut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));

		JLabel typeNameLabel = new JLabel("material_name");
		typeNameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		typeNameLabel.setBounds(12, 53, 100, 15);
		panel2.add(typeNameLabel);
		
		materialNameField = new JTextField();
		materialNameField.setColumns(10);
		map3.put(0, materialNameField);
		materialNameField.setBounds(108, 50, 120, 21);
		panel2.add(materialNameField);

		return panel2;
	}

	@Override
	public JPanel makeIndividualSet() {
		panel3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel3.setBounds(37, 73, 292, 547);
		panel3.setLayout(null);
		
		JLabel titleLabel = new JLabel("MATERIAL MENU");
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setBounds(23, 20, 240, 35);
		panel3.add(titleLabel);

		insertBut3 = new JButton("INSERT");
		insertBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		insertBut3.setBounds(23, 79, 100, 35);
		panel3.add(insertBut3);

		updateBut3 = new JButton("UPDATE");
		updateBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		updateBut3.setBounds(163, 79, 100, 35);
		panel3.add(updateBut3);

		executeBut = new JButton("EXECUTE");
		executeBut.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		executeBut.setBounds(96, 404, 100, 35);
		panel3.add(executeBut);

		JLabel seqLabel3 = new JLabel("SEQ");
		seqLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		seqLabel3.setBounds(12, 143, 69, 15);
		panel3.add(seqLabel3);

		JLabel typeLabel3 = new JLabel("MATERIAL_NAME");
		typeLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		typeLabel3.setBounds(12, 174, 118, 15);
		panel3.add(typeLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(130, 140, 150, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);
		
		JTextField typeField3 = new JTextField();
		typeField3.setEditable(false);
		typeField3.setBounds(130, 171, 150, 21);
		typeField3.setColumns(10);
		map1.put(1, typeField3);
		panel3.add(typeField3);

		return panel3;
	}

	@Override
	public Map<Integer, JTextField> getMap1() {
		return map1;
	}

	@Override
	public Map<Integer, Object[]> getMap2() {
		return map2;
	}

	@Override
	public Map<Integer, JTextField> getMap3() {
		return map3;
	}

	@Override
	public Map<Integer, JComboBox<String>> getMap4() {
		return map4;
	}

	@Override
	public Map<Integer, UtilDateModel> getMap5() {
		return map5;
	}

	@Override
	public JButton getDeletebut3() {
		return deletebut3;
	}

	@Override
	public JButton getUpdateBut3() {
		return updateBut3;
	}

	@Override
	public JButton getExecuteBut() {
		return executeBut;
	}

	@Override
	public JButton getInsertBut3() {
		return insertBut3;
	}

	@Override
	public JButton getInvinitbut() {
		return invinitbut;
	}

	@Override
	public JButton getSearchbut() {
		return searchbut;
	}

	@Override
	public String[] getHeader() {
		String[] header = { "seq", "material_name" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<Material> list = getFindAll();
		String[][] content = new String[list.size()][2];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getMaterialName());
		}

		return content;
	}

	private List<Material> getFindAll() {
		String materialName = materialNameField.getText();

		Material mat = new Material();
		mat.setMaterialName(materialName.equals("") ? null : materialName);

		return matSer.findAll(mat);
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Material inv = checkFields(status, pan1, editable);
		if (inv != null) {
//			inv.setInventoryDate(new Date());
//			System.out.println(inventorySer.insertOne(inv));
			return matSer.insertOne(inv);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		Material inv = checkFields(status, pan1, editable);
		if (inv != null) {
			return matSer.updateOne(inv);
		} else {
			return false;
		}
	}

	@Override
	public boolean deleteOne(int seq) {
		int result = JOptionPane.showConfirmDialog(null, "if you delete material, it causes inventory item delete!", "CONFIRM", JOptionPane.YES_NO_OPTION);
		if(result == JOptionPane.CLOSED_OPTION) {
			JOptionPane.showMessageDialog(null, "delete canceled");
			return false;
		}
		if(result == JOptionPane.YES_OPTION) {
			boolean end = matSer.deleteOne(seq);
			if(end) {
				JOptionPane.showMessageDialog(null, "delete success");
				return true;
			} else {
				JOptionPane.showMessageDialog(null, "delete failed");
				return false;
			}
		}
		if(result == JOptionPane.NO_OPTION) {
			JOptionPane.showMessageDialog(null, "delete canceled");
			return false;
		}
		return false;
	}
	
	private Material checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Material inv = new Material();
		Map<Integer, JTextField> map1 = (Map<Integer, JTextField>) pan1[0];
		Map<Integer, Object[]> map2 = (Map<Integer, Object[]>) pan1[1];
		for (Integer mapKey : map1.keySet()) {
			for (int i : editable) {
				JTextField jf = map1.get(mapKey);
				String input = jf.getText();
				if (mapKey == i) {
					if (input.trim().equals("") || input.equals(null)) {
						result = false;
					} else {
						switch (mapKey) {
						case 1:
//							try {
								inv.setMaterialName(input);
//							} catch (NumberFormatException e) {
//								JOptionPane.showMessageDialog(null, "field value is not number");
//								jf.setText(null);
//								result = false;
//							}
							break;
						}
					}
				} else {
					if (status.equals("update")) {
						switch (mapKey) {
						case 0:
							inv.setSeq(Integer.parseInt(input));
							break;
						}
					}
				}
			}
		}
//		for (Integer mapKey : map2.keySet()) {
//			String input = ((JComboBox<?>) map2.get(mapKey)[1]).getSelectedItem().toString();
//			String[] seqs = (String[]) map2.get(mapKey)[0];
//			int seq = 0;
//			for (int i = 0; i < seqs.length; i++) {
//				if (seqs[i].equals(""))
//					continue;
//				String[] temp = seqs[i].split(",");
//				if (temp[1].equals(input)) {
//					seq = Integer.parseInt(temp[0]);
//				}
//			}
//			if (input.trim().equals("")) {
//				result = false;
//			} else {
//				switch (mapKey) {
//				case 2:
//					inv.setInventoryTypeSeq(seq);
//				case 4:
//					inv.setStorageSeq(seq);
//				case 6:
//					inv.setContactSeq(seq);
//				}
//			}
//		}

		if (!result) {
			JOptionPane.showMessageDialog(null, "field is empty");
			return null;
		}
		return inv;
	}
	
	@Override
	public int[] getEditable() {
		return new int[]{ 1 };
	}
	
	@Override
	public JButton getLogbut3() {
		return logbut3;
	}
	
	@Override
	public void logToggle(boolean flag) {
		logbut3.setVisible(flag);
	}

}
