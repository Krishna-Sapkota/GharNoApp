import java.util.Date;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "MALPOT")
public class Malpot {
	@DatabaseField(generatedId=true)
	private long mId;
	@DatabaseField(canBeNull=false,foreign=true,columnName="Id")
	private PassBook Id;
	@DatabaseField(canBeNull=false,dataType=DataType.DATE_STRING)
	private Date dater;
	@DatabaseField(canBeNull=false)
	private int slipNo;
	@DatabaseField(canBeNull=false)
	private int wardNo;
	@DatabaseField
	private String mapNo;
	@DatabaseField
	private long plotNo;
	@DatabaseField
	private String area;
	@DatabaseField
	private long amount;


	public Malpot(){
	   }

	public Malpot(PassBook passBook,Date dater,int slipNo,int wardNo,String mapNo,long plotNo,String area,long amount){
		this.Id=passBook;
		this.dater=dater;
		this.slipNo=slipNo;
		this.wardNo=wardNo;
		this.mapNo=mapNo;
		this.plotNo=plotNo;
		this.area=area;
		this.amount=amount;
	}
	
	public long getMId(){
		return mId;
	}
	public PassBook getPassBook(){
		return Id;
	}
	public Date getDate(){
		return dater;
	}
	public int getSlipNo(){
		return slipNo;
	}
	public int getWardNo(){
		return wardNo;
	}
	public String getMapNo(){
		return mapNo;
	}
	public long getPlotNo(){
		return plotNo;
	}
	public String getArea(){
		return area;
	}
	public long getAmount(){
		return amount;
	}
	
	
	public void setId(long id){
		this.mId=id;
	}
	public void setPassBook(PassBook passBook){
		this.Id=passBook;
	}
	public void setDate(Date dater){
		this.dater=dater;
	}
	public void setSlipNo(int slipNo){
		this.slipNo=slipNo;
	}
	public void setWardNo(int wardNo){
		this.wardNo=wardNo;
	}
	public void setMapNo(String mapNo){
		this.mapNo=mapNo;
	}
	public void setPlotNo(long plotNo){
		this.plotNo=plotNo;
	}
	public void setArea(String area){
		this.area=area;
	}
	public void setAmount(long amount){
		this.amount=amount;
	}
	


}
