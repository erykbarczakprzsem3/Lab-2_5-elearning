// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
    int a;
    System.out.println("Liczby parzyste od 1 do 100: ");
    for (a = 1; a <= 100; a++)
      if (a % 2 == 0)
        System.out.println(a);
  }
}

// @Test
// void addition() {
// assertEquals(2, 1 + 1);
// }