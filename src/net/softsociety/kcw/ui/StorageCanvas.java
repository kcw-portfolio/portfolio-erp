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
import net.softsociety.kcw.service.PositionService;
import net.softsociety.kcw.service.StorageService;
import net.softsociety.kcw.vo.Material;
import net.softsociety.kcw.vo.Position;
import net.softsociety.kcw.vo.Storage;
import net.softsociety.kcw.vo.StorageJoin;
import net.sourceforge.jdatepicker.impl.UtilDateModel;

public class StorageCanvas implements CanvasHolder {

	public StorageCanvas(JPanel panel2, JPanel panel3) {
		this.panel2 = panel2;
		this.panel3 = panel3;
	}

	private StorageService stoSer = new StorageService();

	private JPanel panel2;
	private JPanel panel3;

	private JButton insertBut3;
	private JButton invinitbut;
	private JButton searchbut;
	private JButton deletebut3;
	private JButton updateBut3;
	private JButton executeBut;
	private JButton logbut3;
	
	private String[] matName;
	private String[] matSeqs;

	private JTextField materialNameField;
	
	JComboBox<String> materialNameField3;
	private JTextField materialTextField3;
	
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

		JLabel materialNameLabel = new JLabel("material_name");
		materialNameLabel.setFont(new Font("Arial", Font.PLAIN, 13));
		materialNameLabel.setBounds(12, 53, 100, 15);
		panel2.add(materialNameLabel);
		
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
		
		JLabel titleLabel = new JLabel("STORAGE MENU");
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

		JLabel materialNameLabel3 = new JLabel("MATERIAL_NAME");
		materialNameLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		materialNameLabel3.setBounds(12, 174, 130, 15);
		panel3.add(materialNameLabel3);
		
		JLabel currentAmountLabel3 = new JLabel("CURRENT_AMOUNT");
		currentAmountLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		currentAmountLabel3.setBounds(12, 205, 130, 15);
		panel3.add(currentAmountLabel3);

		JLabel minAmountLabel3 = new JLabel("MIN_AMOUNT");
		minAmountLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		minAmountLabel3.setBounds(12, 236, 130, 15);
		panel3.add(minAmountLabel3);
		
		JLabel maxAmountLabel3 = new JLabel("MAX_AMOUNT");
		maxAmountLabel3.setFont(new Font("Arial", Font.PLAIN, 13));
		maxAmountLabel3.setBounds(12, 267, 130, 15);
		panel3.add(maxAmountLabel3);

		JTextField seqField3 = new JTextField();
		seqField3.setEditable(false);
		seqField3.setBounds(140, 140, 140, 21);
		seqField3.setColumns(10);
		map1.put(0, seqField3);
		panel3.add(seqField3);
		
		MaterialService matSer = new MaterialService();
		List<Material> matList = matSer.findAllNoUse();
		matName = new String[matList.size() + 1];
		matSeqs = new String[matList.size() + 1];
		matName[0] = "";
		matSeqs[0] = "";
		for (int i = 0; i < matList.size(); i++) {
			String name = matList.get(i).getMaterialName();
			matName[i + 1] = name;
			matSeqs[i + 1] = String.valueOf(matList.get(i).getSeq()) + "," + name;
		}

		materialNameField3 = new JComboBox<>(matName);
		map2.put(1, new Object[] { matSeqs, materialNameField3 });
		materialNameField3.setBounds(140, 171, 140, 21);
		panel3.add(materialNameField3);
		

		materialTextField3 = new JTextField();
		materialTextField3.setEditable(false);
		materialTextField3.setColumns(10);
		materialTextField3.setBounds(140, 171, 140, 21);
		materialTextField3.setVisible(false);
		map1.put(1, materialTextField3);
		panel3.add(materialTextField3);
		
		JTextField currAmountField3 = new JTextField();
		currAmountField3.setEditable(false);
		currAmountField3.setBounds(140, 202, 140, 21);
		currAmountField3.setColumns(10);
		map1.put(2, currAmountField3);
		panel3.add(currAmountField3);
		
