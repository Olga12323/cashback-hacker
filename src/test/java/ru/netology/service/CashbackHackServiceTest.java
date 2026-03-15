import org.testng.annotations.Test;
import org.testng.Assert;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturn100WhenAmount900() {
        CashbackHackService service = new CashbackHackService();
        int expected = 100;
        int actual = service.remain(900);
        Assert.assertEquals(actual, expected, "Для суммы 900 должен быть кешбек 100");
    }

    @Test
    public void shouldReturn0WhenAmount1000() {
        CashbackHackService service = new CashbackHackService();
        int expected = 0;
        int actual = service.remain(1000);
        Assert.assertEquals(actual, expected, "Для суммы 1000 должен быть кешбек 0");
    }

    @Test
    public void shouldReturn900WhenAmount100() {
        CashbackHackService service = new CashbackHackService();
        int expected = 900;
        int actual = service.remain(100);
        Assert.assertEquals(actual, expected, "Для суммы 100 должен быть кешбек 900");
    }
}