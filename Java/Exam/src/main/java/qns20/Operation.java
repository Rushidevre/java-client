package qns20;

import java.util.List;

public interface Operation {
	
	void insertData(List<EmpPojo> list );
	
	void updateData(int id,String name);
	
	void search(int id);
	
	void deleteData(int id);
	
	void show();

}
