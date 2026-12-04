//task:suppose you have to find area for various shapes
//apply inheritence to print area for circle
//use encapsulation and access modifires
package N;
import java.util.*;
class shape{
	protected double pi=3.14;
class circle extends shape{
	int r;
	public double area (int r){
		return pi*r*r;
	}
}
public class testinh{
	public static void main(string args[]){
		scanner sc=new scanner(syestem.in);
		circle c=new circle();
		c.r=sc.nextlnt()
		system.out.println(c.area(o.r));
		
	
	
}}
