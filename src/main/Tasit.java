package main;


public abstract class Tasit {
    
    private int tekerSayisi;
    private String renk;
    private int hiz;
    private String markaModel;
    
    
    Tasit(int tekerSayisi , String renk , int hiz , String markaModel) {
        
        this.tekerSayisi = tekerSayisi;
        this.renk = renk;
        this.hiz = hiz;
        this.markaModel = markaModel;
                
    }
    
    public int getTekerSayisi() {
        return tekerSayisi;
    }
    
    public void setTekerSayisi(int tekerSayisi) {
        this.tekerSayisi = tekerSayisi;
    }
    
    public String getRenk() {
        return renk;
    }
    
    public void setRenk(String renk) {
        this.renk = renk;
    }
    
    public int getHiz() {
        return hiz;
    }
    
    public void setHiz(int hiz) {
        this.hiz = hiz;
    }
    
    public String getMarkaModel() {
        return markaModel;
    }
    
    public void setMarkaModel(String markaModel) {
        this.markaModel = markaModel;
    }
    
    
    public abstract void Hizlan();
        
    public abstract void Yavasla(); 
        
    
    
    
    public void BilgiGoster() {
        System.out.println(
            "Marka/Model: " + this.markaModel +
            " | Renk: " + this.renk +
            " | Teker: " + this.tekerSayisi +
            " | Hiz: " + this.hiz
        );
    }
    
    
    
}
