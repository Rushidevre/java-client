package qns20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OpImp implements Operation{
	
	List<EmpPojo> db= new ArrayList<EmpPojo>();
	

	@Override
	public void insertData(List<EmpPojo> list) {
		db.addAll(list);
		System.out.println("data inserted...");
				
	}

	@Override
	public void updateData(int id, String name) {
		Iterator<EmpPojo> iterator=db.iterator();
		while (iterator.hasNext()) {
			EmpPojo empPojo = iterator.next();
			if (empPojo.getId()==id) {
				empPojo.setName(name);
				System.out.println("updated...");
				
			}
			
		}
		
	}

	@Override
	public void search(int id) {
		Iterator<EmpPojo> iterator=db.iterator();
		while (iterator.hasNext()) {
			EmpPojo empPojo =iterator.next();
			if (empPojo.getId()==id) {
				System.out.println(empPojo);
				System.out.println("found");
			}
			
		}
		
	}

	@Override
	public void deleteData(int id) {
		Iterator<EmpPojo> iterator=db.iterator();
		while (iterator.hasNext()) {
			EmpPojo empPojo = iterator.next();
			if (empPojo.getId()==id) {
				iterator.remove();
				System.out.println("deleted...");
			}
			
		}
		
	}

	@Override
	public void show() {
		Iterator<EmpPojo> iterator=db.iterator();
		while (iterator.hasNext()) {
			EmpPojo empPojo = iterator.next();
			System.out.println(empPojo);
			
		}
	}

	
	
}
