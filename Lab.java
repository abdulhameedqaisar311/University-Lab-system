public class Lab{
private static int counter=0;
private static final String ID_PREFIX="LAB";

private String id;
private String uni_name;
private String depname;
private String section_name;
private String labname;
private int totalComputers;
private int bookedComputers;
private Date labDate;
	public Lab(){
	this("Unknown","Unknown","Unknown","Unknown",0,0,new Date(1,1,2000));
}
	public Lab(String uni_name){
	this(uni_name,"Unknown","Unknown","Unknown",0,0,new Date(1,1,2000));
}
	public Lab(String uni_name,String depname,String section_name){
	this(uni_name,depname,section_name,"Unknown",0,0,new Date(1,1,2000));
}
	public Lab(String uni_name,String depname,String section_name,String labname,int totalComputers,int bookedComputers,Date labdate){
	this.uni_name=uni_name;
	this.depname=depname;
	this.section_name=section_name;
	this.labname=labname;
	this.totalComputers=totalComputers;
	this.bookedComputers=bookedComputers;
	this.labDate=new Date(labdate);
	counter++;
	this.id=generateID();
}
	public Lab(Lab other){
	this.uni_name=other.uni_name;
	this.depname=other.depname;
	this.section_name=other.section_name;
	this.labname=other.labname;
	this.totalComputers=other.totalComputers;
	this.bookedComputers=other.bookedComputers;
	this.labDate=new Date(other.labDate);
	counter++;
	this.id=generateID();
}
	private String generateID(){
	return ID_PREFIX+counter;
}
	public static int getlabs(){
	return counter;
}
	public String getId(){
        return id;
}

    public String getUniversityName(){
        return uni_name;
}

    public void setUniversityName(String uni_name){
        this.uni_name= uni_name;
}

    public String getDepartmentName(){
        return depname;
}

    public void setDepartmentName(String depname){
        this.depname=depname;
}

    public String getSectionName(){
        return section_name;
}

    public void setSectionName(String section_name){
        this.section_name=section_name;
}

    public String getLabName(){
        return labname;
}

    public void setLabName(String labname){
        this.labname=labname;
}

    public int getTotalComputers(){
        return totalComputers;
}

    public void setTotalComputers(int totalComputers){
        this.totalComputers=totalComputers;
}

    public int getBookedComputers(){
        return bookedComputers;
}

    public void setBookedComputers(int bookedComputers){
        this.bookedComputers=bookedComputers;
}

    public Date getLabDate(){
        return labDate;
}

    public void setLabDate(Date labdate){
        this.labDate =new Date(labdate);
}

    public void bookComputers(int count){
        if (bookedComputers+count<=totalComputers){
            bookedComputers+=count;
            System.out.println(count+ " computers booked.");
     } else {
            System.out.println("Not enough computers available.");
        }
}

    public void cancelBooking(int count){
        if (bookedComputers-count >=0) {
            bookedComputers-=count;
            System.out.println(count+ " booking cancelled.");
        } else {
            System.out.println("Invalid cancellation.");
        }
}
    public int availableComputers(){
        return totalComputers-bookedComputers;
    }
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Lab))
            return false;
        Lab other = (Lab) obj;
        return this.labname.equals(other.labname);
}
    public String toString() {
        return "Lab ID: " + id +
"\nUniversity: " +uni_name+"\nDepartment: " + depname+"\nSection: " + section_name +
"\nLab Name: " + labname +"\nTotal Computers: " + totalComputers +"\nBooked Computers: " + bookedComputers +
"\nAvailable Computers: " + availableComputers() +
"\nLab Date: " + labDate;
    }
}


