package net.softsociety.kcw.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EtchedBorder;
import javax.swing.table.DefaultTableModel;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import net.softsociety.kcw.dao.LogDAOImpl;
import net.softsociety.kcw.service.EmployeeService;
import net.softsociety.kcw.vo.Log;
import net.softsociety.kcw.vo.UserInfo;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class Canvas {

	static Canvas instance = null;
	static JFrame frame;

	private static Timer timer = null;
	static UserInfo userInfo = null; // user info after login
	private static int count = 1800;
	private JTable table;

	private JPanel panel = new JPanel();
	private JPanel panel2 = new JPanel();
	private JPanel panel3 = new JPanel();

	private JPanel panel1;
	private JPanel panel4;

	private JButton outbut;

	// table y value down
	private boolean tableFlag = true;

	private List<JPanel> panels = new ArrayList<>();

	private String status = "select";

	private CanvasHolder ch = new InventoryCanvas(panel2, panel3);

	private LogDAOImpl log = new LogDAOImpl();

	private int[] editable = ch.getEditable();

	private Map<Integer, JTextField> map1 = ch.getMap1();
	private Map<Integer, Object[]> map2 = ch.getMap2();
	private Map<Integer, JTextField> map3 = ch.getMap3();
	private Map<Integer, JComboBox<String>> map4 = ch.getMap4();
	private Map<Integer, UtilDateModel> map5 = ch.getMap5();

	private Object[] pan1 = { map1, map2 };
	private Object[] pan2 = { map3, map4, map5 };

	private Canvas() {
		frame = new JFrame();
		basicCanvas();
		initCanvas();
	}

	private void basicCanvas() {
		frame.getContentPane().setFont(new Font("Arial", Font.PLAIN, 20));
		frame.setTitle("STOCK MANAGEMENT SYSTEM");
		frame.setBounds(100, 100, 1000, 700);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
	}

	public static Canvas getInstance() {
		if (instance == null) {
			instance = new Canvas();
		}
		return instance;
	}

	private void initCanvas() {
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setBounds(200, 185, 550, 250);
		panel.setLayout(null);

		JLabel lPwd = new JLabel("PASSWORD");
		lPwd.setBounds(92, 133, 119, 30);
		panel.add(lPwd);
		lPwd.setFont(new Font("Arial", Font.PLAIN, 18));

		JLabel lId = new JLabel("ID");
		lId.setBounds(180, 79, 24, 30);
		panel.add(lId);
		lId.setFont(new Font("Arial", Font.PLAIN, 18));
		lId.setLabelFor(lId);

		JTextField textId = new JTextField();
		textId.setFont(new Font("Arial", Font.PLAIN, 18));
		textId.setBounds(234, 79, 230, 30);
		panel.add(textId);
		textId.setColumns(10);

		JPasswordField textPwd = new JPasswordField();
		textPwd.setFont(new Font("Arial", Font.PLAIN, 18));
		lPwd.setLabelFor(textPwd);
		textPwd.setBounds(234, 133, 230, 30);
		panel.add(textPwd);
		textPwd.setColumns(10);

		JButton loginButton = new JButton("Login");
		loginButton.setFont(new Font("Arial", Font.PLAIN, 15));
		loginButton.setBounds(234, 190, 100, 30);
		panel.add(loginButton);

		JLabel loginTitle = new JLabel("Login Form");
		loginTitle.setFont(new Font("Arial", Font.PLAIN, 25));
		loginTitle.setBounds(213, 20, 144, 40);
		panel.add(loginTitle);

		ActionListener loginButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				realLogin(textId, textPwd);
			}
		};

		loginButton.addActionListener(loginButtonListener);

		frame.getContentPane().add(panel);
		
		textId.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_TAB) {
					textPwd.setFocusable(true);
				}
			}
		});

		textPwd.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					realLogin(textId, textPwd);
				}
			}
		});

