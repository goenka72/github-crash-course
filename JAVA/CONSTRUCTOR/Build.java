class Build
{
    String name;
    int rollno;
    Build(String name,int rollno)
    {
        this.name=name; //
        this.rollno=rollno;
    }
    public static void main(String[] args) {
       Build s1=new Build("Shivam",2012); //Performing new keyword to creating object ("Shivam",2012); constructor Initialization//
        System.out.println(s1.name +"...."+ s1.rollno);
    }
}