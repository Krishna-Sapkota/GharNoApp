import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.beans.PropertyVetoException;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.nepali.converter.I18N;


public class AddNewGhar {
	JDesktopPane jdp;
	JInternalFrame addFrame;
	I18N lang;
	JPanel gharLineko;
	JPanel gharDineko;
	JPanel citizenInfoPanel;
	JPanel linekoFcolumn;
	JPanel linekoScolumn;
	
	JLabel gharNoLabel;
	JLabel wardNoLabel;
	JLabel tollLabel;
	JLabel gharKisimLabel;
	JLabel jaggaKisimLabel;
	JLabel dateLabel;
	JLabel gharMuliLabel;
	JLabel ageLabel;
	
	JLabel citizenNoLabel;
	JLabel issueDateLabel;
	JLabel districtLabel;
	
	JLabel fatherNameLabel;
	JLabel grandFatherLabel;
	JLabel currentAddLabel;
	JLabel permaAddLabel;
	JLabel phoneNoLabel;
	
	
	JTextField gharNoField;
	JTextField wardNoField;
	JTextField tollField;
	JTextField gharKisimField;
	JTextField jaggaKisimField;
	JTextField dateField;
	JTextField gharMuliField;
	JTextField ageField;
	
	JTextField citizenNoField;
	JTextField issueDateField;
	JTextField districtField;
	
	JTextField fatherNameField;
	JTextField grandFatherField;
	JTextField currentAddField;
	JTextField permaAddField;
	JTextField phoneNoField;
	
	
	public AddNewGhar(JFrame parentFrame){
		jdp=new JDesktopPane();
		parentFrame.add(jdp);
		addFrame=new JInternalFrame("Ghar number entry",true,true,true,true);
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		
		gharNoLabel=new JLabel(lang.getUIName("gharNoLabel"));
		wardNoLabel=new JLabel(lang.getUIName("wardNoLabel"));
		tollLabel=new JLabel(lang.getUIName("tollLabel"));
		gharKisimLabel=new JLabel(lang.getUIName("gharKisimLabel"));
		jaggaKisimLabel=new JLabel(lang.getUIName("jaggaKisimLabel"));
		dateLabel=new JLabel(lang.getUIName("dateLabel"));
		gharMuliLabel=new JLabel(lang.getUIName("gharMuliLabel"));
		ageLabel=new JLabel(lang.getUIName("ageLabel"));
		
		citizenNoLabel=new JLabel(lang.getUIName("citizenLabel"));
		issueDateLabel=new JLabel(lang.getUIName("issueDateLabel"));
		districtLabel=new JLabel(lang.getUIName("districtLabel"));
		
		fatherNameLabel=new JLabel(lang.getUIName("fNameLabel"));
		grandFatherLabel=new JLabel(lang.getUIName("gfNameLabel"));
		currentAddLabel=new JLabel(lang.getUIName("currentAddLabel"));
		permaAddLabel=new JLabel(lang.getUIName("permaAddLabel"));
		phoneNoLabel=new JLabel(lang.getUIName("phoneNoLabel"));
		
		gharNoField=new JTextField(10);
		wardNoField=new JTextField(10);
		tollField=new JTextField(40);
		gharKisimField=new JTextField(40);
		jaggaKisimField=new JTextField(40);
		dateField=new JTextField(40);
		gharMuliField=new JTextField(50);
		ageField=new JTextField(10);
		
		citizenNoField=new JTextField(15);
		issueDateField=new JTextField(40);
		districtField=new JTextField(40);
		
		fatherNameField=new JTextField(40);
		grandFatherField=new JTextField(40);
		currentAddField=new JTextField(40);
		permaAddField=new JTextField(40);
		phoneNoField=new JTextField(20);
		
		
		
		
		
		
 
	}
	
	public void initGUI(){
		jdp.add(addFrame);
		addFrame.pack();
		addFrame.setVisible(true);
		try {
			addFrame.setMaximum(true);
		} catch (PropertyVetoException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		//addFrame.setLayout(new GridLayout(1,1,0,4));
		addFrame.setLayout(new GridLayout(2,1));
		gharLineko=new JPanel();
		gharLineko.setLayout(new GridLayout(1,2,0,2));
		
		linekoFcolumn=new JPanel();
		linekoFcolumn.setLayout(new GridLayout(9,2,0,4));
		linekoScolumn=new JPanel();
		linekoScolumn.setLayout(new GridLayout(5,2,0,0));
		
		citizenInfoPanel=new JPanel();
		citizenInfoPanel.setLayout(new GridLayout(3,2));
		citizenInfoPanel.add(citizenNoLabel);
		citizenInfoPanel.add(citizenNoField);
		citizenInfoPanel.add(issueDateLabel);
		citizenInfoPanel.add(issueDateField);
		citizenInfoPanel.add(districtLabel);
		citizenInfoPanel.add(districtField);

		linekoFcolumn.add(gharNoLabel);
		linekoFcolumn.add(gharNoField);
		linekoFcolumn.add(wardNoLabel);
		linekoFcolumn.add(wardNoField);
		linekoFcolumn.add(tollLabel);
		linekoFcolumn.add(tollField);
		linekoFcolumn.add(gharKisimLabel);
		linekoFcolumn.add(gharKisimField);
		linekoFcolumn.add(jaggaKisimLabel);
		linekoFcolumn.add(jaggaKisimField);
		linekoFcolumn.add(dateLabel);
		linekoFcolumn.add(dateField);
		linekoFcolumn.add(gharMuliLabel);
		linekoFcolumn.add(gharMuliField);
		linekoFcolumn.add(ageLabel);
		linekoFcolumn.add(ageField);
		linekoFcolumn.add(citizenInfoPanel);
		linekoFcolumn.add(new JLabel("citizen info"));
		
		linekoScolumn.add(fatherNameLabel);
		linekoScolumn.add(fatherNameField);
		linekoScolumn.add(grandFatherLabel);
		linekoScolumn.add(grandFatherField);
		linekoScolumn.add(currentAddLabel);
		linekoScolumn.add(currentAddField);
		linekoScolumn.add(permaAddLabel);
		linekoScolumn.add(permaAddField);
		linekoScolumn.add(phoneNoLabel);
		linekoScolumn.add(phoneNoField);
		
		gharLineko.add(linekoFcolumn);
		gharLineko.add(linekoScolumn);
		
		addFrame.add(gharLineko);
		addFrame.add(new JPanel());
	}
	
}
