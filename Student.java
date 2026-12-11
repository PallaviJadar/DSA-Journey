public class Student 
{
    boolean result(int marks)
    {
        if (marks >= 35 ) 
        return true;
        else
            return false;
    }
    void main() 
    {
        Student m = new Student();
        boolean result = m.result(72);   
        
        if(result)
        {
            IO.println("Pass");
        }
        else
        {
            IO.println("Fail");
        }

    }
}