		JTextField minNameField3 = new JTextField();
		minNameField3.setEditable(false);
		minNameField3.setBounds(140, 233, 140, 21);
		minNameField3.setColumns(10);
		map1.put(3, minNameField3);
		panel3.add(minNameField3);
		
		JTextField maxNameField3 = new JTextField();
		maxNameField3.setEditable(false);
		maxNameField3.setBounds(140, 264, 140, 21);
		maxNameField3.setColumns(10);
		map1.put(4, maxNameField3);
		panel3.add(maxNameField3);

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
		String[] header = { "seq", "material_name", "current_amount", "min_amount", "max_amount" };
		return header;
	}

	@Override
	public Object[][] getContent(Object obj) {
		List<StorageJoin> list = getFindAll();
		String[][] content = new String[list.size()][5];
		for (int i = 0; i < list.size(); i++) {
			content[i][0] = String.valueOf(list.get(i).getSeq());
			content[i][1] = String.valueOf(list.get(i).getMaterialName());
			content[i][2] = String.valueOf(list.get(i).getCurrentAmount());
			content[i][3] = String.valueOf(list.get(i).getMinAmount());
			content[i][4] = String.valueOf(list.get(i).getMaxAmount());
		}

		return content;
	}
	
	public void displayToggle(boolean flag1, boolean flag2) {
		materialNameField3.setVisible(flag1);
		materialTextField3.setVisible(flag2);
	} 

	private List<StorageJoin> getFindAll() {
		String materialName = materialNameField.getText();

		StorageJoin res = new StorageJoin();
		res.setMaterialName(materialName.equals("") ? null : materialName);

		return stoSer.findJoinAll(res);
	}

	@Override
	public boolean insertOne(String status, Object[] pan1, int[] editable) {
		Storage res = checkFields(status, pan1, editable);
		if (res != null) {
			float min = res.getMinAmount();
			float max = res.getMaxAmount();
			if(min < 0 || min > 1000000000) {
				JOptionPane.showMessageDialog(null, "min value digit invalid");
				return false;
			}
			if(max < 0 && max > 1000000000) {
				JOptionPane.showMessageDialog(null, "max value digit invalid");
				return false;
			}
			if(min >= max) {
				JOptionPane.showMessageDialog(null, "min value can not bigger than max value");
				return false;
			}
			return stoSer.insertOne(res);
		} else {
			return false;
		}
	}

	@Override
	public boolean updateOne(String status, Object[] pan1, int[] editable) {
		Storage res = checkFields(status, pan1, editable);
		if (res != null) {
			Storage temp = stoSer.findOne(res.getSeq());
			float tempCur = temp.getCurrentAmount();
			
			float min = res.getMinAmount();
			float max = res.getMaxAmount();
			
			if(min < 0 || min > tempCur) {
				JOptionPane.showMessageDialog(null, "min value digit invalid");
				return false;
			}
			if(max < 0 && max > tempCur) {
				JOptionPane.showMessageDialog(null, "max value digit invalid");
				return false;
			}
			if(min >= max) {
				JOptionPane.showMessageDialog(null, "min value can not bigger than max value");
				return false;
			}
			return stoSer.updateOne(res);
		} else {
			return false;
		}
	}

	public boolean deleteOne(int seq) {
		int result = JOptionPane.showConfirmDialog(null, "if you delete storage, it causes inventory item delete!", "CONFIRM", JOptionPane.YES_NO_OPTION);
		if(result == JOptionPane.CLOSED_OPTION) {
			JOptionPane.showMessageDialog(null, "delete canceled");
			return false;
		}
		if(result == JOptionPane.YES_OPTION) {
			boolean end = stoSer.deleteOne(seq);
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
	
	
	private Storage checkFields(String status, Object[] pan1, int[] editable) {
		boolean result = true;
		Storage res = new Storage();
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
								res.setMinAmount(Long.parseLong(input));
							} catch (NumberFormatException e) {
								JOptionPane.showMessageDialog(null, "field value is not number");
								jf.setText(null);
								result = false;
							}
							break;
						case 4:
							try {
								res.setMaxAmount(Long.parseLong(input));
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
				case 1:
					res.setMaterialSeq(seq);
					break;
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
		return new int[]{ 3,4 };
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
