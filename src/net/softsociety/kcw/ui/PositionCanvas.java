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

import net.softsociety.kcw.service.EmployeeService;
import net.softsociety.kcw.service.PositionService;
import net.softsociety.kcw.vo.Position;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class PositionCanvas implements CanvasHolder {

	public PositionCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private PositionService posSer = new PositionService();
	private EmployeeService empSer = new EmployeeService();

	private JPanel panel2;
	private JPanel panel3;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;

	private JTextField positionNameField;
	private JTextField roleField;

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

		JLabel positionNameLabel = new JLabel("position_name");
		positionNameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		positionNameLabel.setBounds(12, 53, 93, 15);
		panel2.add(positionNameLabel);

		JLabel roleLabel = new JLabel("role");
		roleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		roleLabel.setBounds(245, 53, 32, 15);
		panel2.add(roleLabel);

		positionNameField = new JTextField();
		positionNameField.setColumns(10);
		map3.put(0, positionNameField);
		positionNameField.setBounds(110, 50, 120, 21);
		panel2.add(positionNameField);

		roleField = new JTextField();
		roleField.setColumns(10);
		map3.put(1, roleField);
		roleField.setBounds(293, 50, 120, 21);
		panel2.add(roleField);

		return panel2;
	}

	@Override
	public JPanel makeIndividualSet() {
		panel3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel3.setBounds(37, 73, 292, 547);
		panel3.setLayout(null);
		
		JLabel titleLabel = new JLabel("POSITION MENU");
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

		JLabel positionNameLabel3 = new JLabel("POSITION_NAME");
		positionNameLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		positionNameLabel3.setBounds(12, 174, 118, 15);
		panel3.add(positionNameLabel3);

		JLabel roleLabel3 = new JLabel("ROLE");
		roleLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		roleLabel3.setBounds(12, 205, 69, 15);
		panel3.add(roleLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(130, 140, 150, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);

		JTextField positionNameField3 = new JTextField();
		positionNameField3.setEditable(false);
		positionNameField3.setBounds(130, 171, 150, 21);
		positionNameField3.setColumns(10);
		map1.put(1, positionNameField3);
		panel3.add(positionNameField3);

		JTextField roleField3 = new JTextField();
		roleField3.setEditable(false);
		roleField3.setBounds(130, 202, 150, 21);
		roleField3.setColumns(10);
		map1.put(2, roleField3);
		panel3.add(roleField3);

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
		String[] header = { "seq", "position_name", "role" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<Position> list = getFindAll();
		String[][] content = new String[list.size()][3];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getPositionName());
			content[i][2] = String.valueOf(list.get(i).getRole());
		}

		return content;
	}

	private List<Position> getFindAll() {
		String positionName = positionNameField.getText();
		String role = roleField.getText();

		Position pos = new Position();
		pos.setPositionName(positionName.equals("") ? null : positionName);
		pos.setRole(role.equals("") ? null : role);

		return posSer.findAll(pos);
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Position inv = checkFields(status, pan1, editable);
		if (inv != null) {
//			inv.setInventoryDate(new Date());
//			System.out.println(inventorySer.insertOne(inv));
			return posSer.insertOne(inv);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		Position inv = checkFields(status, pan1, editable);
		if (inv != null) {
			return posSer.updateOne(inv);
		} else {
			return false;
		}
	}

	@Override
//	public boolean deleteOne(int seq) {
//		return posSer.deleteOne(seq);
//	}
	public boolean deleteOne(int seq) {
		boolean result = posSer.deleteOne(seq);
		if (result) {
			return true;
		} else {
			List<Position> posList = posSer.findAllByDeleteCondition(seq);

			if (posList == null || posList.isEmpty()) {
				JOptionPane.showMessageDialog(null, "delete disabled, you must make position backfill");
				return false;
			}
			String[] empId = new String[posList.size()];
			for (int i = 0; i < posList.size(); i++) {
				String id = posList.get(i).getPositionName();
				empId[i] = id;
			}

			String[] options = { "OK", "CANCEL" };
			JComboBox<String> posDeleteField4 = new JComboBox<>(empId);
			posDeleteField4.setSelectedIndex(0);
			int selection = JOptionPane.showOptionDialog(null, posDeleteField4, "select position backfill",
					JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

			if (selection == 0) {
				String name = posDeleteField4.getSelectedItem().toString();
				Position temp2 = posSer.findOneByName(name);
				Map<String, Integer> map = new HashMap<>();
				map.put("oldSeq", seq);
				map.put("newSeq", temp2.getSeq());
//				System.out.println(map);
				boolean finalResult = empSer.updateAllBySeq(map);
				if (finalResult) {
					boolean end = posSer.deleteOne(seq);
					if (end) {
						JOptionPane.showMessageDialog(null, "delete success");
						return true;
					} else {
						JOptionPane.showMessageDialog(null, "delete failed");
						return false;
					}
				} else {
					JOptionPane.showMessageDialog(null, "backfill failed");
					return false;
				}
			} else {
				JOptionPane.showMessageDialog(null, "delete canceled");
				return false;
			}
		}
	}

	private Position checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Position res = new Position();
		Map<Integer, JTextField> map1 = (Map<Integer, JTextField>) pan1[0];
		Map<Integer, Object[]> map2 = (Map<Integer, Object[]>) pan1[1];
		for (Integer mapKey : map1.keySet()) {
			for (int i : editable) {
				JTextField jf = map1.get(mapKey);
				String input = jf.getText();
				if (mapKey == i) {
					if ((i != 2 && input.trim().equals("")) || (i != 2 && input.equals(null))) {
						result = false;
					} else {
						switch (mapKey) {
						case 1:
							res.setPositionName(input);
							break;
						case 2:
							res.setRole(input.trim().equals("") || input.equals("null") ? null : input);
							break;
						}
					}
				} else {
					if (status.equals("update")) {
						switch (mapKey) {
						case 0:
							res.setSeq(Integer.parseInt(input));
							break;
						case 2:
							res.setRole(input.trim().equals("") || input.equals("null") ? null : input);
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
		return res;
	}
	
	@Override
	public int[] getEditable() {
		return new int[]{ 1,2 };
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
