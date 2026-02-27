package outsidepack;

import specifier.accessSpecifier;

public class OutsideSpecifier extends accessSpecifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OutsideSpecifier c=new OutsideSpecifier();
		c.promethod();
		c.pubmethod();
		
		accessSpecifier d=new accessSpecifier();
		d.pubmethod();
		//d.promethod();doesn't by using parent side object

	}

}
