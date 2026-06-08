package qns20;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		EmpPojo p1= new EmpPojo(1, "rushi", 1000);
		EmpPojo p2= new EmpPojo(2, "xyz", 10000);
		EmpPojo p3= new EmpPojo(3, "lmn", 10000);
		
		List<EmpPojo> list=new ArrayList<EmpPojo>();
		list.add(p1);
		list.add(p2);
		list.add(p3);
		
		System.out.println(list);
		
		OpImp imp=new OpImp();
		imp.insertData(list);
		imp.show();
		imp.updateData(3, "jerry");
		imp.show();
		imp.deleteData(2);
		imp.show();
		imp.search(3);

	}

}
