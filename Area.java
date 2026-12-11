public class Area 
{
    int area(int length , int breadth)
    {
       int area = length * breadth ;
       return area;
    }
    void main() 
    {
        Area a = new Area();
        int area = a.area(10,5);
        IO.println(area);
    }
}
