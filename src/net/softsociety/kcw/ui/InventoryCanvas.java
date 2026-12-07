package net.softsociety.kcw.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;

import net.softsociety.kcw.dao.StorageDAOImpl;
import net.softsociety.kcw.service.ContactService;
import net.softsociety.kcw.service.InventoryService;
import net.softsociety.kcw.service.InventoryTypeService;
import net.softsociety.kcw.service.StorageService;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.Inventory;
import net.softsociety.kcw.vo.InventoryJoin;
import net.softsociety.kcw.vo.InventoryType;
import net.softsociety.kcw.vo.Storage;
import net.softsociety.kcw.vo.StorageChart;
import net.softsociety.kcw.vo.StorageJoin;
import net.softsociety.kcw.vo.UserInfo;
import net.sourceforge.jdatepicker.impl.JDatePanelImpl;
import net.sourceforge.jdatepicker.impl.JDatePickerImpl;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class InventoryCanvas implements CanvasHolder {

	public InventoryCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private InventoryService inventorySer = new InventoryService();
	private InventoryTypeService invtypeSer = new InventoryTypeService();
	private StorageService stoSer = new StorageService();
//	private PositionService posSer = new PositionService();
	
	StorageDAOImpl sto = new StorageDAOImpl();

	private JPanel panel2;
	private JPanel panel3;

	private UtilDateModel model1;
	private UtilDateModel model2;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;

//	private JButton uploadBut3;
	private JButton chartBut3;

	private JTextField materialField;
	private JTextField companyField;
	private JTextField employField;
	private JTextField writerField;

	private String[] invName;
	private String[] invSeqs;
//	private String[] camName;
	
	private List<JProgressBar> bars;

	private JComboBox<String> materialField3;

	private JComboBox<String> companyField3;
	private JComboBox<String> typeCombo3;

	private Map<Integer, JTextField> map1 = new HashMap<>();
	private Map<Integer, Object[]> map2 = new HashMap<>();
	private Map<Integer, JTextField> map3 = new HashMap<>();
	private Map<Integer, JComboBox<String>> map4 = new HashMap<>();
	private Map<Integer, UtilDateModel> map5 = new HashMap<>();

	private JScrollPane scrollPane;

	@Override
	public JPanel makeControlSet() {
		panel2.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel2.setBounds(339, 73, 611, 142);
		panel2.setLayout(null);

		model1 = new UtilDateModel();
		map5.put(0, model1);
		JDatePanelImpl datePanel1 = new JDatePanelImpl(model1);
		model2 = new UtilDateModel();
		map5.put(1, model2);
		JDatePanelImpl datePanel2 = new JDatePanelImpl(model2);

		JDatePickerImpl startDateField = new JDatePickerImpl(datePanel1);
		startDateField.setBounds(80, 50, 120, 30);
		panel2.add(startDateField);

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

		JLabel startDateLabel = new JLabel("start_date");
		startDateLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		startDateLabel.setBounds(10, 53, 69, 15);
		panel2.add(startDateLabel);

		JLabel materialLabel = new JLabel("material_name");
		materialLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		materialLabel.setBounds(10, 88, 91, 15);
		panel2.add(materialLabel);

		JLabel writerLabel = new JLabel("writer_id");
		writerLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		writerLabel.setBounds(10, 115, 100, 15);
		panel2.add(writerLabel);
		//
//		JLabel camLabel = new JLabel("cam_section");
//		camLabel.setFont(new Font("Arial", Font.PLAIN, 13));
//		camLabel.setBounds(205, 115, 100, 15);
//		panel2.add(camLabel);

		JDatePickerImpl endDateField = new JDatePickerImpl(datePanel2);
		endDateField.setBounds(262, 50, 120, 30);
		panel2.add(endDateField);

		JLabel endDateLabel = new JLabel("end_date");
		endDateLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		endDateLabel.setBounds(204, 53, 69, 15);
		panel2.add(endDateLabel);

		JLabel typeLabel = new JLabel("inventory_type");
		typeLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		typeLabel.setBounds(390, 53, 91, 15);
		panel2.add(typeLabel);

		JLabel companyLabel = new JLabel("company_name");
		companyLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		companyLabel.setBounds(205, 88, 100, 15);
		panel2.add(companyLabel);

		InventoryTypeService invSer = new InventoryTypeService();
		List<InventoryType> invList = invSer.findAll(null);
		invName = new String[invList.size() + 1];
		invSeqs = new String[invList.size() + 1];
		invName[0] = "";
		invSeqs[0] = "";
		for (int i = 0; i < invList.size(); i++) {
			String name = invList.get(i).getInventoryTypeName();
			invName[i + 1] = name;
			invSeqs[i + 1] = String.valueOf(invList.get(i).getSeq()) + "," + name;
		}

		typeCombo3 = new JComboBox<>(invName);
		typeCombo3.setBounds(482, 50, 120, 23);
		map4.put(2, typeCombo3);
		panel2.add(typeCombo3);

		JLabel employeeLabel = new JLabel("manager_id");
		employeeLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		employeeLabel.setBounds(404, 88, 100, 15);
		panel2.add(employeeLabel);

		employField = new JTextField();
		employField.setColumns(10);
		map3.put(5, employField);
		employField.setBounds(502, 85, 100, 21);
		panel2.add(employField);

		materialField = new JTextField();
		materialField.setColumns(10);
		map3.put(3, materialField);
		materialField.setBounds(99, 85, 100, 21);
		panel2.add(materialField);

		writerField = new JTextField();
		writerField.setColumns(10);
		map3.put(6, writerField);
		writerField.setBounds(99, 112, 100, 21);
		panel2.add(writerField);

		companyField = new JTextField();
		companyField.setColumns(10);
		map3.put(4, companyField);
		companyField.setBounds(300, 85, 100, 21);
		panel2.add(companyField);

		// check
//		CameraService camSer = new CameraService();
//		List<Camera> camList = camSer.findAll();
//		camName = new String[camList.size() + 1];
//		camName[0] = "";
//		for (int i = 0; i < camList.size(); i++) {
//			String name = camList.get(i).getUsage();
//			camName[i + 1] = name;
//		}
//
//		typeCombo3 = new JComboBox<>(camName);
//		typeCombo3.setBounds(299, 111, 120, 21);
//		panel2.add(typeCombo3);

		return panel2;
	}

	@Override
	public JPanel makeIndividualSet() {
		panel3.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel3.setBounds(37, 73, 292, 547);
		panel3.setLayout(null);

		makeChartPanel(false);

		JLabel titleLabel = new JLabel("INVENTORY MENU");
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setBounds(23, 20, 240, 35);
		panel3.add(titleLabel);

		// check!!
//		uploadBut3 = new JButton("UPLOAD CAM");
//		uploadBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 12));
//		uploadBut3.setBounds(23, 76, 100, 35);
//		panel3.add(uploadBut3);

		chartBut3 = new JButton("CHART");
		chartBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		chartBut3.setBounds(163, 76, 100, 35);
		panel3.add(chartBut3);

		insertBut3 = new JButton("INSERT");
		insertBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		insertBut3.setBounds(23, 129, 100, 35);
		panel3.add(insertBut3);

		updateBut3 = new JButton("UPDATE");
		updateBut3.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		updateBut3.setBounds(163, 129, 100, 35);
		panel3.add(updateBut3);

		executeBut = new JButton("EXECUTE");
		executeBut.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
		executeBut.setBounds(96, 484, 100, 35);
		panel3.add(executeBut);

		JLabel dateLabel3 = new JLabel("INVENTORY_DATE");
		dateLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		dateLabel3.setBounds(12, 224, 118, 15);
		panel3.add(dateLabel3);

		JLabel seqLabel3 = new JLabel("SEQ");
		seqLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		seqLabel3.setBounds(12, 193, 69, 15);
		panel3.add(seqLabel3);

		JLabel typeLabel3 = new JLabel("INVENTORY_TYPE");
		typeLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		typeLabel3.setBounds(12, 255, 118, 15);
		panel3.add(typeLabel3);

		JLabel amoutLabel3 = new JLabel("INVENTORY_AMOUNT");
		amoutLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		amoutLabel3.setBounds(12, 286, 139, 15);
		panel3.add(amoutLabel3);

		JLabel materialLabel3 = new JLabel("MATERIAL_NAME");
		materialLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		materialLabel3.setBounds(12, 317, 118, 15);
		panel3.add(materialLabel3);

		JLabel storageLabel3 = new JLabel("STORAGE_AMOUNT");
		storageLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		storageLabel3.setBounds(12, 348, 139, 15);
		panel3.add(storageLabel3);

		JLabel companyLabel3 = new JLabel("COMPANY_NAME");
		companyLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		companyLabel3.setBounds(12, 379, 128, 15);
		panel3.add(companyLabel3);

		JLabel employLabel3 = new JLabel("MANAGER_ID");
		employLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		employLabel3.setBounds(12, 410, 118, 15);
		panel3.add(employLabel3);

		JLabel writerLabel3 = new JLabel("WRITER_ID");
		writerLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		writerLabel3.setBounds(12, 441, 118, 15);
		panel3.add(writerLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(160, 190, 120, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);

		JTextField dateField3 = new JTextField();
		dateField3.setEditable(false);
		dateField3.setColumns(10);
		dateField3.setBounds(160, 221, 120, 21);
		map1.put(1, dateField3);
		panel3.add(dateField3);

		JComboBox<String> typeField3 = new JComboBox<>(invName);
		map2.put(2, new Object[] { invSeqs, typeField3 });
		typeField3.setBounds(160, 252, 120, 21);
		panel3.add(typeField3);

		JTextField amountField3 = new JTextField();
		amountField3.setEditable(false);
		amountField3.setColumns(10);
		amountField3.setBounds(160, 283, 120, 21);
		map1.put(3, amountField3);
		panel3.add(amountField3);

		StorageService stoSer = new StorageService();
		List<StorageJoin> matList = stoSer.findJoinAll(null);
		String[] matName = new String[matList.size() + 1];
		String[] matSeqs = new String[matList.size() + 1];
		matName[0] = "";
		matSeqs[0] = "";
		for (int i = 0; i < matList.size(); i++) {
			String name = matList.get(i).getMaterialName();
			matName[i + 1] = name;
			matSeqs[i + 1] = String.valueOf(matList.get(i).getSeq()) + "," + name;
		}
		materialField3 = new JComboBox<>(matName);
		materialField3.setBounds(160, 314, 120, 21);
		materialField3.setVisible(true);
		map2.put(4, new Object[] { matSeqs, materialField3 });
		panel3.add(materialField3);

		JTextField storageField3 = new JTextField();
		storageField3.setEditable(false);
		storageField3.setColumns(10);
		storageField3.setBounds(160, 345, 120, 21);
		map1.put(5, storageField3);
		panel3.add(storageField3);

		ContactService conSer = new ContactService();
		List<Contact> conList = conSer.findAll();
		String[] conName = new String[conList.size() + 1];
		String[] conSeqs = new String[conList.size() + 1];
		conName[0] = "";
		conSeqs[0] = "";
		for (int i = 0; i < conList.size(); i++) {
			String name = conList.get(i).getCompanyName();
			conName[i + 1] = name;
			conSeqs[i + 1] = String.valueOf(conList.get(i).getSeq()) + "," + name;
		}
		companyField3 = new JComboBox<>(conName);
		companyField3.setBounds(160, 376, 120, 21);
		map2.put(6, new Object[] { conSeqs, companyField3 });
		panel3.add(companyField3);

		JTextField employeeField3 = new JTextField();
		employeeField3.setEditable(false);
		employeeField3.setColumns(10);
		employeeField3.setBounds(160, 407, 120, 21);
		map1.put(7, employeeField3);
		panel3.add(employeeField3);

		JTextField writerField3 = new JTextField();
		writerField3.setEditable(false);
		writerField3.setColumns(10);
		writerField3.setBounds(160, 438, 120, 21);
		map1.put(8, writerField3);
		panel3.add(writerField3);

		ActionListener chartButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

//				List<StorageChart> chartList = sto.getStorageChart();
				List<StorageChart> lists = sto.getStorageChart();
				
				for(int i = 0; i < lists.size(); i++) {
					JProgressBar bar = bars.get(i);
					float percent = lists.get(i).getPercentage();
					bar.setValue((int) percent);
					bar.setString(percent + "%");
					bar.setStringPainted(true);
//					System.out.println("here");
				}
				
				scrollPane.setVisible(true);
			}
		};

		chartBut3.addActionListener(chartButtonListener);

		return panel3;
	}

	public void chartPanelVisible(boolean flag) {
		scrollPane.setVisible(flag);
	}

	public void makeChartPanel(boolean flags) {

		scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 183, 269, 280);
		scrollPane.setLayout(null);
