public class Student {
    private String name;
    private int grade;

    public String getName(){
        return name;
    }

    public int getGrade(){
        return grade;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setGrade(int grade){
        if(grade >= 1 && grade <=10){
            this.grade = grade;
        }
        else {
            System.out.println("Nota invalida");
        }
    }
}
