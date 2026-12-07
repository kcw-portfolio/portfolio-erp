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
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;

import net.softsociety.kcw.service.ContactService;
import net.softsociety.kcw.service.EmployeeService;
import net.softsociety.kcw.service.PositionService;
import net.softsociety.kcw.vo.Employee;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.Position;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class EmployeeCanvas implements CanvasHolder {

	public EmployeeCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private EmployeeService empSer = new EmployeeService();
	private ContactService conSer = new ContactService();

	private JPanel panel2;
	private JPanel panel3;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;

	private String[] resName;
	private String[] resSeqs;

	private JTextField idField;
	private JTextField nameField;
	private JTextField positionNameField;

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

		JLabel typeNameLabel = new JLabel("id");
		typeNameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		typeNameLabel.setBounds(15, 53, 30, 15);
		panel2.add(typeNameLabel);

		JLabel phoneNumLabel = new JLabel("name");
		phoneNumLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		phoneNumLabel.setBounds(179, 53, 49, 15);
		panel2.add(phoneNumLabel);

		JLabel addressLabel = new JLabel("position_name");
		addressLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		addressLabel.setBounds(376, 53, 92, 15);
		panel2.add(addressLabel);

		idField = new JTextField();
		idField.setColumns(10);
		map3.put(0, idField);
		idField.setBounds(47, 50, 120, 21);
		panel2.add(idField);

		nameField = new JTextField();
		nameField.setColumns(10);
		map3.put(1, nameField);
		nameField.setBounds(234, 50, 120, 21);
		panel2.add(nameField);

		positionNameField = new JTextField();
		positionNameField.setColumns(10);
		map3.put(2, positionNameField);
		positionNameField.setBounds(480, 50, 120, 21);
		panel2.add(positionNameField);

		return panel2;
	}

	@Override
	public JPanel makeIndividualSet() {
		panel3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel3.setBounds(37, 73, 292, 547);
		panel3.setLayout(null);

		JLabel titleLabel = new JLabel("EMPLOYEE MENU");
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

		JLabel typeLabel3 = new JLabel("ID");
		typeLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		typeLabel3.setBounds(12, 174, 69, 15);
		panel3.add(typeLabel3);

		JLabel passwordLabel3 = new JLabel("PASSWORD");
		passwordLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		passwordLabel3.setBounds(12, 205, 130, 15);
		panel3.add(passwordLabel3);

		JLabel passwordCheckLabel3 = new JLabel("PASSWORD_CHECK");
		passwordCheckLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		passwordCheckLabel3.setBounds(12, 236, 130, 15);
		panel3.add(passwordCheckLabel3);

		JLabel phoneLabel3 = new JLabel("NAME");
		phoneLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		phoneLabel3.setBounds(12, 267, 69, 15);
		panel3.add(phoneLabel3);

		JLabel addressLabel3 = new JLabel("POSITION_NAME");
		addressLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		addressLabel3.setBounds(12, 298, 118, 15);
		panel3.add(addressLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(150, 140, 130, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);

		JTextField idField3 = new JTextField();
		idField3.setEditable(false);
		idField3.setBounds(150, 171, 130, 21);
		idField3.setColumns(10);
		map1.put(1, idField3);
		panel3.add(idField3);

		JPasswordField passwordField3 = new JPasswordField();
		passwordField3.setEditable(false);
		passwordField3.setBounds(150, 202, 130, 21);
		passwordField3.setColumns(10);
		map1.put(2, passwordField3);
		panel3.add(passwordField3);

		JPasswordField passwordCheckField3 = new JPasswordField();
		passwordCheckField3.setEditable(false);
		passwordCheckField3.setBounds(150, 233, 130, 21);
		passwordCheckField3.setColumns(10);
		map1.put(3, passwordCheckField3);
		panel3.add(passwordCheckField3);

		JTextField nameField3 = new JTextField();
		nameField3.setEditable(false);
		nameField3.setBounds(150, 264, 130, 21);
		nameField3.setColumns(10);
		map1.put(4, nameField3);
		panel3.add(nameField3);

//		JTextField employeeNameField3 = new JTextField();
//		employeeNameField3.setEditable(false);
//		employeeNameField3.setBounds(113, 264, 150, 21);
//		employeeNameField3.setColumns(10);
//		map1.put(4, employeeNameField3);
//		panel3.add(employeeNameField3);

		PositionService posSer = new PositionService();
		List<Position> resList = posSer.findAll(null);
		resName = new String[resList.size() + 1];
		resSeqs = new String[resList.size() + 1];
		resName[0] = "";
		resSeqs[0] = "";
		for (int i = 0; i < resList.size(); i++) {
			String name = resList.get(i).getPositionName();
			resName[i + 1] = name;
			resSeqs[i + 1] = String.valueOf(resList.get(i).getSeq()) + "," + name;
		}

		JComboBox<String> positionNameField3 = new JComboBox<>(resName);
		map2.put(5, new Object[] { resSeqs, positionNameField3 });
		positionNameField3.setBounds(150, 295, 130, 21);
		panel3.add(positionNameField3);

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
		String[] header = { "seq", "id", "password", "password_check", "name", "position_name" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<EmployeeJoin> list = getFindAll();
		String[][] content = new String[list.size()][6];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getId());
			content[i][2] = String.valueOf(list.get(i).getPassword());
			content[i][3] = content[i][2];
			content[i][4] = String.valueOf(list.get(i).getName());
			content[i][5] = String.valueOf(list.get(i).getPositionName());
		}

		return content;
	}

	private List<EmployeeJoin> getFindAll() {

		String id = idField.getText();
		String name = nameField.getText();
		String positionName = positionNameField.getText();

		EmployeeJoin emp = new EmployeeJoin();
		emp.setId(id);
		emp.setName(name);
		emp.setPositionName(positionName);

		return empSer.findJoinAll(emp);
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Employee res = checkFields(status, pan1, editable);
		if (res != null) {
			return empSer.insertOne(res);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		Employee res = checkFields(status, pan1, editable);
		if (res != null) {
			return empSer.updateOne(res);
		} else {
			return false;
		}
	}

	@Override
	public boolean deleteOne(int seq) {
		boolean result = empSer.deleteOne(seq);
		if (result) {
			return true;
		} else {
			List<EmployeeJoin> empList = empSer.findAllByDeleteCondition(seq);

			if (empList == null || empList.isEmpty()) {
				JOptionPane.showMessageDialog(null, "delete disabled, you must make backfill");
				return false;
			}
			String[] empId = new String[empList.size()];
			for (int i = 0; i < empList.size(); i++) {
				String id = empList.get(i).getId();
				empId[i] = id;
			}

			String[] options = { "OK", "CANCEL" };
			JComboBox<String> empDeleteField4 = new JComboBox<>(empId);
			empDeleteField4.setSelectedIndex(0);
			int selection = JOptionPane.showOptionDialog(null, empDeleteField4, "select your backfill",
					JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

			if (selection == 0) {
				String id = empDeleteField4.getSelectedItem().toString();
				Employee temp2 = empSer.findOneById(id);
				Map<String, Integer> map = new HashMap<>();
				map.put("oldSeq", seq);
				map.put("newSeq", temp2.getSeq());
				boolean finalResult = conSer.updateAllBySeq(map);
				if (finalResult) {
					boolean end = empSer.deleteOne(seq);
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

	private Employee checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Employee res = new Employee();
		Map<Integer, JTextField> map1 = (Map<Integer, JTextField>) pan1[0];
		Map<Integer, Object[]> map2 = (Map<Integer, Object[]>) pan1[1];
		String pwdTemp = "";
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
							res.setId(input);
							break;
						case 2:
							pwdTemp = input;
							break;
						case 3:
							if (!pwdTemp.equals(input)) {
								JOptionPane.showMessageDialog(null, "password check is different");
								result = false;
							} else {
								res.setPassword(input);
							}
							break;
						case 4:
							res.setName(input);
							break;
						}
					}
				} else {
					if (status.equals("update")) {
						switch (mapKey) {
						case 0:
							res.setSeq(Integer.parseInt(input));
							break;
						}
					}
				}
			}
		}
		for (Integer mapKey : map2.keySet()) {
			String input = ((JComboBox<?>) map2.get(mapKey)[1]).getSelectedItem().toString();
			String[] seqs = (String[]) map2.get(mapKey)[0];
			int seq = 0;
			for (int i = 0; i < seqs.length; i++) {
				if (seqs[i].equals(""))
					continue;
				String[] temp = seqs[i].split(",");
				if (temp[1].equals(input)) {
					seq = Integer.parseInt(temp[0]);
				}
			}
			if (input.trim().equals("")) {
				result = false;
			} else {
				switch (mapKey) {
				case 5:
					res.setPositionSeq(seq);
				}
			}
		}

		if (!result) {
			JOptionPane.showMessageDialog(null, "field is invalidated");
			return null;
		}
		return res;
	}

	@Override
	public int[] getEditable() {
		return new int[] { 1, 2, 3, 4 };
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
