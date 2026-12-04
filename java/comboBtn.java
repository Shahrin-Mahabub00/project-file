package swingN;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import javax.swing.JCombox;
import javax.swing.JRadioButton;
public class ComboBtn{
JFrame fr;
ComboBtn(){
fr=new JFrame(title:"Combo boxes");
String d[]={"Bangladesh","India","USA","CHINA"};
JComBox cm=new JComboBox(d);
cm.setBounds(x:50,y:50,width:90,height:30);
fe.add(cm);fr.setLayout(null);
fr.setsize(width:500, heigth:500);
fr.setVisible(true);} 
public static void main(string[]args){
new comboBtn();//annoymous object
}}