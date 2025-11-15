import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "PassBook")
public class PassBook {

    @DatabaseField(generatedId = true)
    private long Id;
    @DatabaseField(canBeNull=false)
    private String fullName;
    @DatabaseField
    private String spouseName;
    @DatabaseField
    private String fatherName;
    @DatabaseField
    private String grandFName;
    @DatabaseField
    private int wardNo;
    @DatabaseField(canBeNull=true)
    private String address;
    @DatabaseField
    private long citizenshipNo;
    @DatabaseField 
    private String district;
    
    public PassBook() {
        // ORMLite needs a no-arg constructor
    }
   public PassBook(String fullName,String spouseName,String fatherName,String grandFName,int wardNo, String address,long citizenshipNo, String district) {
        this.fullName = fullName;
        this.spouseName=spouseName;
        this.fatherName=fatherName;
        this.grandFName=grandFName;
        this.wardNo=wardNo;
        this.address=address;
        this.citizenshipNo=citizenshipNo;
        this.district=district;
       
    }
    public long getID(){
        return Id;
    }

    public String getName() {
        return fullName;
    }
    public String getSpouseName(){
        return spouseName;
    }
    public String getFatherName(){
        return fatherName;
    }
    public String getGrandFName(){
    	return grandFName;
    }
    public int getWardNo(){
    	return wardNo;
    }
    public String getAddress(){
        return address;
    }
    public long getCitizenshipNo(){
        return citizenshipNo;
    }
    public String getDistrict(){
        return district;
    }
    
    public void setiD(long iD){
    	this.Id=iD;
    }
    public void setName(String fullName) {
        this.fullName = fullName;
    }
    public void setSpouseName(String spouseName) {
        this.spouseName=spouseName;
    }
    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }
    public void setGrandFName(String grandFName){
    	this.grandFName=grandFName;
    }
    
    public void setWardNo(int wardNo){
    	this.wardNo=wardNo;
    }
    
    public void setAddress(String address){
        this.address=address;
    }
    public void setCitizenshipNo(long citizenshipNo){
    	this.citizenshipNo=citizenshipNo;
    }
    
    public void setDistrict(String district){
        this.district=district;
    }

}