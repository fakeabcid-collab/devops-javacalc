
public class Test_calculator
{
    public static void main(String[] args) {
        calculator c = new calculator();
        assert c.addition(4, 5)==9;
        assert c.subtraction(3,2)==1;
        assert c.multiplication(2,3)==6;
        assert c.division(4,2)==2;


    }
    
}