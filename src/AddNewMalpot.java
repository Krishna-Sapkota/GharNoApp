import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.GenericRawResults;
import com.nepali.converter.DateValidator;
import com.nepali.converter.EtoNConverter;
import com.nepali.converter.I18N;
import com.nepali.converter.NtoEConverter;
import com.nepali.converter.NumberConvert;
import com.nepali.converter.NumberValidator;


public class AddNewMalpot {
	DateValidator dv;
	NumberConvert nc;
	EtoNConverter eton;
	String malpottitle;
	
	JLabel ownerNameLabel;
	JLabel ownerAddress;
	
	JLabel iDLabel;
	JLabel dateLabel;
	JLabel slipNoLabel;
	JLabel wardNoLabel;
	JLabel mapNoLabel;
	JLabel plotNoLabel;
	JLabel areaLabel;
	JLabel amountLabel;
	JLabel dateFormat;
	
	
	
	
	JTextField iDField;
	JTextField dateField;
	JTextField slipNoField;
	JTextField wardNoField;
	JTextField mapNoField; 
	JTextField plotNoField; 
	JTextField areaField;
	JTextField amountField; 
	
	JButton okButton,cancelButton;
	
	JDialog dialog;
	JPanel newRecordPanel;
    JDialog parentFrame;
    
	I18N lang;
	
	
	Dao<Malpot,Long> malpotDao;
	Malpot malpot;
	PassBook pb;
	DBConnection vdcDatabase;
	private JPanel infoPanel;
	
	public AddNewMalpot(JDialog pFrame,PassBook pb){
		dialog=new JDialog(pFrame);
		this.parentFrame=pFrame;
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		malpot=new Malpot();
		this.pb=pb;
		dv=new DateValidator();
		nc=new NumberConvert();
	}
	
