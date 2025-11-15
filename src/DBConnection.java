import java.sql.SQLException;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;


public class DBConnection {
	String databaseUrl;
	ConnectionSource connectionSource = null;
    Dao<PassBook, Long> passDao = null;
    Dao<Malpot,Long> malpotDao=null;
    Dao<DhuriKar,Long> dhuriKarDao=null;

    public DBConnection(String databaseUrl){
    try {
			connectionSource = new JdbcConnectionSource(databaseUrl);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
		try {
		TableUtils.createTableIfNotExists(connectionSource, PassBook.class);
		TableUtils.createTableIfNotExists(connectionSource, Malpot.class);
		TableUtils.createTableIfNotExists(connectionSource, DhuriKar.class);

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
    }
    
    public Dao<PassBook,Long> getPassDao(){
		try {
			passDao = DaoManager.createDao(connectionSource, PassBook.class);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

    	return passDao;
    }
    
    public Dao<Malpot,Long> getMalpotDao(){
    	try {
			malpotDao=DaoManager.createDao(connectionSource,Malpot.class);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	return malpotDao;
    }
    public Dao<DhuriKar,Long> getDhuriKarDao(){
    	try {
			dhuriKarDao=DaoManager.createDao(connectionSource,DhuriKar.class);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	return dhuriKarDao;
    }
    public void closeConnection(){
    	try {
			connectionSource.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
