import java.util.ArrayList;
import java.util.List;

public class XeService {
    private final List<Xe> x = new ArrayList<>();

    public List<Xe> getX() {
        return x;
    }
    public Xe ttm(String maXe){
        for (Xe xe:x) {
            if(xe.getMaXe().equals(maXe)){
                return  xe;
            }
        }
        return null;
    }
    public void them(Xe xe){
        validate(xe);
        x.add(xe);
    }

    public boolean sua(Xe xenews){
        validate(xenews);
        if(ttm(xenews.getMaXe()) == null)
            throw new IllegalArgumentException(" 0 thấy hop le");
        if (xenews == null) throw new IllegalArgumentException("ma xe  0 đúng");
        Xe xecu = ttm(xenews.getMaXe());
        xecu.setMaXe(xenews.getMaXe());
        xecu.setTenXe(xenews.getTenXe());
        xecu.setNamSanXuat(xenews.getNamSanXuat());
        xecu.setHangXe(xenews.getHangXe());
        xecu.setGiaBan(xenews.getGiaBan());
        return true;
    }


    public void validate(Xe xe){
        if (xe == null) 
            throw new IllegalArgumentException("ma xe 0 đc để trống");
        if(xe.getMaXe()== null || xe.getMaXe().trim().isEmpty())
            throw new IllegalArgumentException("ma xe 0 hop le");
        if(xe.getTenXe()== null || xe.getTenXe().trim().isEmpty())
            throw new IllegalArgumentException(" ten xe 0 hop le");
        if(xe.getHangXe()== null || xe.getHangXe().trim().isEmpty())
            throw new IllegalArgumentException(" xe 0 hop le");
        if(xe.getNamSanXuat() < 0)
            throw new IllegalArgumentException(" nsx xe 0 hop le");
        if(xe.getGiaBan() < 100f || xe.getGiaBan() > 5000f)
            throw new IllegalArgumentException(" gia ban xe 0 hop le");
    }
}
