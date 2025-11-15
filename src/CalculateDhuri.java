import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.print.PrinterException;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.GenericRawResults;
import com.nepali.converter.DateValidator;
import com.nepali.converter.EtoNConverter;
import com.nepali.converter.I18N;
import com.nepali.converter.NtoEConverter;
import com.nepali.converter.NumberConvert;


public class CalculateDhuri {
	
	
	JDialog dialog;
	
	JPanel searchUI;
	JPanel printPanel;
	JPanel tPanel;
	JLabel searchLabel;
	JLabel searchDateLabel;
	JLabel fromLabel;
	JLabel toLabel;
	JLabel fiscalYearLabel;
	JTextField fromField;
	JTextField toField;
	
	JComboBox<Object> fiscalYearList;
	JTextField searchIDField;
	JButton searchButton;
	JButton fiscalSearchButton;
	JButton printButton;
	DefaultTableModel model; 
	JTable table;
	JTable ftable;
	DefaultTableModel fmodel;
	String oldValue;
	
	boolean[][] editable_cells; // 2d array to represent rows and columns
	int selectedTableRow;
	int selectedTableColumn;
	int listRange;
	
	
	
	
	String col[];
	
	
	DBConnection vdcDatabase;
	NumberConvert nc;
	Dao<Malpot,Long> malpotDao;
	I18N lang;
	
	JFrame parentFrame;
    PassBook passBook;
    Malpot malpot;
    EtoNConverter eton;
    String queryString;
    String tableName;
    GenericRawResults<String[]> rawResults = null;
    String dBColNames[];
    int tRowCount;
    int columnInNepali[];
    int dateColumn=1;
    int amountColumn=5;
    String[] cols;
    String[] yearList;
    String[] sumRow;
    String dbcols;
    
