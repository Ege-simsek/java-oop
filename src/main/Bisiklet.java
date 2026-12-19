package main;


public class Bisiklet extends Tasit{
    
    private String bisikletOzel;

    public Bisiklet(String bisikletOzel, int tekerSayisi, String renk, int hiz, String markaModel) {
        super(tekerSayisi, renk, hiz, markaModel);
        this.bisikletOzel = bisikletOzel;
    }
    
    public String getBisikletOzel() {
        return bisikletOzel;
    }
    
    public void setBisikletOzel(String bisikletOzel) {
        this.bisikletOzel = bisikletOzel;
    }
    
    public void OnKaldir() {
        System.out.println(getMarkaModel() + " On kaldırıyor... " + this.bisikletOzel);
    }
    
    @Override
    public void Hizlan() {
        setHiz(getHiz() + 5);
        System.out.println( getMarkaModel() + " Bisiklet hizlaniyor..." + " Anlik hizi " + getHiz() );
    }
    
    @Override
    public void Yavasla() {
        setHiz(getHiz() - 5);
        System.out.println(getMarkaModel() + " Bisiklet yavasliyor..." + " Anlik hizi " + getHiz());
    }
    
    @Override
    public void BilgiGoster() {
        super.BilgiGoster();
        System.out.println("Bisiklete Ozel = " + this.bisikletOzel);
    }
    
}
