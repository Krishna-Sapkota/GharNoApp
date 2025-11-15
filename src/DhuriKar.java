import java.util.Date;

import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;


@DatabaseTable(tableName = "DhuriKar")
public class DhuriKar{
	@DatabaseField(generatedId=true)
	private long dId;
	@DatabaseField(canBeNull=false,foreign=true,columnName="Id")
	private PassBook Id;
	@DatabaseField(canBeNull=false,dataType=DataType.DATE_STRING)
	private Date dater;
	@DatabaseField(canBeNull=false)
	private int slipNo;
	@DatabaseField(canBeNull=false)
	private String houseType;
	@DatabaseField
	private String houseNo;
	@DatabaseField
	private long amount;
	
	public DhuriKar(){
		
	}
	
	public DhuriKar(PassBook Id,Date dater,int slipNo,String houseType,String houseNo,long amount){
		this.Id=Id;
		this.dater=dater;
		this.slipNo=slipNo;
		this.houseType=houseType;
		this.houseNo=houseNo;
		this.amount=amount;
	}
	
	public long getDId(){
		return dId;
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
	public String getHouseType(){
		return houseType;
	}
	public String getHouseNo(){
		return houseNo;
	}
		public long getAmount(){
		return amount;
	}
	
	
	public void setId(long id){
		this.dId=id;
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
	public void setHouseType(String houseType){
		this.houseType=houseType;
	}
	public void setHouseNo(String houseNo){
		this.houseNo=houseNo;
	}
	
	public void setAmount(long amount){
		this.amount=amount;
	}
		
}