import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.table.DefaultTableModel;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.GenericRawResults;
import com.nepali.converter.DateValidator;
import com.nepali.converter.EtoNConverter;
import com.nepali.converter.I18N;
import com.nepali.converter.NtoEConverter;
import com.nepali.converter.NumberConvert;
import com.nepali.converter.NumberValidator;


public class ViewMalpot {
	
	
	JDialog dialog;
	
	JPanel searchUI;
	JPanel printPanel;
	JPanel tPanel;
	JLabel searchLabel;
	JLabel searchDateLabel;
	JLabel fromLabel;
	JLabel toLabel;
	JTextField fromField;
	JTextField toField;
	JComboBox<Object> searchByList;
	JTextField searchIDField;
	JButton searchButton;
	JButton printButton;
	DefaultTableModel model; 
	JTable table;
	JTable ftable;
	DefaultTableModel fmodel;
	String oldValue;
	
	boolean[][] editable_cells; // 2d array to represent rows and columns
	int selectedTableRow;
	int selectedTableColumn;
	
	JPopupMenu tablePopup;
	JMenuItem modifyItem;
	JMenuItem deleteItem;
	
	
	String col[];
	
	
	DBConnection vdcDatabase;
	NumberConvert nc;
	Dao<Malpot,Long> malpotDao;
	I18N lang;
	
