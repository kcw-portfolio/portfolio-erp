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

import net.softsociety.kcw.service.ContactService;
import net.softsociety.kcw.service.EmployeeService;
import net.softsociety.kcw.service.InventoryService;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.ContactJoin;
import net.softsociety.kcw.vo.Employee;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class ContactCanvas implements CanvasHolder{

	public ContactCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private ContactService conSer = new ContactService();
	private InventoryService invSer = new InventoryService();

	private JPanel panel2;
	private JPanel panel3;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;
	
	private String[] resId;
	private String[] resSeqs;

	private JTextField companyNameField;
	private JTextField phoneNumField;
	private JTextField addressField;
	private JTextField employeeIdField;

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

		JLabel typeNameLabel = new JLabel("company_name");
		typeNameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		typeNameLabel.setBounds(10, 53, 100, 15);
		panel2.add(typeNameLabel);
		
		JLabel phoneNumLabel = new JLabel("phone_num");
		phoneNumLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		phoneNumLabel.setBounds(235, 53, 69, 15);
		panel2.add(phoneNumLabel);
		
		JLabel addressLabel = new JLabel("address");
		addressLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		addressLabel.setBounds(433, 53, 56, 15);
		panel2.add(addressLabel);
		
		JLabel employeeLabel = new JLabel("employee_id");
		employeeLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		employeeLabel.setBounds(10, 84, 98, 15);
		panel2.add(employeeLabel);
		
		companyNameField = new JTextField();
		companyNameField.setColumns(10);
		map3.put(0, companyNameField);
		companyNameField.setBounds(108, 50, 120, 21);
		panel2.add(companyNameField);
		
		phoneNumField = new JTextField();
		phoneNumField.setColumns(10);
		map3.put(1, phoneNumField);
		phoneNumField.setBounds(307, 50, 120, 21);
		panel2.add(phoneNumField);
		
		addressField = new JTextField();
		addressField.setColumns(10);
		map3.put(2, addressField);
		addressField.setBounds(483, 50, 120, 21);
		panel2.add(addressField);
		
		employeeIdField = new JTextField();
		employeeIdField.setColumns(10);
		map3.put(3, employeeIdField);
		employeeIdField.setBounds(108, 81, 120, 21);
		panel2.add(employeeIdField);

		return panel2;
	}

	@Override
	public JPanel makeIndividualSet() {
		panel3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel3.setBounds(37, 73, 292, 547);
		panel3.setLayout(null);
		
		JLabel titleLabel = new JLabel("CONTACT MENU");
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

		JLabel typeLabel3 = new JLabel("COMPANY_NAME");
		typeLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		typeLabel3.setBounds(12, 174, 118, 15);
		panel3.add(typeLabel3);
		
		JLabel phoneLabel3 = new JLabel("PHONE_NUM");
		phoneLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		phoneLabel3.setBounds(12, 205, 130, 15);
		panel3.add(phoneLabel3);
		
		JLabel addressLabel3 = new JLabel("ADDRESS");
		addressLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		addressLabel3.setBounds(12, 236, 69, 15);
		panel3.add(addressLabel3);
		
		JLabel employeeLabel3 = new JLabel("EMPLOYEE_ID");
		employeeLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		employeeLabel3.setBounds(12, 267, 130, 15);
		panel3.add(employeeLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(130, 140, 150, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);
		
		JTextField companyNameField3 = new JTextField();
		companyNameField3.setEditable(false);
		companyNameField3.setBounds(130, 171, 150, 21);
		companyNameField3.setColumns(10);
		map1.put(1, companyNameField3);
		panel3.add(companyNameField3);

		JTextField phoneNumField3 = new JTextField();
		phoneNumField3.setEditable(false);
		phoneNumField3.setBounds(130, 202, 150, 21);
		phoneNumField3.setColumns(10);
		map1.put(2, phoneNumField3);
		panel3.add(phoneNumField3);

		JTextField addressField3 = new JTextField();
		addressField3.setEditable(false);
		addressField3.setBounds(130, 233, 150, 21);
		addressField3.setColumns(10);
		map1.put(3, addressField3);
		panel3.add(addressField3);
		
//		JTextField employeeNameField3 = new JTextField();
//		employeeNameField3.setEditable(false);
//		employeeNameField3.setBounds(113, 264, 150, 21);
//		employeeNameField3.setColumns(10);
//		map1.put(4, employeeNameField3);
//		panel3.add(employeeNameField3);
		
		EmployeeService empSer = new EmployeeService();
		List<Employee> resList = empSer.findAllSecurity();
		resId = new String[resList.size() + 1];
		resSeqs = new String[resList.size() + 1];
		resId[0] = "";
		resSeqs[0] = "";
		for (int i = 0; i < resList.size(); i++) {
			String name = resList.get(i).getId();
			resId[i + 1] = name;
			resSeqs[i + 1] = String.valueOf(resList.get(i).getSeq()) + "," + name;
		}
		
		JComboBox<String> employeeIdField3 = new JComboBox<>(resId);
		map2.put(4, new Object[] { resSeqs, employeeIdField3 });
		employeeIdField3.setBounds(130, 264, 150, 21);
		panel3.add(employeeIdField3);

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
		String[] header = { "seq", "company_name", "phone_num", "address", "employee_id" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<ContactJoin> list = getFindAll();
		String[][] content = new String[list.size()][5];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getCompanyName());
			content[i][2] = String.valueOf(list.get(i).getPhoneNum());
			content[i][3] = String.valueOf(list.get(i).getAddress());
			content[i][4] = String.valueOf(list.get(i).getEmployeeId());
		}

		return content;
	}

	private List<ContactJoin> getFindAll() {
		String companyName = companyNameField.getText();
		String phoneNum = phoneNumField.getText();
		String address = addressField.getText();
		String employeeId = employeeIdField.getText();

		ContactJoin contact = new ContactJoin();
		contact.setCompanyName(companyName);
		contact.setPhoneNum(phoneNum);
		contact.setAddress(address);
		contact.setEmployeeId(employeeId);

		return conSer.findJoinAll(contact);
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Contact res = checkFields(status, pan1, editable);
		if (res != null) {
//			inv.setInventoryDate(new Date());
//			System.out.println(inventorySer.insertOne(inv));
			return conSer.insertOne(res);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		Contact res = checkFields(status, pan1, editable);
		if (res != null) {
			return conSer.updateOne(res);
		} else {
			return false;
		}
	}

	@Override
	public boolean deleteOne(int seq) {
		boolean result = conSer.deleteOne(seq);
		if (result) {
			return true;
		} else {
			List<Contact> conList = conSer.findAllByDeleteCondition(seq);

			if (conList == null || conList.isEmpty()) {
				JOptionPane.showMessageDialog(null, "delete disabled, you must make backfill");
				return false;
			}
			String[] empId = new String[conList.size()];
			for (int i = 0; i < conList.size(); i++) {
				String id = conList.get(i).getCompanyName();
				empId[i] = id;
			}

			String[] options = { "OK", "CANCEL" };
			JComboBox<String> conDeleteField4 = new JComboBox<>(empId);
			conDeleteField4.setSelectedIndex(0);
			int selection = JOptionPane.showOptionDialog(null, conDeleteField4, "select your backfill",
					JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

			if (selection == 0) {
				String name = conDeleteField4.getSelectedItem().toString();
				Contact temp2 = conSer.findOneByCompanyName(name);
				Map<String, Integer> map = new HashMap<>();
				map.put("oldSeq", seq);
				map.put("newSeq", temp2.getSeq());
				boolean finalResult = invSer.updateAllBySeq(map);
				if (finalResult) {
					boolean end = conSer.deleteOne(seq);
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
	
	private Contact checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Contact res = new Contact();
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
							res.setCompanyName(input);
							break;
						case 2:
							res.setPhoneNum(input);
							break;
						case 3:
							res.setAddress(input);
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
				case 4:
					res.setEmployeeSeq(seq);
				}
			}
		}

		if (!result) {
			JOptionPane.showMessageDialog(null, "field is empty");
			return null;
		}
		return res;
	}

	@Override
	public int[] getEditable() {
		return new int[]{ 1,2,3 };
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
