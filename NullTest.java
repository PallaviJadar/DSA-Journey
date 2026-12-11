class NullTest
{
static void f(String... s) 
{
  System.out.println(s == null);
  IO.println(s);
}
void main() 
{
    f(null);
}

}
