public class B1 {
    public int giadien(int wh){
        if(wh < 0 ) throw new IllegalArgumentException("so kwh 0 hop le");

        if(wh < 50){
            return  1800;
        }else if (wh < 100){
            return  2000;
        }
        return  2500;
    }
}