	public void initGUI() {
		// TODO Auto-generated method stub
		vdcDatabase=new DBConnection(VDCMain.databaseUrl);
        malpotDao=vdcDatabase.getMalpotDao();
        GenericRawResults<String[]> rawResults = null;
		try {
			rawResults = malpotDao.queryRaw(
					"select seq from sqlite_sequence where name="+"'"+"MALPOT"+"'" ); 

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
        //java.util.Date td=new java.util.Date();
        //java.sql.Date tdsql=new java.sql.Date(td.getTime());
		EtoNConverter nedate=new EtoNConverter();
        String todayNepaliDate=nedate.getTodayNepali().replace('/','-');
        

        
		malpottitle=lang.getUIName("malpottitle");
		ownerNameLabel=new JLabel(pb.getName());
		ownerAddress=new JLabel(pb.getAddress());
		
		infoPanel=new JPanel(new GridLayout(1,2,0,0));
		infoPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), lang.getUIName("nameaddtitle")));
		infoPanel.add(ownerNameLabel);
		infoPanel.add(ownerAddress);
		iDLabel=new JLabel(lang.getUIName("iDLabel"));
		dateLabel=new JLabel(lang.getUIName("dateLabel")+"  (yyyy/mm/dd)");
		slipNoLabel=new JLabel(lang.getUIName("slipNoLabel"));
		wardNoLabel=new JLabel(lang.getUIName("wardNoLabel"));
		mapNoLabel=new JLabel(lang.getUIName("mapNoLabel"));
		plotNoLabel=new JLabel(lang.getUIName("plotNoLabel"));
		areaLabel=new JLabel(lang.getUIName("areaLabel"));
		amountLabel=new JLabel(lang.getUIName("amountLabel"));
		dateFormat=new JLabel("YYYY/MM/DD");
       
		iDField=new JTextField(10);
		iDField.setEditable(false);
		iDField.setText(nc.getNString(String.valueOf(nextID)));
		dateField=new JTextField(40);
		dateField.setText(todayNepaliDate);
		slipNoField=new JTextField(40);
		wardNoField=new JTextField(40);
		mapNoField=new JTextField(40); 
		plotNoField=new JTextField(40); 
		areaField=new JTextField(40);
		amountField=new JTextField(40); 

		okButton=new JButton(lang.getUIName("okButton"));
		cancelButton=new JButton(lang.getUIName("cancelButton"));
		
		ButtonHandler handler=new ButtonHandler();
		okButton.addActionListener(handler);
		cancelButton.addActionListener(handler);
		
		newRecordPanel=new JPanel();
		newRecordPanel.setLayout(new GridLayout(8,2,0,4));
		newRecordPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), lang.getUIName("fieldstitle")));

		JPanel bp=new JPanel();
		bp.setLayout(new FlowLayout());

		bp.add(okButton);
		bp.add(cancelButton);
		
		newRecordPanel.add(iDLabel);
		newRecordPanel.add(iDField);
		newRecordPanel.add(dateLabel);
		newRecordPanel.add(dateField);
		newRecordPanel.add(slipNoLabel);
		newRecordPanel.add(slipNoField);
		newRecordPanel.add(wardNoLabel);
		newRecordPanel.add(wardNoField);
		newRecordPanel.add(mapNoLabel);
		newRecordPanel.add(mapNoField);
		newRecordPanel.add(plotNoLabel);
		newRecordPanel.add(plotNoField);
		newRecordPanel.add(areaLabel);
		newRecordPanel.add(areaField);
		newRecordPanel.add(amountLabel);
		newRecordPanel.add(amountField);
				
		Container c=dialog.getContentPane();
		c.add(infoPanel,BorderLayout.NORTH);
		c.add(newRecordPanel,BorderLayout.CENTER);
		c.add(bp,BorderLayout.SOUTH);
		
		dialog.setTitle(lang.getUIName("malpottitle"));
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
				
				String dateValue=dateField.getText().trim();
				String slipNoValue=slipNoField.getText().trim();
				String wardNoValue=wardNoField.getText().trim();
				String mapNoValue=mapNoField.getText().trim(); 
				String plotNoValue=plotNoField.getText().trim(); 
				String areaValue=areaField.getText().trim();
				String amountValue=amountField.getText().trim();
				if(dateValue.isEmpty()||slipNoValue.isEmpty()||wardNoValue.isEmpty()||mapNoValue.isEmpty()||plotNoValue.isEmpty()||areaValue.isEmpty()||amountValue.isEmpty()){
					JOptionPane.showMessageDialog(parentFrame,"Some field is missing","Empty field", JOptionPane.WARNING_MESSAGE);
					return;
				}
				if(!NumberValidator.isNumeric(nc.getEString(slipNoValue))){
					JOptionPane.showMessageDialog(parentFrame, "Slip no shuould be a number", "Input error", JOptionPane.ERROR_MESSAGE);
					slipNoField.requestFocus();
					return;
				}
				if(!NumberValidator.isNumeric(nc.getEString(wardNoValue))){
					JOptionPane.showMessageDialog(parentFrame, "Ward no shuould be a number", "Input error", JOptionPane.ERROR_MESSAGE);
					wardNoField.requestFocus();
					return;
				}
				if(!NumberValidator.isNumeric(nc.getEString(plotNoValue))){
					JOptionPane.showMessageDialog(parentFrame, "Plot no shuould be a number", "Input error", JOptionPane.ERROR_MESSAGE);
					plotNoField.requestFocus();
					return;
				}
				
				if(!NumberValidator.isNumeric(nc.getEString(amountValue))){
					JOptionPane.showMessageDialog(parentFrame, "Amount shuould be a number", "Input error", JOptionPane.ERROR_MESSAGE);
					amountField.requestFocus();
					return;
				}
				java.sql.Date inputDate=null;
				int op;
				//String cd=nc.getEString(dateField.getText());
				
				//System.out.println("converted"+cd1);
				
				String cd1=null;
				
				cd1=nc.getEString(dateField.getText());
						
				if (!dv.isThisDateValid(cd1, "yyyy/MM/dd")){
					op=JOptionPane.showConfirmDialog(parentFrame, "Date seems invalid Proceed Anyway?","Invalid Input",JOptionPane.YES_NO_OPTION);
					if (op!=JOptionPane.YES_OPTION)
						return;
				}
				NtoEConverter nedate=new NtoEConverter(cd1);
				inputDate=nedate.convert();
					
				
				malpot.setDate(inputDate);
				malpot.setPassBook(pb);
				malpot.setSlipNo(Integer.parseInt(slipNoField.getText()));
				malpot.setWardNo(Integer.parseInt(wardNoField.getText()));
				malpot.setMapNo(mapNoField.getText());
				malpot.setPlotNo(Long.parseLong(plotNoField.getText()));
				malpot.setArea(nc.getEString(areaField.getText()).replace('/', '-'));
				malpot.setAmount(Long.parseLong(amountField.getText()));
				
				
				
				try {
					malpotDao.create(malpot);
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
