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
import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.table.DefaultTableModel;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.GenericRawResults;
import com.nepali.converter.I18N;
import com.nepali.converter.NumberConvert;


public class ViewSearchPass {
	
	
	JDialog dialog;
	
	JPanel searchUI;
	JLabel searchLabel;
	JComboBox<Object> searchByList;
	JTextField searchIDField;
	JButton searchButton;
	DefaultTableModel model; 
	JTable table;
	String oldValue;
	
	boolean[][] editable_cells; // 2d array to represent rows and columns
	int selectedTableRow;
	int selectedTableColumn;
	
	JPopupMenu tablePopup;
	JMenuItem modifyItem;
	JMenuItem deleteItem;
	JMenuItem addMalpotItem;
	JMenuItem addDhuriItem;
	JMenuItem viewMalpotItem;
	JMenuItem viewDhuriItem;
	
	String col[];
	
	
	DBConnection vdcDatabase;
	NumberConvert nc;
	Dao<PassBook,Long> passDao;
	I18N lang;
	
	JFrame parentFrame;
    PassBook passBook;
    String queryString;
    GenericRawResults<String[]> rawResults = null;
    String dBColNames[];
    int tRowCount;
    int columnInNepali[];
	public ViewSearchPass(JFrame pFrame){
		this.parentFrame=pFrame;
		dialog=new JDialog(parentFrame);
		lang=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);
		dBColNames=new String[]{"Id","fullName","spouseName","fatherName","grandFName","address","citizenshipNo","district"};
		passBook=new PassBook();
		tRowCount=0;
		columnInNepali=new int[]{0,6};
	}
		
	
	public void initGUI(){
		vdcDatabase=new DBConnection(VDCMain.databaseUrl);
		nc=new NumberConvert();
        passDao=vdcDatabase.getPassDao();
        setQuery("select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook");
		List<String []>results=this.getResults();
		setColNames();
		
		//searchLabel=new JLabel(lang.getUIName("search"));
		searchByList=new JComboBox<Object>(col);
		searchIDField=new JTextField(20);
		searchIDField.addActionListener(new Handler());
		searchIDField.addKeyListener(new KeyAdapter(){
			public void keyReleased(KeyEvent e){
				updateTableByFieldValue();
			}
		});
		searchButton=new JButton(lang.getUIName("search"));
		searchButton.addActionListener(new Handler());
		searchByList.setMaximumRowCount(3);
		searchByList.setSelectedIndex(1);
		searchUI=new JPanel();
		searchUI.setLayout(new FlowLayout());
		//searchUI.add(searchLabel);
		searchUI.add(searchByList);
		searchUI.add(searchIDField);
		searchUI.add(searchButton);
		searchUI.setBorder(BorderFactory.createTitledBorder(lang.getUIName("search")));
        model = new DefaultTableModel(col,0);	
        tablePopup=new JPopupMenu();
        modifyItem=new JMenuItem(lang.getUIName("modifypass"));
        modifyItem.setFont(modifyItem.getFont().deriveFont(15f));
        modifyItem.addActionListener(new Handler());
        deleteItem=new JMenuItem(lang.getUIName("deletepass"));
        deleteItem.setFont(deleteItem.getFont().deriveFont(15f));
        deleteItem.addActionListener(new Handler());
        addMalpotItem=new JMenuItem(lang.getUIName("addmalpot"));
        addMalpotItem.setFont(addMalpotItem.getFont().deriveFont(15f));
        addMalpotItem.addActionListener(new Handler());
        addDhuriItem=new JMenuItem(lang.getUIName("adddhuri"));
        addDhuriItem.setFont(addDhuriItem.getFont().deriveFont(15f));
        addDhuriItem.addActionListener(new Handler());
        viewMalpotItem=new JMenuItem(lang.getUIName("viewmalpot"));
        viewMalpotItem.setFont(viewMalpotItem.getFont().deriveFont(15f));
        viewMalpotItem.addActionListener(new Handler());
        
        viewDhuriItem=new JMenuItem(lang.getUIName("viewdhuri"));
        viewDhuriItem.setFont(viewDhuriItem.getFont().deriveFont(15f));
        viewDhuriItem.addActionListener(new Handler());
        tablePopup.add(modifyItem);
        tablePopup.add(deleteItem);
        tablePopup.addSeparator();
        tablePopup.add(addMalpotItem);
        tablePopup.add(addDhuriItem);
        tablePopup.addSeparator();
        tablePopup.add(viewMalpotItem);
        tablePopup.add(viewDhuriItem);
        
        
        
        updateTableView(results);
        this.editable_cells = new boolean[tRowCount][col.length];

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
		
		table.getColumnModel().getColumn(0).setPreferredWidth(15);
		table.getColumnModel().getColumn(6).setPreferredWidth(17);

		table.setRowHeight(25);

		table.getDefaultEditor(String.class).addCellEditorListener(
                new CellEditorListener() {
                    public void editingCanceled(ChangeEvent e) {
                        System.out.println("editingCanceled");
                    }

                    public void editingStopped(ChangeEvent e) {
                        String newValue=(String) model.getValueAt(selectedTableRow, selectedTableColumn);
                        if (!newValue.equals(oldValue)){
                        	 	
                             passBook=makePassBook(selectedTableRow);
                             try {
                            	 passDao.update(passBook);
                            	 JOptionPane.showMessageDialog(parentFrame, "Updated Sucessfully","Success",JOptionPane.INFORMATION_MESSAGE);
                             	} catch (SQLException e1) {
                             		// TODO Auto-generated catch block
                             		e1.printStackTrace();
                             	}
                        }
                        //JOptionPane.showMessageDialog(parentFrame, id);
                        setCellEditable(selectedTableRow,selectedTableColumn,false);
                        
                        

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
	                    if (! source.isRowSelected(selectedTableRow))
	                        source.changeSelection(selectedTableRow, selectedTableColumn, false, false);
	                    Rectangle co=table.getCellRect(table.getSelectedRow(), table.getSelectedColumn(), false);
	                    tablePopup.show(e.getComponent(),(int)co.getX()+15,(int)co.getY()+20);
	                	
				}
			}
			
		});			
			
		JScrollPane	pane = new JScrollPane(table);
		
		 pane.setBorder(BorderFactory.createTitledBorder(lang.getUIName("passTableTitle")));
		Container c=dialog.getContentPane();
		

        table.setFont(table.getFont().deriveFont(16f));
		c.add(searchUI,BorderLayout.NORTH);
		c.add(pane,BorderLayout.CENTER);
		
		
		dialog.setTitle(lang.getUIName("viewPassTitle"));
		dialog.setDefaultCloseOperation(JDialog.HIDE_ON_CLOSE);
		dialog.setModal(true);
        dialog.pack();
        dialog.setSize(930,500);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setVisible(true);
		
	}
	
	protected PassBook makePassBook(int row) {
		// TODO Auto-generated method stub
		long id=Long.parseLong(nc.getEString((String) model.getValueAt(row, 0)));
		String fullName=(String)model.getValueAt(row, 1);
		String spouseName=(String)model.getValueAt(row, 2);
		String fatherName=(String)model.getValueAt(row, 3);
		String grandFName=(String)model.getValueAt(row, 4);
		String address=(String)model.getValueAt(row, 5);
		long citizenshipNo=Long.parseLong((String)model.getValueAt(row, 6));
		String district=(String)model.getValueAt(row, 7);
		PassBook pb=new PassBook();
		pb.setiD(id);
		pb.setName(fullName);
		pb.setSpouseName(spouseName);
		pb.setFatherName(fatherName);
		pb.setGrandFName(grandFName);
		pb.setAddress(address);
		pb.setCitizenshipNo(citizenshipNo);
		pb.setDistrict(district);
		return pb;
	}


	public void setQuery(String query) {
		// TODO Auto-generated method stub
		this.queryString=query;
	}
	
	public List<String[]> getResults(){
		try {
			rawResults = passDao.queryRaw(queryString); 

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

	public void setColNames(){
		col=new String[8];
        col[0]=lang.getUIName("iDLabel");
        col[1]=lang.getUIName("nameLabel");
        col[2]=lang.getUIName("sNameLabel");
        col[3]=lang.getUIName("fNameLabel");
        col[4]=lang.getUIName("gfNameLabel");
        col[5]=lang.getUIName("addressLabel");
        col[6]=lang.getUIName("citizenLabel");
        col[7]=lang.getUIName("districtLabel");
    }
	public void updateTableByFieldValue(){
		
		String qid=null;
		String searchField=getSearchField();
		if(searchField.equals("Id") || searchField.equals("citizenshipNo"))
				qid=nc.getEString(searchIDField.getText());
		else
			qid=searchIDField.getText();
			
		String qs = null;
		if (!qid.trim().equals("")){
			if (searchField.equals("Id") || searchField.equals("citizenshipNo"))
				qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook where "+searchField+"="+"'"+qid+"'"+" COLLATE NOCASE";
			else
				qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook where "+searchField+" like"+" '%"+qid+"%'"+" COLLATE NOCASE";
		}
		else
			qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook";
		setQuery(qs);
		List<String []>results=getResults();
        updateTableView(results);
	}
	public void updateTableView(List<String[]> results){
		model.setRowCount(0);
		Iterator<String[]> rowsList=results.iterator();
		while(rowsList.hasNext()){
			String row[]=rowsList.next();
			for(int i=0;i<columnInNepali.length;i++)
			row[columnInNepali[i]]=nc.getNString(row[columnInNepali[i]]);
			model.addRow(row);
			tRowCount++;
		}
		model.fireTableDataChanged();
	}
	
	class Handler implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			String searchField=getSearchField();
			String qid=null;
			if(searchField.equals("Id") || searchField.equals("citizenshipNo"))
				qid=nc.getEString(searchIDField.getText());
			else
			qid=searchIDField.getText();
			String qs = null;
			if (!qid.trim().equals("")){
				if (searchField.equals("Id") || searchField.equals("citizenshipNo"))
					qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook where "+searchField+"="+"'"+qid+"'"+" COLLATE NOCASE";
				else
					qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook where "+searchField+" like"+" '%"+qid+"%'"+" COLLATE NOCASE";
			}
			else
				qs="select Id,fullName,spouseName,fatherName,grandFName,address,citizenshipNo,district from passbook";
			setQuery(qs);
			List<String []>results=getResults();
	        updateTableView(results);
	        if (e.getSource()==modifyItem){
	        	setCellEditable(selectedTableRow,selectedTableColumn,true);
	        }
	        else if(e.getSource()==deleteItem){
	        	table.changeSelection(selectedTableRow, selectedTableColumn, false, false);
	        	int option=JOptionPane.showConfirmDialog(parentFrame, "Are you sure? Delete selected record?", "Confirm deletion", JOptionPane.YES_NO_OPTION);
	        	if (option==JOptionPane.YES_OPTION){
	        		passBook=makePassBook(selectedTableRow);
                    try {
                   	 passDao.delete(passBook);
                   	 setQuery(qs);
         			 results=getResults();
          	         updateTableView(results);
                   	 } 
                    catch (SQLException e1) {
                    		// TODO Auto-generated catch block
                    		e1.printStackTrace();
                    	}
	        	}
	        		
	        }
	        
	        if(e.getSource()==addMalpotItem){
        		passBook=makePassBook(selectedTableRow);
	        	AddNewMalpot anm=new AddNewMalpot(dialog,passBook);
	        	anm.initGUI();
	        }
	        if(e.getSource()==addDhuriItem){
        		passBook=makePassBook(selectedTableRow);
	        	AddNewDhuri and=new AddNewDhuri(dialog,passBook);
	        	and.initGUI();
	        }
	        
	        if(e.getSource()==viewMalpotItem){
	        	passBook=makePassBook(selectedTableRow);
	        	String[] col=new String[8];
	        	col[0]=lang.getUIName("iDLabel");
	            col[1]=lang.getUIName("dateLabel");
	            col[2]=lang.getUIName("slipNoLabel");
	            col[3]=lang.getUIName("wardNoLabel");
	            col[4]=lang.getUIName("mapNoLabel");
	            col[5]=lang.getUIName("plotNoLabel");
	            col[6]=lang.getUIName("areaLabel");
	            col[7]=lang.getUIName("amountLabel");
	            String dBColNames[]={"mid","dater","slipNo","wardNo","mapNo","plotNo","area","amount"};
	            int colInNepali[]={0,2,3,5,7};
	            ViewMalpot vm=new ViewMalpot(dialog,passBook,"MALPOT",dBColNames,colInNepali,col);
	            vm.initGUI();
	            
	        }
	        if(e.getSource()==viewDhuriItem){
	        	passBook=makePassBook(selectedTableRow);
	        	String[] col=new String[6];
	        	col[0]=lang.getUIName("iDLabel");
	        	col[1]=lang.getUIName("dateLabel");
	        	col[2]=lang.getUIName("slipNoLabel");
	        	col[3]=lang.getUIName("houseTypeLabel");
	        	col[4]=lang.getUIName("houseNo");
	        	col[5]=lang.getUIName("amountLabel");
	        	String dBColNames[]={"dId","dater","slipNo","houseType","houseNo","amount"};
	        	int colInNepali[]={0,2,5};
	        	ViewDhuri vd=new ViewDhuri(dialog,passBook,"DhuriKar",dBColNames,colInNepali,col);
	        	vd.initGUI();
	        
	   		
			}
		}
	}	
		public void setCellEditable(int row,int col,boolean value){
			oldValue=(String) model.getValueAt(selectedTableRow, selectedTableColumn);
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
	