	public CalculateDhuri(JFrame pFrame,String tableName,String[] dBColNames,int[] colInNepali,String[] cols){
		this.parentFrame=pFrame;
		dialog=new JDialog(parentFrame);
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		eton=new EtoNConverter();
		this.dBColNames=dBColNames;
		this.tableName=tableName;
		this.columnInNepali=colInNepali;
		this.cols=cols;
		malpot=new Malpot();
		tRowCount=0;
	}
		
	
	public void initGUI(){
		vdcDatabase=new DBConnection(VDCMain.databaseUrl);
		nc=new NumberConvert();
        malpotDao=vdcDatabase.getMalpotDao();
        dbcols=null;
		for(int i=0;i<dBColNames.length;i++){
			if(i==0)
			dbcols=dBColNames[i];
			else
				dbcols=dbcols+","+dBColNames[i];
		}
        String qs = null;
		qs="Select "+dbcols+" from "+tableName;
		setQuery(qs);
		

		
		
        
		List<String []>results=this.getResults();
		
		
		searchDateLabel=new JLabel(lang.getUIName("searchDateLabel"));
		fromLabel=new JLabel(lang.getUIName("fromLabel"));
		toLabel=new JLabel(lang.getUIName("toLabel"));
		fiscalYearLabel=new JLabel(lang.getUIName("fiscalYearLabel"));
        fiscalYearLabel.setFont(fiscalYearLabel.getFont().deriveFont(16f));

		fromField=new JTextField(20);
		toField=new JTextField(20);
		//searchLabel=new JLabel(lang.getUIName("search"));
		String [] fiscalYears=getFiscalYears();
		if(fiscalYears==null)
			fiscalYears=new String[1];
		fiscalYearList=new JComboBox<Object>(fiscalYears);
		searchIDField=new JTextField(20);
		searchIDField.addActionListener(new Handler());
		fromField.addKeyListener(new Handler());
		toField.addKeyListener(new Handler());
		searchButton=new JButton(lang.getUIName("search"));
		fiscalSearchButton=new JButton(lang.getUIName("search"));
		searchButton.addActionListener(new Handler());
		fiscalSearchButton.addActionListener(new Handler());
		printButton=new JButton(lang.getUIName("print"));
		printButton.addActionListener(new Handler());
		fiscalYearList.setMaximumRowCount(listRange);
		//fiscalYearList.setSelectedIndex(1);
		 fiscalYearList.setFont(fiscalYearList.getFont().deriveFont(16f));
		
		searchUI=new JPanel();
		printPanel=new JPanel();
		tPanel=new JPanel();
		tPanel.setLayout(new BorderLayout());
		printPanel.setLayout(new FlowLayout());
		printPanel.add(printButton);
		searchUI.setLayout(new FlowLayout());
		
		//searchUI.add(searchLabel);
		searchUI.add(searchDateLabel);
		searchUI.add(fromField);
		searchUI.add(fromLabel);
		searchUI.add(toField);
		searchUI.add(toLabel);
		searchUI.add(searchButton);
		searchUI.setBorder(BorderFactory.createTitledBorder(lang.getUIName("search")));
        model = new DefaultTableModel(cols,0);	
        fmodel=new DefaultTableModel(cols,0);
      
        
        
    
        
        
        
        
        
        updateTableView(results);
        this.editable_cells = new boolean[tRowCount][cols.length];
        ftable=new JTable(fmodel);
		table=new JTable(model){
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;
			@Override 
			public boolean isCellEditable(int row, int column){
			if (column==0)
				return false;
		       return editable_cells[row][column];
			}
			@Override
			public void changeSelection(int row, int column, boolean toggle, boolean extend)
				{
					super.changeSelection(row, column, toggle, extend);
					
					if (editCellAt(row, column))
						{
							Component editor = getEditorComponent();
							editor.requestFocusInWindow();
						}
				}
			
			
			
		};	
		table.setAutoCreateRowSorter(true);
		
		
		table.getColumnModel().getColumn(0).setPreferredWidth(10);
		table.getColumnModel().getColumn(3).setPreferredWidth(10);
		
		table.setRowHeight(25);
		ftable.setRowHeight(25);
			
		JScrollPane	pane = new JScrollPane(table);
		JPanel fiscalUI=new JPanel(new FlowLayout());
		fiscalUI.add(fiscalYearLabel);
		fiscalUI.add(fiscalYearList);
		fiscalUI.add(fiscalSearchButton);
		tPanel.add(fiscalUI,BorderLayout.NORTH);
		tPanel.add(pane,BorderLayout.CENTER);
		tPanel.add(ftable,BorderLayout.SOUTH);
		
		pane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),lang.getUIName("malpotlisttitle"),TitledBorder.CENTER,TitledBorder.CENTER));
		Container c=dialog.getContentPane();
		

        table.setFont(table.getFont().deriveFont(16f));
        ftable.setFont(table.getFont().deriveFont(16f));
		c.add(searchUI,BorderLayout.NORTH);
		c.add(tPanel,BorderLayout.CENTER);
		
		c.add(printPanel,BorderLayout.SOUTH);
		
		
		dialog.setTitle(lang.getUIName("dhuriCalTitle"));
		dialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
		dialog.setModal(true);
        dialog.pack();
        dialog.setSize(930,500);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setVisible(true);
		
	}
	

	public java.sql.Date getOnlyDate(String dateString) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");      
	    java.util.Date dateWithoutTime=null;
		try {
			dateWithoutTime = sdf.parse(dateString);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    //method 2
	    Calendar cal = Calendar.getInstance();
	    cal.set(Calendar.HOUR_OF_DAY, 0);
	    cal.set(Calendar.MINUTE, 0);
	    cal.set(Calendar.SECOND, 0);
	    cal.set(Calendar.MILLISECOND, 0);
	    cal.setTime(dateWithoutTime);
	    dateWithoutTime = cal.getTime();
	    java.sql.Date dwt=new Date(dateWithoutTime.getTime());
	    return dwt;
	}


	public void setQuery(String query) {
		// TODO Auto-generated method stub
		this.queryString=query;
	}
	
	public List<String[]> getResults(){
		try {
			rawResults = malpotDao.queryRaw(queryString); 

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
		return results;
	}

	
	/*public void updateTableByFieldValue(){
		
		String qid=null;
		String searchField=getSearchField();
		String qs="Select "+dbcols+" from "+tableName+ " where Id="+pId;;

		setQuery(qs);
		List<String []>results=getResults();
        updateTableView(results);
	}*/
	public void updateTableView(List<String[]> results){
		long totalAmount=0;
		model.setRowCount(0);
		fmodel.setRowCount(0);
		tRowCount=0;
		Iterator<String[]> rowsList=results.iterator();
		while(rowsList.hasNext()){
			String row[]=rowsList.next();
			for(int i=0;i<columnInNepali.length;i++)
			row[columnInNepali[i]]=nc.getNString(row[columnInNepali[i]]);
			row[dateColumn]=getOnlyDate(row[dateColumn]).toString();
		
			EtoNConverter en=new EtoNConverter(nc.getEString(row[dateColumn]));
			String nd=en.convert().toString();
			row[dateColumn]=nc.getNString(nd).replace('/', '-');
			model.addRow(row);
			tRowCount++;
			totalAmount+=Long.parseLong(nc.getEString(row[amountColumn]));
		}
		sumRow=new String[cols.length];
		for(int i=0;i<cols.length;i++){
			if(i==amountColumn)
				sumRow[i]=nc.getNString(String.valueOf(totalAmount));
			else
				sumRow[i]=null;
			
		}
		sumRow[amountColumn-1]=lang.getUIName("total");	
		fmodel.addRow(sumRow);
		model.fireTableDataChanged();
	}
	public void updateQuery(){
		String qs=null;
		
		String fromDate=getFromDate();
		String toDate=getTodate();
		
		if(!toField.getText().equals("") || !fromField.getText().equals(""))
		//qs="Select "+dbcols+" from "+tableName+" where dater BETWEEN date('"+fromDate+"') "+"AND date('"+toDate+"') "+"AND Id="+pId ;
			qs="Select "+dbcols+" from "+tableName+" where date(dater) >= date('"+fromDate+"') "+"AND date(dater) <= date('"+toDate+"') ";
		else if(toField.getText().equals("") && fromField.getText().equals(""))
			qs="Select "+dbcols+" from "+tableName;

			
		setQuery(qs);
		
	}
	public void updateFiscalQuery(){
		String yr=getSearchYear();
		String yr1=yr.substring(0, 2);
		int iyr=Integer.parseInt(yr1);
		int ny=iyr+1;
		String frmYear="20"+String.valueOf(iyr);
		String toYear="20"+String.valueOf(ny);
		EtoNConverter etn=new EtoNConverter();
		etn.initCalendar();
		int endDay=etn.getFiscalEndDay(Integer.parseInt(toYear));
		String fromMonth="4";
		String fromDay="1";
		String endMonth="3";

		
		String fromDate=frmYear+"/"+fromMonth+"/"+fromDay;
		String toDate=toYear+"/"+endMonth+"/"+String.valueOf(endDay);
		NtoEConverter e1=new NtoEConverter(fromDate);
		NtoEConverter e2=new NtoEConverter(toDate);
		String engFrom=e1.convert().toString();
		String engTo=e2.convert().toString();
		String qs=null;
		qs="Select "+dbcols+" from "+tableName+" where date(dater) >= date('"+engFrom+"') "+"AND date(dater) <= date('"+engTo+"') ";
		setQuery(qs);
		
		
		
	}
	
	public String getFromDate(){
		
		String fromDate=null;
		if(!fromField.getText().equals("")){
		DateValidator dv=new DateValidator();
		String odate=nc.getEString(fromField.getText());
		String date=odate.replace('-', '/');
		if (!dv.isThisDateValid(date, "yyyy/MM/dd")){
			JOptionPane.showMessageDialog(parentFrame, "Invalid date");
			return null;
		}
		else{
			NtoEConverter etn=new NtoEConverter(date);
			fromDate=etn.convert().toString();
			}
		}
		else
		{
			//java.util.Date td=new java.util.Date();
			//java.sql.Date tsd=new java.sql.Date(td.getTime());
			fromDate=getLeastDate();
			
		}
		return fromDate;
}
	public String getTodate(){
		String toDate=null;
		if(!toField.getText().equals("")){
		DateValidator dv=new DateValidator();
		String odate=nc.getEString(toField.getText());
		String date=odate.replace('-', '/');
		if (!dv.isThisDateValid(date, "yyyy/MM/dd")){
			JOptionPane.showMessageDialog(parentFrame, "Invalid date");
			return null;
		}
		else{
			NtoEConverter etn=new NtoEConverter(date);
			toDate=etn.convert().toString();
			}
		}
		else{
			java.util.Date td=new java.util.Date();
			java.sql.Date tsd=new java.sql.Date(td.getTime());
			toDate=tsd.toString();
		}
		
		return toDate;
		
	}
	public String getLeastDate(){
		String qs=null;
		qs="Select min(dater) from "+tableName;
		setQuery(qs);
		List<String[]> results=getResults();
		Iterator<String[]> i=results.iterator();
		
		String dateCol[]=i.next();
		if(dateCol[0]!=null){
		java.sql.Date ldate=getOnlyDate(dateCol[0]);
		
		return ldate.toString();
		}
		return null;
		
	}
	
	public String getMaxDate(){
		String qs=null;
		qs="Select max(dater) from "+tableName;
		setQuery(qs);
		List<String[]> results=getResults();
		Iterator<String[]> i=results.iterator();
		
		String dateCol[]=i.next();
		if(dateCol[0]!=null){
		java.sql.Date ldate=getOnlyDate(dateCol[0]);
		return ldate.toString();
		}
		return null;
	}
	
	public String[] getFiscalYears(){
		
		String lDate=getLeastDate();
		String mDate=getMaxDate();
		if(lDate!=null && mDate!=null){
		EtoNConverter etn=new EtoNConverter(lDate.replace('-','/'));
		EtoNConverter etn1=new EtoNConverter(mDate.replace('-','/'));
		String nLDate=etn.convert().toString();
		String nMDate=etn1.convert().toString();
		String leastYear=nLDate.substring(2, 4);
		String maxYear=nMDate.substring(2, 4);
		int ly=Integer.parseInt(leastYear);
		int my=Integer.parseInt(maxYear);
		listRange=my-ly;
		
		yearList=new String[listRange+1];
		if(listRange!=0){
			for(int i=1;i<=listRange;i++){
				String fy=String.valueOf(ly)+"/"+String.valueOf(ly+1);
				yearList[i]=nc.getNString(fy.replace('-', '/'));
				ly=ly+1;
			}
		}
		else{
			  if(isBeforeFiscalEnd(nLDate)){
			    String fy=String.valueOf(ly-1)+"/"+String.valueOf(ly);
			    yearList[0]=nc.getNString(fy.replace('-', '/'));
			  }
			  else{
				String fy=String.valueOf(ly)+"/"+String.valueOf(ly+1);
				yearList[0]=nc.getNString(fy.replace('-', '/'));
			   }
			
			}
			
		}
		
		return yearList;
			
	}
	
	public boolean isBeforeFiscalEnd(String date){
		String month=date.substring(5,7);
		
		if(Integer.parseInt(month)<=3)
			return true;
		return false;
					
	}
	class Handler extends KeyAdapter implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
	     
	         if(e.getSource()==searchButton){
	        	updateQuery();
	        	List<String []>results=getResults();
	            updateTableView(results);
	        }
	        else if(e.getSource()==fiscalSearchButton){
	        	if(fiscalYearList.getSelectedIndex()==-1){
	        		JOptionPane.showMessageDialog(parentFrame, "No fiscal year selected","Error",JOptionPane.ERROR_MESSAGE);
	        		return;
	        	}
	        	
	        	updateFiscalQuery();
	        	List<String []>results=getResults();
	            updateTableView(results);
	        	
	        }
	        else if(e.getSource()==printButton){
	        	try {
	        		model.addRow(sumRow);
					table.print();
					model.removeRow(tRowCount);
					
				} catch (PrinterException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	        }
	        
	        
	   		
		}
		
		public void keyReleased(KeyEvent e){
			if(e.getKeyCode()==KeyEvent.VK_ENTER){
				updateQuery();
	        	List<String []>results=getResults();
	            updateTableView(results);
			}
		}
		
	}	
		
		public String getSearchYear() {
			// TODO Auto-generated method stub
			int selectedIndex=fiscalYearList.getSelectedIndex();
			return yearList[selectedIndex];
			
		}

	
}
	
