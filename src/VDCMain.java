import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyVetoException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import com.nepali.converter.DateConverter;
import com.nepali.converter.I18N;


class VDCMain extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	static String databaseUrl = "jdbc:sqlite:vdc.db";
	static String language="ne";
	static String country="NP";
	static String file="UInterfaceNames";
	JMenuBar bar;
	JMenu pbMenu; 
	JMenu calMenu;
	JMenu gharMenu;
	JMenuItem crMenuItem;
	JMenuItem viMenuItem;
	JMenuItem malpotItem;
	JMenuItem dhuriItem;
	JMenuItem nayaItem;
	JLabel dateLabel;
	URL iconUrl;
	ImageIcon icon;
	
	
	//window details
	Toolkit tk;  
	int xSize; 
	int ySize;
	String title;
	
	//Internationalization details
	 static I18N ab;
		
	public VDCMain(String title)
	{
		super(title);
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UnsupportedLookAndFeelException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		iconUrl = getClass().getResource("ng.png");
		icon = new ImageIcon(iconUrl);

		this.setIconImage(icon.getImage());
		tk = Toolkit.getDefaultToolkit();
		xSize = ((int) tk.getScreenSize().getWidth());  
		ySize = ((int) tk.getScreenSize().getHeight());
		dateLabel=new JLabel();
		java.util.Date ud=new java.util.Date();
		java.sql.Date sd=new java.sql.Date(ud.getTime());
		String nepDate=DateConverter.getFullNepaliDate(sd.toString());
		dateLabel.setText(nepDate);
		dateLabel.setForeground(Color.BLUE);
        dateLabel.setFont(dateLabel.getFont().deriveFont(20f));

		bar=new JMenuBar();
		setJMenuBar(bar);
		pbMenu=new JMenu(ab.getUIName("passmenu"));
		calMenu=new JMenu(ab.getUIName("calculateMenu"));
		gharMenu=new JMenu(ab.getUIName("gharNo"));
		
		crMenuItem=new JMenuItem(ab.getUIName("createpass"));
		viMenuItem=new JMenuItem(ab.getUIName("viewpass"));
		malpotItem=new JMenuItem(ab.getUIName("calMalpot"));
		dhuriItem=new JMenuItem(ab.getUIName("calDhuri"));
		nayaItem=new JMenuItem(ab.getUIName("nayaGhar"));
		pbMenu.add(crMenuItem);
		pbMenu.add(viMenuItem);
		calMenu.add(malpotItem);
		calMenu.add(dhuriItem);
		gharMenu.add(nayaItem);
		MenuItemHandler menuHandler=new MenuItemHandler();
		crMenuItem.addActionListener(menuHandler);
		viMenuItem.addActionListener(menuHandler);
		malpotItem.addActionListener(menuHandler);
		dhuriItem.addActionListener(menuHandler);
		nayaItem.addActionListener(menuHandler);
		
		bar.add(pbMenu);
		bar.add(calMenu);
		bar.add(gharMenu);
		getContentPane().add(dateLabel,BorderLayout.SOUTH);
		
		//setSize(xSize,ySize);
		setExtendedState( getExtendedState()|JFrame.MAXIMIZED_BOTH );

		setVisible(true);
	}
	
    public static void main(String args[])
    {
        // this uses h2 by default but change to match your database
        
    	
        ab=new I18N(VDCMain.language,VDCMain.country,VDCMain.file);

		VDCMain m=new VDCMain(ab.getUIName("windowtitle"));
        m.addWindowListener(new WindowAdapter(){
        	public void windowClosing(WindowEvent we){
        		System.exit(0);
        	}
        });
        
      
       /*Dao<PassBook,Long> passDao = null;
       passDao=vdcDatabase.getPassDao();
       PassBook pOne=new PassBook();
       pOne.setName("Ram Kumar");
       pOne.setSpouseName("Sita Laxmi");
       pOne.setFatherName("Hari Krishna");
       pOne.setGrandFName("Lila Dhar");
       pOne.setWardNo(2);
       pOne.setAddress("Sitalnagar");
       pOne.setCitizenshipNo(2122);
       pOne.setDistrict("Rupandehi");
        
        
       try {
			passDao.create(pOne);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        List<PassBook> m1 = null;
		try {
			m1 = passDao.queryForAll();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        //System.out.println("the address is "+m1.getAddress());
        Iterator<PassBook> li=m1.iterator();
        PassBook p=null;
        while(li.hasNext()){
             p=li.next();
            System.out.println(p.getName());
        }
        Dao<Malpot,Long> malpotDao=null;
        malpotDao=vdcDatabase.getMalpotDao();
        java.util.Date utdate=new java.util.Date();
      //  java.sql.Date stdate=new java.sql.Date(utdate.getTime());
        Malpot mOne=new Malpot();
        mOne.setPassBook(pOne);
        mOne.setDate(utdate);
        mOne.setPlotNo(23432);
        mOne.setSlipNo(12);
        mOne.setWardNo(3);
        mOne.setArea(123.992);
        mOne.setAmount(4500);
        try {
			malpotDao.create(mOne);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        List<Malpot> ml=null;
        try {
			ml=malpotDao.queryForAll();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        Iterator<Malpot> mli=ml.iterator();
        Malpot mal=null;
        while(mli.hasNext()){
        	mal=mli.next();
        	System.out.println(mal.getDate().toString());
        }
        
     // find out how many orders account-id #10 has
        GenericRawResults<String[]> rawResults = null;
		try {
			rawResults = malpotDao.queryRaw(
			    "select * from malpot where dater>date(2014-4-9)");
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
        Iterator<String[]> r=results.iterator();
        while(r.hasNext()){
        	String str[]=(String[])r.next();
        	System.out.println("Account-id 10 has " + str[6]);
        }
       
        // this should print the number of orders that have this account-id
       
        vdcDatabase.closeConnection();
        
        NumberConvert nc=new NumberConvert();
        System.out.println("English equivalent is"+nc.getEnglish(new String("१")));
        System.out.println("Nepali equivalent is"+nc.getNepali(new String("2")));
        int a=Integer.parseInt(nc.getEString(new String("२५०")));
        int b=Integer.parseInt(nc.getEString(new String("३५०")));
        int c=a+b;
        System.out.println("the addition is "+c);
        System.out.println("The nepali number is"+nc.getNString(new String("35682")));*/
        
       //NtoEConverter dc=new NtoEConverter("2066/9/18");
      //  EtoN dc1=new EtoN("2010/01/02");
       // System.out.println(	"Englsih date is"+dc.convert().toString());
   //  System.out.println("Nepali date is"+dc1.convert().toString());
        //String fd=DateConverter.getFullNepaliDate("2014-4-22");
        //System.out.println(fd);
        
        
        //I18N ab=new I18N("ne","NP","UInterfaceNames");
        //System.out.println(ab.getUIName("passmenu"));
       // NtoEConverter c1=new NtoEConverter("2070/12/25");
        //java.sql.Date dd=c1.convert();
        //String de=dd.toString();
        //System.out.println(de);
    }
      
    class MenuItemHandler implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			if(e.getSource()==crMenuItem)
				showAddNewPass ();
			else if(e.getSource()==viMenuItem){
				showViewPass();
			}
			else if(e.getSource()==malpotItem){
				showCalculateMalpot();
			}
			else if(e.getSource()==dhuriItem){
				showCalculateDhuri();
			}
			else if(e.getSource()==nayaItem){
				showAddFrame();
			}
			
		}
    	
    }
    
    public void showAddFrame(){
		AddNewGhar addNg=new AddNewGhar(this);
		addNg.initGUI();

    }

	public void showAddNewPass() {
		// TODO Auto-generated method stub
		AddNewPass addPass=new AddNewPass(this);
		addPass.initGUI();
	}
	
	public void showViewPass(){
		ViewSearchPass vsPass=new ViewSearchPass(this);
		vsPass.initGUI();
	}
	
	public void showCalculateMalpot(){
		String[] col=new String[8];
    	col[0]=ab.getUIName("iDLabel");
        col[1]=ab.getUIName("dateLabel");
        col[2]=ab.getUIName("slipNoLabel");
        col[3]=ab.getUIName("wardNoLabel");
        col[4]=ab.getUIName("mapNoLabel");
        col[5]=ab.getUIName("plotNoLabel");
        col[6]=ab.getUIName("areaLabel");
        col[7]=ab.getUIName("amountLabel");
        String dBColNames[]={"mid","dater","slipNo","wardNo","mapNo","plotNo","area","amount"};
        int colInNepali[]={0,2,3,5,7};
        CalculateMalpot cm=new CalculateMalpot(this,"MALPOT",dBColNames,colInNepali,col);
        cm.initGUI();
	}
	
	public void showCalculateDhuri(){
		String[] col=new String[6];
    	col[0]=ab.getUIName("iDLabel");
        col[1]=ab.getUIName("dateLabel");
        col[2]=ab.getUIName("slipNoLabel");
        col[3]=ab.getUIName("houseTypeLabel");
        col[4]=ab.getUIName("houseNo");
        col[5]=ab.getUIName("amountLabel");
        String dBColNames[]={"did","dater","slipNo","houseType","houseNo","amount"};
        int colInNepali[]={0,2,5};
        CalculateDhuri cm=new CalculateDhuri(this,"DhuriKar",dBColNames,colInNepali,col);
        cm.initGUI();
	}
	
	
	public static boolean isValid(String text) {
			
	    if (text == null || !text.matches("\\d{4}-[01]\\d-[0-3]\\d"))
	        return false;
	    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
	    df.setLenient(false);
	    try {
	        df.parse(text);
	        return true;
	    } catch (ParseException ex) {
	        return false;
	    }
	}
    
 }
