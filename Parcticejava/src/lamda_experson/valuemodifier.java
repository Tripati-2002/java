package lamda_experson;

import java.util.function.Consumer;

public class valuemodifier {
public static void modifyValue(int value, Consumer<Integer>a)
{
	a.accept(value);
}
	public static void main(String[] args) {
		
int icermentValue =3;
int samelValuie=5;
Consumer<Integer> doubleValue = v -> System.out.println(v*2);
Consumer<Integer> IncerementValu = v -> System.out.println(v+icermentValue);
Consumer <Integer> SqueringValu = v-> IO.println(v*v);

modifyValue(samelValuie,doubleValue);
modifyValue(samelValuie,IncerementValu);
modifyValue(samelValuie,SqueringValu);







	}

}
