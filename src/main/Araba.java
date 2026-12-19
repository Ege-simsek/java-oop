package main;


public class Araba extends Tasit {
    
    private String arabayaOzel;

    public Araba( String arabayaOzel, int tekerSayisi, String renk, int hiz, String markaModel) {
        super(tekerSayisi, renk, hiz, markaModel);
        this.arabayaOzel = arabayaOzel;
    }
    
    public String getArabayaOzel() {
        return arabayaOzel;
    }
    
    public void setArabayaOzel(String arabayaOzel) {
        this.arabayaOzel = arabayaOzel;
    }
    
    public void DriftYap() {
        System.out.println( getMarkaModel() + " Drift Yapıyor... " + this.arabayaOzel );
    }
    
    @Override
    public void Hizlan() {
        setHiz(getHiz() + 20);
        System.out.println( getMarkaModel() + " Araba hizlaniyor..." + " Anlik hizi " + getHiz() );
    }
    
    @Override
    public void Yavasla() {
        setHiz(getHiz() - 5);
        System.out.println(getMarkaModel() + " Araba yavasliyor..." + " Anlik hizi " + getHiz());
    }
    
    @Override
    public void BilgiGoster() {
        super.BilgiGoster();
        System.out.println("Arabaya Ozel = " + this.arabayaOzel);
    }
    
    
}
