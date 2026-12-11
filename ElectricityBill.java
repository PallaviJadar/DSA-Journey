public class ElectricityBill {
    void main() {
        int units = 150; int bill;
        if(units<=100)
            {
            bill = units*5;
        }
        else if(units<=150)
            {
            bill = (100*5)+((units-100)*7);
        }
        else
            {
            bill = (100*5)+(50*7)+((units-150)*10);
        }
        IO.println("ELectricity Bill:"+bill);
    }
}
