package model;

public class Footprint {

    float t,e,f,gas,waste;
    float tC,eC,fC,gasC,wasteC,total;

    public Footprint(float t,float e,float f,float gas,float waste){
        this.t=t; this.e=e; this.f=f;
        this.gas=gas; this.waste=waste;

        tC = t * 0.5f;
        eC = e * 0.7f;
        fC = f * 0.3f;
        gasC = gas * 2.9f;
        wasteC = waste * 0.2f;

        total = tC + eC + fC + gasC + wasteC;
    }

    public float getTotal(){ return total; }
    public float getTC(){ return tC; }
    public float getEC(){ return eC; }
    public float getFC(){ return fC; }
    public float getGasC(){ return gasC; }
    public float getWasteC(){ return wasteC; }

    public float getT(){return t;}
    public float getE(){return e;}
    public float getF(){return f;}
    public float getGas(){return gas;}
    public float getWaste(){return waste;}
}