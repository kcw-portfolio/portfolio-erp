package net.softsociety.kcw.service;

import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import net.softsociety.kcw.dao.ContactDAOImpl;
import net.softsociety.kcw.dao.InventoryDAOImpl;
import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.ContactJoin;
import net.softsociety.kcw.vo.EmployeeJoin;
import net.softsociety.kcw.vo.Inventory;

public class ContactService {

	ContactDAOImpl dao = new ContactDAOImpl();
	InventoryDAOImpl invDao = new InventoryDAOImpl();

	
	public List<Contact> findAll() {
		List<Contact> result = dao.findAll();
		return result;
	}

	
	public Contact findOne(int seq) {
		Contact result = dao.findOne(seq);
		return result;
	}

	
	public boolean insertOne(Contact contact) {
		boolean result = dao.insertOne(contact);
		return result;
	}

	
	public boolean updateOne(Contact contact) {
		boolean result = dao.updateOne(contact);
		return result;
	}

	
	public boolean deleteOne(int seq) {
		
		//inventory check
		List<Inventory> temp1 = invDao.findAllByContactSeq(seq);
		if(!temp1.isEmpty()) {
			JOptionPane.showMessageDialog(null, "you need backfill");
			return false;
		}
		boolean result = dao.deleteOne(seq);
		return result;
	}

	
	public List<ContactJoin> findJoinAll(ContactJoin contact) {
		List<ContactJoin> result = dao.findJoinAll(contact);
		return result;
	}

	
	public ContactJoin findJoinOne(int seq) {
		ContactJoin result = dao.findJoinOne(seq);
		return result;
	}

	public boolean updateAllBySeq(Map<String, Integer> map) {
		boolean result = dao.updateAllBySeq(map);
		return result;
	}

	public List<Contact> findAllByDeleteCondition(int seq) {
		List<Contact> result = dao.findAllByDeleteCondition(seq);
		return result;
	}

	public Contact findOneByCompanyName(String name) {
		Contact result = dao.findOneByCompanyName(name);
		return result;
	}

}
