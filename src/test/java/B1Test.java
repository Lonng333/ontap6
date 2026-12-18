import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class B1Test {
    public B1 b1;
    @BeforeEach
    public void Setup(){
        b1 = new B1();
    }

    @Test
    public void Test_01(){
        assertEquals(1800,b1.giadien(1));
    }
    @Test
    public void Test_02(){
        assertEquals(1800,b1.giadien(49));
    }
    @Test
    public void Test_03(){
        assertEquals(2000,b1.giadien(51));
    }
    @Test
    public void Test_04(){
        assertEquals(2000,b1.giadien(99));
    }
    @Test
    public void Test_05(){
        assertEquals(2500,b1.giadien(101));
    }
    @Test
    public void Test_06(){
        assertThrows(IllegalArgumentException.class,()->b1.giadien(-1));
    }

}