public class CharacterCheck {
    void main() {
        char ch = 'A';
        if(ch >= 'A' && ch <= 'Z'){
            IO.println("Uppercase");
        }else if(ch >= 'a' && ch <= 'z'){
            IO.println("Lowercase");
        }else{
            IO.println("Not an alphabet");
        }
    }
}
