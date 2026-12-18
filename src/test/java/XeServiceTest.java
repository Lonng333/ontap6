import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class XeServiceTest {
    public XeService xeService;
    @BeforeEach
    public void SetUp(){
        xeService = new XeService();
        xeService.them(new Xe("XE01","Lambo","VF",2009,1500f));
    }

    public Xe gb(float gb){
        return new Xe("XE01","Lambo","VF",2009,gb);
    }

    @Test
    public void Test1(){
        boolean thucte = xeService.sua(gb(2000f));
        assertTrue(thucte);
        assertEquals(2000f,xeService.ttm("XE01").getGiaBan());
    }
    @Test
    public void Test2(){
        boolean thucte = xeService.sua(gb(5000f));
        assertTrue(thucte);
        assertEquals(5000f,xeService.ttm("XE01").getGiaBan());
    }
    @Test
    public void Test3(){
        boolean thucte = xeService.sua(gb(100f));
        assertTrue(thucte);
        assertEquals(100f,xeService.ttm("XE01").getGiaBan());
    }
    @Test
    public void Test4(){
        assertThrows(IllegalArgumentException.class,()->xeService.sua(gb(99)));
    }
    @Test
    public void Test5(){
        assertThrows(IllegalArgumentException.class,()->xeService.sua(gb(5001)));
    }

}