//		scrollPane.setVisible(true);
		
		updateChart();

		scrollPane.addMouseMotionListener(new MouseAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				// mouse process blocked
			}
		});
		scrollPane.setVisible(false);
		panel3.add(scrollPane);

	}

	public void updateChart() {

		List<StorageChart> chartList = sto.getStorageChart();

		int firstLabelX = 15;
		int firstBarX = 120;
		int firstY = 12;
		
		bars = new ArrayList<>();

		for (StorageChart sc : chartList) {
			JLabel matNameLabel3 = new JLabel(sc.getMaterialName());
			matNameLabel3.setBounds(firstLabelX, firstY, 120, 20);
			matNameLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
			scrollPane.add(matNameLabel3);

			JProgressBar progress = new JProgressBar(JProgressBar.HORIZONTAL, 0, 100);
			progress.setBounds(firstBarX, firstY, 120, 20);
			float percent = sc.getPercentage();
			if (percent < 20) {
				progress.setForeground(Color.yellow);
			} else if (percent > 80) {
				progress.setForeground(Color.red);
			} else {
				progress.setForeground(Color.green);
			}
//			progress.setValue((int) percent);
//			progress.setString(percent + "%");
//			progress.setStringPainted(true);
			bars.add(progress);
			scrollPane.add(progress);
//			System.out.println("percentage" + percent);
			firstY += 25;
		}
		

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

	public List<InventoryJoin> getFindJoinAll(Object obj) {
		Date sDate = model1.getValue();
		Date eDate = model2.getValue();

		if (sDate == null && eDate != null) {
			model1.setDate(model2.getYear(), model2.getMonth(), model2.getDay());
			model1.setSelected(true);
		} else if (sDate != null && eDate == null) {
			model2.setDate(model1.getYear(), model1.getMonth(), model1.getDay());
			model2.setSelected(true);
		}

		sDate = model1.getValue();
		eDate = model2.getValue();

		String iType = typeCombo3.getSelectedItem().toString();
		String mat = materialField.getText();
		String com = companyField.getText();
		String emp = employField.getText();
		String writer = writerField.getText();

		InventoryJoin inventory = new InventoryJoin();
		inventory.setStartDate(sDate);
		inventory.setEndDate(eDate);
		inventory.setInventoryTypeName(iType.equals("") ? null : iType);
		inventory.setMaterialName(mat.equals("") ? null : mat);
		inventory.setContactCompanyName(com.equals("") ? null : com);
		inventory.setEmployeeId(emp.equals("") ? null : emp);
		inventory.setWriterId(writer.equals("") ? null : writer);

		return inventorySer.findJoinAll(obj == null ? null : inventory);
	}

	@Override
	public String[] getHeader() {
		String[] header = { "seq", "date", "type", "amount", "material", "storage", "company", "manager_id",
				"writer_id", "max", "min" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<InventoryJoin> list = getFindJoinAll(obj);
		String[][] content = new String[list.size()][11];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getInventoryDate());
			content[i][2] = String.valueOf(list.get(i).getInventoryTypeName());
			content[i][3] = String.valueOf(list.get(i).getInventoryAmount());
			content[i][4] = String.valueOf(list.get(i).getMaterialName());
			content[i][5] = String.valueOf(list.get(i).getStorageCurrAmount());
			content[i][6] = String.valueOf(list.get(i).getContactCompanyName());
			content[i][7] = String.valueOf(list.get(i).getEmployeeId());
			content[i][8] = String.valueOf(list.get(i).getWriterId());
			content[i][9] = String.valueOf(list.get(i).getStorageMaxAmount());
			content[i][10] = String.valueOf(list.get(i).getStorageMinAmount());
		}

		return content;
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Inventory inv = checkFields(status, pan1, editable);
		if (inv != null) {
			inv.setInventoryDate(new Date());
			inv.setWriterId(Canvas.userInfo.getId());

			Storage tempSto = stoSer.findOne(inv.getStorageSeq());
			InventoryType type = invtypeSer.findOne(inv.getInventoryTypeSeq());

			String realType = type.getInventoryTypeName();
			float realCur = tempSto.getCurrentAmount();
			float realMin = tempSto.getMinAmount();
			float realMax = tempSto.getMaxAmount();

			float value = inv.getInventoryAmount();

			if (realType.equals("carry_in")) {
				if (value < 0 || realMax < (realCur + value)) {
					JOptionPane.showMessageDialog(null, "carry in value digit invalid");
					return false;
				}
			}

			if (realType.equals("carry_out")) {
				if (value < 0 || realMin > (realCur - value)) {
					JOptionPane.showMessageDialog(null, "carry out value digit invalid");
					return false;
				}
			}

			return inventorySer.insertOne(inv);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		UserInfo emp = Canvas.userInfo;
		String writerId = emp.getId();
//		int posSeq = emp.getPositionSeq();
		String posName = emp.getPositionName();
//		String posName = posSer.findOne(posSeq).getPositionName();

		Inventory inv = checkFields(status, pan1, editable);
		if (inv != null) {

			inv.setInventoryDate(new Date());
			inv.setWriterId(emp.getId());

			Inventory origin = inventorySer.findOne(inv.getSeq());

//			System.out.println();
			if (!posName.equals("super-admin") && !posName.equals("high-admin")
					&& !writerId.equals(origin.getWriterId())) {
				JOptionPane.showMessageDialog(null, "this is not your property");
				return false;
			}

			Storage tempSto = stoSer.findOne(inv.getStorageSeq());
			InventoryType type = invtypeSer.findOne(inv.getInventoryTypeSeq());

//			String realType = type.getInventoryTypeName();
			String originType = type.getInventoryTypeName();
			String realType = invtypeSer.findOne(inv.getInventoryTypeSeq()).getInventoryTypeName();
			float realCur = tempSto.getCurrentAmount();
			float realMin = tempSto.getMinAmount();
			float realMax = tempSto.getMaxAmount();
			float frontValue = origin.getInventoryAmount();

			float value = inv.getInventoryAmount();

			if(originType.equals(realType)) {
				if (realType.equals("carry_in")) {
					if (value < 0 || realMax < (realCur - frontValue + value)) {
						JOptionPane.showMessageDialog(null, "carry in value digit invalid");
						return false;
					}
				}

				if (realType.equals("carry_out")) {
					if (value < 0 || realMin > (realCur + frontValue - value)) {
						JOptionPane.showMessageDialog(null, "carry out value digit invalid");
						return false;
					}
				}
			} else {
				//carry_out -> carry_in
				if (realType.equals("carry_in")) {
					if (value < 0 || realMax < (realCur + frontValue - value)) {
						JOptionPane.showMessageDialog(null, "carry in value digit invalid");
						return false;
					}
					inv.setInventoryAmount(frontValue - value);
				}

				//carry_in -> carry_out
				if (realType.equals("carry_out")) {
					if (value < 0 || realMin > (realCur - frontValue + value)) {
						JOptionPane.showMessageDialog(null, "carry out value digit invalid");
						return false;
					}
					inv.setInventoryAmount(- frontValue + value);
				}
			}


			return inventorySer.updateOne(inv);
		} else {
			return false;
		}
	}

	@Override
	public boolean deleteOne(int seq) {
		UserInfo emp = Canvas.userInfo;
		String writerId = emp.getId();
//		int posSeq = emp.getPositionSeq();
//		String posName = posSer.findOne(posSeq).getPositionName();
		String posName = emp.getPositionName();

		Inventory origin = inventorySer.findOne(seq);

		if (!posName.equals("super-admin") && !posName.equals("high-admin") && !writerId.equals(origin.getWriterId())) {
			JOptionPane.showMessageDialog(null, "this is not your property");
			return false;
		}

		Storage tempSto = stoSer.findOne(origin.getStorageSeq());
		InventoryType type = invtypeSer.findOne(origin.getInventoryTypeSeq());
		String realType = type.getInventoryTypeName();
		float realCur = tempSto.getCurrentAmount();
		float realMin = tempSto.getMinAmount();
		float realMax = tempSto.getMaxAmount();
		float frontValue = origin.getInventoryAmount();

		float value = origin.getInventoryAmount();

		int result = JOptionPane.showConfirmDialog(null, "if you delete this, storage value changes!", "CONFIRM",
				JOptionPane.YES_NO_OPTION);
		if (result == JOptionPane.CLOSED_OPTION) {
			JOptionPane.showMessageDialog(null, "delete canceled");
			return false;
		}
		if (result == JOptionPane.YES_OPTION) {
//			if(value > realCur) {
//				JOptionPane.showMessageDialog(null, "value is bigger the current Amount");
//				return false;
//			}
			if (realType.equals("carry_in")) {
				if (value < 0 || realMax < (realCur - frontValue + value)) {
					JOptionPane.showMessageDialog(null, "carry in value digit invalid");
					return false;
				} else {
					float temptot = tempSto.getCurrentAmount();
					tempSto.setCurrentAmount(temptot + value);
					stoSer.updateOne(tempSto);
				}
			}

			if (realType.equals("carry_out")) {
				if (value < 0 || realMin > (realCur + frontValue - value)) {
					JOptionPane.showMessageDialog(null, "carry out value digit invalid");
					return false;
				} else {
					float temptot = tempSto.getCurrentAmount();
					tempSto.setCurrentAmount(temptot - value);
					stoSer.updateOne(tempSto);
				}
			}
			boolean end = inventorySer.deleteOne(seq);
			if (end) {
				JOptionPane.showMessageDialog(null, "delete success");
				return true;
			} else {
				JOptionPane.showMessageDialog(null, "delete failed");
				return false;
			}
		}
		if (result == JOptionPane.NO_OPTION) {
			JOptionPane.showMessageDialog(null, "delete canceled");
			return false;
		}
		return false;
	}

	private Inventory checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Inventory inv = new Inventory();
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
						case 3:
							try {
								inv.setInventoryAmount(Integer.parseInt(input));
							} catch (NumberFormatException e) {
								JOptionPane.showMessageDialog(null, "field value is not number");
								jf.setText(null);
								result = false;
							}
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
				case 2:
					inv.setInventoryTypeSeq(seq);
				case 4:
					inv.setStorageSeq(seq);
				case 6:
					inv.setContactSeq(seq);
				}
			}
		}

		if (!result) {
			JOptionPane.showMessageDialog(null, "field is empty");
			return null;
		}
		return inv;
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
	public int[] getEditable() {
		return new int[] { 3 };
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