	JDialog parentFrame;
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
    int amountColumn=7;
    String[] cols;
    String[] sumRow;
    String dbcols;
    long pId;
	public ViewMalpot(JDialog pFrame,PassBook passBook,String tableName,String[] dBColNames,int[] colInNepali,String[] cols){
		this.parentFrame=pFrame;
		dialog=new JDialog(parentFrame);
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		eton=new EtoNConverter();
		this.dBColNames=dBColNames;
		
		this.tableName=tableName;
		this.columnInNepali=colInNepali;
		this.cols=cols;
		this.passBook=passBook;
		malpot=new Malpot();
		pId=passBook.getID();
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
		qs="Select "+dbcols+" from "+tableName+ " where Id="+pId;
		setQuery(qs);
		

		
		
        
		List<String []>results=this.getResults();
		
		
		searchDateLabel=new JLabel(lang.getUIName("searchDateLabel"));
		fromLabel=new JLabel(lang.getUIName("fromLabel"));
		toLabel=new JLabel(lang.getUIName("toLabel"));
		fromField=new JTextField(20);
		toField=new JTextField(20);
		//searchLabel=new JLabel(lang.getUIName("search"));
		searchByList=new JComboBox<Object>(cols);
		searchIDField=new JTextField(20);
		searchIDField.addActionListener(new Handler());
		fromField.addKeyListener(new Handler());
		toField.addKeyListener(new Handler());
		searchButton=new JButton(lang.getUIName("search"));
		searchButton.addActionListener(new Handler());
		printButton=new JButton(lang.getUIName("print"));
		printButton.addActionListener(new Handler());
		searchByList.setMaximumRowCount(3);
		searchByList.setSelectedIndex(1);
		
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
        tablePopup=new JPopupMenu();
        modifyItem=new JMenuItem(lang.getUIName("modifypass"));
        modifyItem.setFont(modifyItem.getFont().deriveFont(15f));
        modifyItem.addActionListener(new Handler());
        deleteItem=new JMenuItem(lang.getUIName("deletepass"));
        deleteItem.setFont(deleteItem.getFont().deriveFont(15f));
        deleteItem.addActionListener(new Handler());
        
        
        
        tablePopup.add(modifyItem);
        tablePopup.add(deleteItem);
        
        
        
        
        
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

		table.getDefaultEditor(String.class).addCellEditorListener(
                new CellEditorListener() {
                    public void editingCanceled(ChangeEvent e) {
                        System.out.println("editingCanceled");
                    }

                    public void editingStopped(ChangeEvent e) {
                        String newValue=(String) model.getValueAt(selectedTableRow, selectedTableColumn);
                       if (!newValue.equals(oldValue)){
                        	if(selectedTableColumn==dateColumn){
                        	DateValidator dv=new DateValidator();
                    		int op;
                    		String date=nc.getEString((String)model.getValueAt(selectedTableRow, dateColumn));
                    		
                    		if (!dv.isThisDateValid(date, "yyyy/MM/dd")){
                    			op=JOptionPane.showConfirmDialog(parentFrame, "Date seems invalid Proceed Anyway?","Invalid Input",JOptionPane.YES_NO_OPTION);
                    			
                    			if (op!=JOptionPane.YES_OPTION){
                    				model.setValueAt(oldValue, selectedTableRow, selectedTableColumn);
                                    return;
                    			}
                    				
                    		}
                        	}
                            malpot=makeMalpot(selectedTableRow);
                            if(malpot!=null){
                             try {
                            	 malpotDao.update(malpot);
                            	 List <String []> results=getResults();
                      	         updateTableView(results);
                            	 JOptionPane.showMessageDialog(parentFrame, "Updated Sucessfully","Success",JOptionPane.INFORMATION_MESSAGE);
                             	} catch (SQLException e1) {
                             		// TODO Auto-generated catch block
                             		JOptionPane.showMessageDialog(parentFrame,"Could not update record:"+e1.getMessage(),"Failed",JOptionPane.ERROR_MESSAGE);
                             		
                             	}
                            }
                            else{
                                setCellEditable(selectedTableRow,selectedTableColumn,true);
                                return;
                            }

                            
                            	
                            	
                            
                       }
                        //JOptionPane.showMessageDialog(parentFrame, id);
                        //setCellEditable(selectedTableRow,selectedTableColumn,false);
                       
                        
                        
                        

                    }
                });
				
		table.addMouseListener( new MouseAdapter()
        {
            public void mousePressed(MouseEvent e){}

            public void mouseReleased(MouseEvent e)
            {
                	if(e.isPopupTrigger()){
                	JTable source = (JTable)e.getSource();
                    selectedTableRow = source.rowAtPoint( e.getPoint() );
                    selectedTableColumn = source.columnAtPoint( e.getPoint() );
                    if (! source.isRowSelected(selectedTableRow))
                    	
                        source.changeSelection(selectedTableRow, selectedTableColumn, false, false);
                    	tablePopup.show(e.getComponent(), e.getX(), e.getY());
                	
                	}
                    

            }
        });
		
		table.addKeyListener(new KeyAdapter(){
			public  void keyReleased(KeyEvent e){
				if(e.getKeyCode()==KeyEvent.VK_CONTEXT_MENU){
					
	                	JTable source = (JTable)e.getSource();
	                    selectedTableRow = source.getSelectedRow() ;
	                    selectedTableColumn = source.getSelectedColumn();
	                    if (! source.isRowSelected(selectedTableRow) || selectedTableRow>tRowCount)
	                        source.changeSelection(selectedTableRow, selectedTableColumn, false, false);
	                    Rectangle co=table.getCellRect(table.getSelectedRow(), table.getSelectedColumn(), false);
	                    tablePopup.show(e.getComponent(),(int)co.getX()+15,(int)co.getY()+20);
	                	
				}
			}
			
		});			
			
		JScrollPane	pane = new JScrollPane(table);
		tPanel.add(pane,BorderLayout.CENTER);
		tPanel.add(ftable,BorderLayout.SOUTH);
		
		pane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(),lang.getUIName("malpotlisttitle")+passBook.getName()+" "+passBook.getAddress(),TitledBorder.CENTER,TitledBorder.CENTER));
		Container c=dialog.getContentPane();
		

        table.setFont(table.getFont().deriveFont(16f));
        ftable.setFont(table.getFont().deriveFont(16f));
		c.add(searchUI,BorderLayout.NORTH);
		c.add(tPanel,BorderLayout.CENTER);
		
		c.add(printPanel,BorderLayout.SOUTH);
		
		
		dialog.setTitle(lang.getUIName("viewPassTitle"));
		dialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
		dialog.setModal(true);
        dialog.pack();
        dialog.setSize(930,500);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setVisible(true);
		
	}
	
	protected Malpot makeMalpot(int row) {
		// TODO Auto-generated method stub
		String sn=(String)model.getValueAt(row, 2);
		String wn=(String)model.getValueAt(row, 3);
		String pn=(String)model.getValueAt(row, 5);
		String a=(String)model.getValueAt(row,7);
		
		if(!NumberValidator.isNumeric(nc.getEString(sn))){
			JOptionPane.showMessageDialog(parentFrame, "Slip no should be a number", "Input error",JOptionPane.ERROR_MESSAGE);
			return null;
		}
		if(!NumberValidator.isNumeric(nc.getEString(wn))){
			JOptionPane.showMessageDialog(parentFrame, "Ward no should be a number", "Input error",JOptionPane.ERROR_MESSAGE);
			return null;
		}
		if(!NumberValidator.isNumeric(nc.getEString(pn))){
			JOptionPane.showMessageDialog(parentFrame, "plot no should be a number", "Input error",JOptionPane.ERROR_MESSAGE);
			return null;
		}
		if(!NumberValidator.isNumeric(nc.getEString(a))){
			JOptionPane.showMessageDialog(parentFrame, "Amount should be a number", "Input error",JOptionPane.ERROR_MESSAGE);
			return null;
		}
		
		long id=Long.parseLong(nc.getEString((String) model.getValueAt(row, 0)));
		String ndate=nc.getEString((String)model.getValueAt(row, dateColumn));
		NtoEConverter ntoe=new NtoEConverter(ndate);
		String date=ntoe.convert().toString();
		
		
		
		SimpleDateFormat df=new SimpleDateFormat("yyyy/MM/dd");
		
		java.util.Date ud=null;
		try {
			ud = df.parse(date.replace('-','/'));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
				
		int slipNo=Integer.parseInt(nc.getEString((String)model.getValueAt(row, 2)));
		int wardNo=Integer.parseInt(nc.getEString((String)model.getValueAt(row, 3)));
		String mapNo=(String)model.getValueAt(row, 4);
		long plotNo=Long.parseLong(nc.getEString((String)model.getValueAt(row, 5)));
		String area=(String)model.getValueAt(row,6);
		long amount=Long.parseLong(nc.getEString((String)model.getValueAt(row,7)));
		Malpot mp=new Malpot();
		mp.setPassBook(passBook);
		mp.setId(id);
		mp.setDate(ud);
		mp.setSlipNo(slipNo);
		mp.setWardNo(wardNo);
		mp.setMapNo(mapNo);
		mp.setPlotNo(plotNo);
		mp.setArea(area);
		mp.setAmount(amount);
		return mp;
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
			qs="Select "+dbcols+" from "+tableName+" where date(dater) >= date('"+fromDate+"') "+"AND date(dater) <= date('"+toDate+"') "+"AND Id="+pId ;
		else if(toField.getText().equals("") && fromField.getText().equals(""))
			qs="Select "+dbcols+" from "+tableName+ " where Id="+pId;;

			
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
		qs="Select min(dater) from "+tableName+ " where Id="+pId;
		setQuery(qs);
		List<String[]> results=getResults();
		Iterator<String[]> i=results.iterator();
		String dateCol[]=i.next();
		java.sql.Date ldate=getOnlyDate(dateCol[0]);
		return ldate.toString();
		
	}
	class Handler extends KeyAdapter implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
	        if (e.getSource()==modifyItem){
	        	setCellEditable(selectedTableRow,selectedTableColumn,true);
	        }
	        else if(e.getSource()==deleteItem){
	        	table.changeSelection(selectedTableRow, selectedTableColumn, false, false);
	        	int option=JOptionPane.showConfirmDialog(parentFrame, "Are you sure? Delete selected record?", "Confirm deletion", JOptionPane.YES_NO_OPTION);
	        	if (option==JOptionPane.YES_OPTION){
	        		malpot=makeMalpot(selectedTableRow);
                    try {
                   	 malpotDao.delete(malpot);
                   	 List <String []> results=getResults();
          	         updateTableView(results);
          	     	} 
                    catch (SQLException e1) {
                    		// TODO Auto-generated catch block
                    		e1.printStackTrace();
                    	}
	        	}
	        		
	        }
	        else if(e.getSource()==searchButton){
	        	updateQuery();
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
		public void setCellEditable(int row,int col,boolean value){
			for(int i=0;i<columnInNepali.length;i++){
				if(col==columnInNepali[i])
					oldValue=nc.getEString((String) model.getValueAt(selectedTableRow, selectedTableColumn));
				else
					oldValue=(String) model.getValueAt(selectedTableRow, selectedTableColumn);
			}
			
				
			
			editable_cells[row][col] = value; // set cell true/false
        	table.changeSelection(row, col, false, false);
        	table.requestFocus();
            model.fireTableCellUpdated(row, col);
		}

		public String getSearchField() {
			// TODO Auto-generated method stub
			int selectedIndex=searchByList.getSelectedIndex();
			return dBColNames[selectedIndex];
			
		}

	
}
	
