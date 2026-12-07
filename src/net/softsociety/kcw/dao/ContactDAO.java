package net.softsociety.kcw.dao;

import java.util.List;
import java.util.Map;

import net.softsociety.kcw.vo.Contact;
import net.softsociety.kcw.vo.ContactJoin;
import net.softsociety.kcw.vo.EmployeeJoin;

public interface ContactDAO {

	public List<Contact> findAll();
	public Contact findOne(int seq);
	public boolean insertOne(Contact contact);
	public boolean updateOne(Contact contact);
	public boolean deleteOne(int seq);
	public List<ContactJoin> findJoinAll(ContactJoin contact);
	public ContactJoin findJoinOne(int seq);
	public List<Contact> findAllByEmployeeSeq(int seq);
	public boolean updateById(String id);
	public boolean updateAllBySeq(Map<String, Integer> map);
	public List<Contact> findAllByDeleteCondition(int seq);
	public Contact findOneByCompanyName(String name);
}