//		panel.setFocusable(true);

		frame.setVisible(true);
	}

	private void realLogin(JTextField idField, JPasswordField pwdField) {
		String id = idField.getText();
		String pwd = String.valueOf(pwdField.getPassword());

		// check blank
		if (id.equals("") || pwd.equals("")) {
			JOptionPane.showMessageDialog(null, "id or password is null");
			return;
		}

		// go to login
		if (login(id, pwd)) {
			JOptionPane.showMessageDialog(null, "login success");
			log.insertOne(new Log(0, "login_success", userInfo.getSeq(), userInfo.getId(), new Date()));
			frame.remove(panel);
//			basicCanvas();
//			mainCanvas();
//			refresh();
			panel2 = new JPanel();
			panel3 = new JPanel();
			tableFlag = true;
			ch = new InventoryCanvas(panel2, panel3);
//			timer.cancel();
			menuChange();
		} else {
			JOptionPane.showMessageDialog(null, "login failed");
		}

		idField.setText(null);
		pwdField.setText(null);
	}

	private JTable makeTable(Object obj) {

		table = new JTable();

		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		String[] header = ch.getHeader();

		table.setModel(new DefaultTableModel(ch.getContent(obj), header) {
			private static final long serialVersionUID = 1L;

			public boolean isCellEditable(int row, int column) {
				return false;
			}
		});

		for (String str : header) {
			if (str.toLowerCase().contains("password")) {
				table.getColumn(str).setWidth(0);
				table.getColumn(str).setMinWidth(0);
				table.getColumn(str).setMaxWidth(0);
			}
		}

		return table;
	}

	private void setting() {
		map1 = ch.getMap1();
		map2 = ch.getMap2();
		map3 = ch.getMap3();
		map4 = ch.getMap4();
		map5 = ch.getMap5();

		pan1[0] = map1;
		pan1[1] = map2;
		pan2[0] = map3;
		pan2[1] = map4;
		pan2[2] = map5;
	}

	private void mainCanvas() {

		panel2 = ch.makeControlSet();
		frame.getContentPane().add(panel2);
		panels.add(panel2);

		String grant = userInfo.getPositionName();

		if (grant.equals("super-admin") || grant.equals("high-admin")) {
			ch.logToggle(true);
		}

		panel3 = ch.makeIndividualSet();

		frame.getContentPane().add(panel3);
		panels.add(panel3);

		panel1 = makeInitTableSet();
		panels.add(panel1);

		panel4 = makeButtonSet();
		frame.getContentPane().add(panel4);
		panels.add(panel4);

		frame.getContentPane().add(panel1);
		frame.getContentPane().add(panel2);
		frame.getContentPane().add(panel3);
		frame.getContentPane().add(panel4);

		setting();

		frame.setVisible(true);

		makeRowListener(table, panel1, pan1, editable);

		ActionListener searchButtonListener = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				status = "select";

				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}

				table = makeTable(new Object());

				JScrollPane scrollpane = new JScrollPane(table);
				scrollpane.setPreferredSize(new Dimension(600, 410));

				panel1.removeAll();
				panel1.add(scrollpane);

				refresh();

			}
		};

		ActionListener executeButtonListener = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				boolean result = false;
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}

				if (status.equals("select")) {
					JOptionPane.showMessageDialog(null, "select status can not excute");
					return;
				} else if (status.equals("insert")) {
					result = ch.insertOne(status, pan1, editable);
					if (result) {
						JOptionPane.showMessageDialog(null, "insert success");

						refreshTable(table, panel1, pan1, pan2, editable);
					} else {
						JOptionPane.showMessageDialog(null, "insert failed");
					}
//					}
				} else if (status.equals("update")) {
					result = ch.updateOne(status, pan1, editable);
					if (result) {
						JOptionPane.showMessageDialog(null, "update success");

						refreshTable(table, panel1, pan1, pan2, editable);
					} else {
						JOptionPane.showMessageDialog(null, "update failed");
					}
				}
			}
		};

		ActionListener insertButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				status = "insert";
				if (ch instanceof StorageCanvas) {
					((StorageCanvas) ch).displayToggle(true, false);
				}
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}
				refreshTable(table, panel1, pan1, pan2, editable);

			}
		};

		ActionListener updateButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				status = "update";
				if (ch instanceof StorageCanvas) {
					((StorageCanvas) ch).displayToggle(false, true);
				}
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}
				if (table.getSelectedRow() < 0) {
					JOptionPane.showMessageDialog(null, "select one table row");
				} else {
					disableFields(map1, map2, editable);
				}
			}
		};

		ActionListener deleteButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				status = "delete";
				if (ch instanceof StorageCanvas) {
					((StorageCanvas) ch).displayToggle(false, true);
				}
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}
				if (table.getSelectedRow() < 0) {
					JOptionPane.showMessageDialog(null, "select one table row");
				} else {
					boolean result = ch
							.deleteOne(Integer.parseInt(table.getValueAt(table.getSelectedRow(), 0).toString()));
					if (result) {
						JOptionPane.showMessageDialog(null, "delete one success");
						refreshTable(table, panel1, pan1, pan2, editable);
					} else {
						JOptionPane.showMessageDialog(null, "delete one failed");
					}
				}
			}
		};

		ActionListener logButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				List<Log> list = log.findAll();

				Date date = new Date();
				SimpleDateFormat form = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");

				Workbook workbook = new HSSFWorkbook();
				Sheet sheet = workbook.createSheet("STOCK_MANAGEMENT_LOG");
				int rowNo = 0;

				Row headerRow = sheet.createRow(rowNo++);
				headerRow.createCell(0).setCellValue("log_date");
				headerRow.createCell(1).setCellValue("user_seq");
				headerRow.createCell(2).setCellValue("user_id");
				headerRow.createCell(3).setCellValue("log_content");

				for (Log api : list) {
					Row row = sheet.createRow(rowNo++);
					row.createCell(0).setCellValue(form.format(api.getLogDate()));
					row.createCell(1).setCellValue(api.getUserSeq());
					row.createCell(2).setCellValue(api.getUserId());
					row.createCell(3).setCellValue(api.getLogContent());
				}

				String name = form.format(date);

				String path = "C:\\stock_management_log";
				File file = new File(path);
				file.mkdir();
				try {
					FileOutputStream fos = new FileOutputStream(file + file.separator + "log_" + name + ".xls");
					workbook.write(fos);
					fos.close();
					workbook.close();
					JOptionPane.showMessageDialog(null, "excel make success go to C:\\stock_management_log");
				} catch (IOException e1) {
					JOptionPane.showMessageDialog(null, "excel make failed");
				}

			}
		};

		ActionListener logoutButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}
				for (JPanel panel : panels) {
					frame.remove(panel);
				}
