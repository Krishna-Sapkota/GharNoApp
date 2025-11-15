import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.GenericRawResults;
import com.nepali.converter.I18N;
import com.nepali.converter.NumberConvert;
import com.nepali.converter.NumberValidator;


public class AddNewPass {
	String passtitle;
	JLabel iDLabel;
	JLabel nameLabel;
	JLabel sNameLabel;
	JLabel fNameLabel;
	JLabel gfNameLabel;
	JLabel addressLabel;
	JLabel citizenLabel;
	JLabel districtLabel;
	
	JTextField iDField;
	JTextField nameField;
	JTextField sNameField;
	JTextField fNameField;
	JTextField gfNameField; 
	JTextField addressField; 
	JTextField citizenField;
	JTextField districtField; 
	
	JButton okButton,cancelButton;
	
	JDialog dialog;
	JPanel newRecordPanel;
    JFrame parentFrame;
	I18N lang;
	
	
	Dao<PassBook,Long> passDao;
	PassBook passBook;
	DBConnection vdcDatabase;
	NumberConvert nc;
	public AddNewPass(JFrame pFrame){
		dialog=new JDialog(pFrame);
		this.parentFrame=pFrame;
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		passBook=new PassBook();
		nc=new NumberConvert();
	}

	public void initGUI() {
		// TODO Auto-generated method stub
		vdcDatabase=new DBConnection(VDCMain.databaseUrl);
        passDao=vdcDatabase.getPassDao();
        GenericRawResults<String[]> rawResults = null;
		try {
			rawResults = passDao.queryRaw(
			    "select seq from sqlite_sequence where name="+"'"+"PassBook"+"'"); 

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // there should be 1 result
        List<String[]> results = null;
		try {
			results = rawResults.getResults();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        // the results array should have 1 value
        java.util.Iterator<String[]> r=results.iterator();
        String str[]=null;
        int nextID;
        if(r.hasNext()){
        	str=(String[])r.next();
        	nextID=Integer.parseInt(str[0])+1;
        }
        
        else
        nextID=1;	
          	
         String sNextID=nc.getNString(String.valueOf(nextID));
        
        
        
		passtitle=lang.getUIName("passtitle");
		iDLabel=new JLabel(lang.getUIName("iDLabel"));
		nameLabel=new JLabel(lang.getUIName("nameLabel"));
		sNameLabel=new JLabel(lang.getUIName("sNameLabel"));
		iDLabel=new JLabel(lang.getUIName("iDLabel"));
		fNameLabel=new JLabel(lang.getUIName("fNameLabel"));
		gfNameLabel=new JLabel(lang.getUIName("gfNameLabel"));
		addressLabel=new JLabel(lang.getUIName("addressLabel"));
		citizenLabel=new JLabel(lang.getUIName("citizenLabel"));
		districtLabel=new JLabel(lang.getUIName("districtLabel"));
       
		iDField=new JTextField(10);
		iDField.setEditable(false);
		iDField.setText(String.valueOf(sNextID));
		nameField=new JTextField(40);
		sNameField=new JTextField(40);
		fNameField=new JTextField(40);
		gfNameField=new JTextField(40); 
		addressField=new JTextField(40); 
		citizenField=new JTextField(40);
		districtField=new JTextField(40); 

		okButton=new JButton(lang.getUIName("okButton"));
		cancelButton=new JButton(lang.getUIName("cancelButton"));
		
		ButtonHandler handler=new ButtonHandler();
		okButton.addActionListener(handler);
		cancelButton.addActionListener(handler);
		
		newRecordPanel=new JPanel();
		newRecordPanel.setLayout(new GridLayout(10,2,0,4));
		
		JPanel bp=new JPanel();
		bp.setLayout(new FlowLayout());

		bp.add(okButton);
		bp.add(cancelButton);
		
		newRecordPanel.add(iDLabel);
		newRecordPanel.add(iDField);
		newRecordPanel.add(nameLabel);
		newRecordPanel.add(nameField);
		newRecordPanel.add(sNameLabel);
		newRecordPanel.add(sNameField);
		newRecordPanel.add(fNameLabel);
		newRecordPanel.add(fNameField);
		newRecordPanel.add(gfNameLabel);
		newRecordPanel.add(gfNameField);
		newRecordPanel.add(addressLabel);
		newRecordPanel.add(addressField);
		newRecordPanel.add(citizenLabel);
		newRecordPanel.add(citizenField);
		newRecordPanel.add(districtLabel);
		newRecordPanel.add(districtField);
				
		Container c=dialog.getContentPane();
		c.add(newRecordPanel,BorderLayout.CENTER);
		c.add(bp,BorderLayout.SOUTH);
		
		dialog.setTitle(lang.getUIName("passtitle"));
		dialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
		dialog.setModal(true);
        dialog.pack();
        dialog.setSize(350,320);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setVisible(true);
	}
	
	class ButtonHandler implements ActionListener{
		public void actionPerformed(ActionEvent e){
			if(e.getSource()==okButton){
				String cin=citizenField.getText();
				if(!NumberValidator.isNumeric(cin)){
					JOptionPane.showMessageDialog(parentFrame, "CitizenShip number must be numeric value", "Input error", JOptionPane.ERROR_MESSAGE);
					citizenField.requestFocus();
					return;
				}
				
				passBook.setName(nameField.getText());
				passBook.setSpouseName(sNameField.getText());
				passBook.setFatherName(fNameField.getText());
				passBook.setGrandFName(gfNameField.getText()); 
				passBook.setAddress(addressField.getText()); 
				passBook.setCitizenshipNo(Integer.parseInt(citizenField.getText()));
				passBook.setDistrict(districtField.getText()); 
				try {
					passDao.create(passBook);
					JOptionPane.showMessageDialog(parentFrame, "Successfully added new record","Success Full",JOptionPane.INFORMATION_MESSAGE);
					dialog.dispose();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
					vdcDatabase.closeConnection();
			
			}
			else
			{
				vdcDatabase.closeConnection();
				dialog.dispose();
				
			}
				
		}
	}
	
}