//				basicCanvas();
				initCanvas();
				refresh();
				JOptionPane.showMessageDialog(null, "session is closed");
				log.insertOne(new Log(0, "logout_success", userInfo.getSeq(), userInfo.getId(), new Date()));
				ch.logToggle(false);
				userInfo = null;
				timer.cancel();
				count = 1800;
			}
		};

		ActionListener initButtonListener = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				status = "select";
				if (ch instanceof StorageCanvas) {
					((StorageCanvas) ch).displayToggle(false, true);
				}
				if (ch instanceof InventoryCanvas) {
					((InventoryCanvas) ch).chartPanelVisible(false);
				}
				refreshTable(table, panel1, pan1, pan2, editable);

			}
		};

		ch.getDeletebut3().addActionListener(deleteButtonListener);
		ch.getUpdateBut3().addActionListener(updateButtonListener);
		ch.getExecuteBut().addActionListener(executeButtonListener);
		ch.getInsertBut3().addActionListener(insertButtonListener);
		ch.getInvinitbut().addActionListener(initButtonListener);
		ch.getSearchbut().addActionListener(searchButtonListener);
		ch.getLogbut3().addActionListener(logButtonListener);
		outbut.addActionListener(logoutButtonListener);

		timer(outbut, panels);
	}

	private JPanel makeInitTableSet() {
		panel1 = new JPanel();

		if (tableFlag) {
			panel1.setBounds(339, 220, 611, 420);
		} else {
			panel1.setBounds(339, 200, 611, 420);
		}
		table = makeTable(new Object());

		JScrollPane scrollpane = new JScrollPane(table);
		scrollpane.setPreferredSize(new Dimension(600, 410));

		panel1.add(scrollpane);
		return panel1;
	}

	private JPanel makeButtonSet() {
		String grant = userInfo.getPositionName();
		String[] role = userInfo.getRole().split(",");

		String[] posXY = { "12,10,100,35", "124,10,100,35", "236,10,100,35", "348,10,100,35", "460,10,100,35",
				"572,10,100,35", "684,10,100,35" };

		panel4 = new JPanel();
		panel4.setLayout(null);
		panel4.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel4.setBounds(37, 10, 913, 55);

		for (int i = 0; i < role.length; i++) {
			String[] ele = posXY[i].split(",");
			switch (role[i]) {
			case "employee":
				JButton employbut = new JButton("EMPLOYEE");
				employbut.setFont(new Font("Arial Narrow", Font.PLAIN, 14));
				employbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(employbut);

				ActionListener employeeButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new EmployeeCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				employbut.addActionListener(employeeButtonListener);
				break;
			case "position":
				JButton positbut = new JButton("POSITION");
				positbut.setFont(new Font("Arial Narrow", Font.PLAIN, 15));
				positbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(positbut);

				ActionListener positionButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new PositionCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				positbut.addActionListener(positionButtonListener);
				break;
			case "contact":
				JButton contbut = new JButton("CONTACT");
				contbut.setFont(new Font("Arial Narrow", Font.PLAIN, 15));
				contbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(contbut);

				ActionListener contactButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new ContactCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				contbut.addActionListener(contactButtonListener);
				break;
			case "inventory":
				JButton inventbut = new JButton("INVENTORY");
				inventbut.setFont(new Font("Arial Narrow", Font.PLAIN, 13));
				inventbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(inventbut);

				ActionListener inventoryButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = true;
						ch = new InventoryCanvas(panel2, panel3);
						timer.cancel();
						menuChange();

					}
				};

				inventbut.addActionListener(inventoryButtonListener);
				break;
			case "inventorytype":
				JButton inventtbut = new JButton("INVENTORYTYPE");
				inventtbut.setFont(new Font("Arial Narrow", Font.PLAIN, 9));
				inventtbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(inventtbut);

				ActionListener inventoryTypeButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new InventoryTypeCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				inventtbut.addActionListener(inventoryTypeButtonListener);
				break;
			case "material":
				JButton matbut = new JButton("MATERIAL");
				matbut.setFont(new Font("Arial Narrow", Font.PLAIN, 15));
				matbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(matbut);

				ActionListener materialButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new MaterialCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				matbut.addActionListener(materialButtonListener);
				break;
			case "storage":
				JButton storbut = new JButton("STORAGE");
				storbut.setFont(new Font("Arial Narrow", Font.PLAIN, 15));
				storbut.setBounds(Integer.parseInt(ele[0]), Integer.parseInt(ele[1]), Integer.parseInt(ele[2]),
						Integer.parseInt(ele[3]));
				panel4.add(storbut);

				ActionListener storageButtonListener = new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						panel2 = new JPanel();
						panel3 = new JPanel();
						tableFlag = false;
						ch = new StorageCanvas(panel2, panel3);
						timer.cancel();
						menuChange();
					}
				};

				storbut.addActionListener(storageButtonListener);
				break;
			}
		}

		outbut = new JButton("LOGOUT");
		outbut.setFont(new Font("Arial Narrow", Font.PLAIN, 11));
		outbut.setBackground(new Color(255, 0, 0));
		outbut.setBounds(796, 10, 100, 35);
		panel4.add(outbut);

		return panel4;
	}

	private void disableFields(Map<Integer, JTextField> map1, Map<Integer, Object[]> map2, int[] editable) {
		for (Integer mapKey : map1.keySet()) {
			JTextField tf = map1.get(mapKey);
			if (status.equals("insert") || status.equals("select") || status.equals("delete"))
				tf.setText(null);
			if (editable != null) {
				for (int i : editable) {
					if (mapKey == i) {
						if (status.equals("insert") || status.equals("update")) {
							tf.setEditable(true);
						} else {
							tf.setEditable(false);
						}
					}
				}
			}
		}

		for (Integer mapKey : map2.keySet()) {
			JComboBox<?> cb = ((JComboBox<?>) map2.get(mapKey)[1]);
			if (status.equals("insert") || status.equals("select") || status.equals("delete"))
				cb.setSelectedItem("");
			if (editable != null) {
				for (int i : editable) {
					if (mapKey == i) {
						if (status.equals("insert") || status.equals("update")) {
							cb.setEditable(true);
						} else {
							cb.setEditable(false);
						}
					}
				}
			}
		}
	}

	private void refreshTable(JTable table, JPanel pane, Object[] pan1, Object[] pan2, int[] editable) {
		table.clearSelection();

		Map<Integer, JTextField> map1 = (Map<Integer, JTextField>) pan1[0];
		Map<Integer, Object[]> map2 = (Map<Integer, Object[]>) pan1[1];
		Map<Integer, JTextField> map3 = (Map<Integer, JTextField>) pan2[0];
		Map<Integer, JComboBox<String>> map4 = (Map<Integer, JComboBox<String>>) pan2[1];
		Map<Integer, UtilDateModel> map5 = (Map<Integer, UtilDateModel>) pan2[2];

		disableFields(map1, map2, editable);

		if (status.equals("insert") || status.equals("select") || status.equals("delete")) {
			for (Integer mapKey : map3.keySet()) {
				map3.get(mapKey).setText(null);
			}

			for (Integer mapKey : map4.keySet()) {
				map4.get(mapKey).setSelectedItem("");
			}

			for (Integer mapKey : map5.keySet()) {
				map5.get(mapKey).setSelected(false);
			}
		}

		table = makeTable(null);
		makeRowListener(table, pane, pan1, editable);

		JScrollPane scrollpane = new JScrollPane(table);
		scrollpane.setPreferredSize(new Dimension(600, 410));

		pane.removeAll();
		pane.add(scrollpane);

		refresh();
	}

	private void makeRowListener(JTable table, JPanel panel, Object[] pan1, int[] editable) {
		Map<Integer, JTextField> map1 = (Map<Integer, JTextField>) pan1[0];
		Map<Integer, Object[]> map2 = (Map<Integer, Object[]>) pan1[1];

		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 1) {
					status = "select";
					if (ch instanceof StorageCanvas) {
						((StorageCanvas) ch).displayToggle(false, true);
					}
					if (ch instanceof InventoryCanvas) {
						((InventoryCanvas) ch).chartPanelVisible(false);
					}
					disableFields(map1, map2, editable);
					for (Integer mapKey : map1.keySet()) {
						map1.get(mapKey).setText(table.getValueAt(table.getSelectedRow(), mapKey).toString());
					}
					for (Integer mapKey : map2.keySet()) {
						((JComboBox<?>) map2.get(mapKey)[1])
								.setSelectedItem(table.getValueAt(table.getSelectedRow(), mapKey).toString());
					}
				}
			}
		});
	}

	private boolean login(String id, String pwd) {
		boolean result = false;
		EmployeeService empService = new EmployeeService();
		UserInfo emp = empService.findOneUserInfo(id, pwd);
		if (emp != null) {
			userInfo = emp;
			result = true;
		}
		return result;
	}

	private void timer(JButton outbut, List<JPanel> panels) {
		timer = new Timer();
		TimerTask task1 = new TimerTask() {
			@Override
			public void run() {
				if (count > 0) {
					String digit = new SimpleDateFormat("mm:ss").format(new Date(count * 1000L));

					outbut.setText("LOGOUT " + digit);
					count--;
				} else {
					if (ch instanceof InventoryCanvas) {
						((InventoryCanvas) ch).chartPanelVisible(false);
					}
					for (JPanel panel : panels) {
						frame.remove(panel);
					}
					log.insertOne(new Log(0, "logout_success", userInfo.getSeq(), userInfo.getId(), new Date()));
//					basicCanvas(); //v
					initCanvas();
					refresh();
					ch.logToggle(false);
					userInfo = null;
					JOptionPane.showMessageDialog(null, "session is closed");
					timer.cancel();
					count = 1800;
				}
			}
		};
		timer.schedule(task1, 0, 1000); // 1초마다

	}

	private void refresh() {
		frame.revalidate();
		frame.repaint();
	}

	private void menuChange() {
		for (JPanel panel : panels) {
			frame.remove(panel);
		}

		editable = ch.getEditable();

//		basicCanvas();
		mainCanvas();
		refresh();
	}

}
