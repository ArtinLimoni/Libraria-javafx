package model;

public class Libri {
    private int id;
    private String titulli;
    private String autori;
    private int viti;
    private double cmimi;

    public Libri(int id, String titulli, String autori, int viti, double cmimi) {
        this.id = id;
        this.titulli = titulli;
        this.autori = autori;
        this.viti = viti;
        this.cmimi = cmimi;
    }

    public int getId() { return id; }
    public String getTitulli() { return titulli; }
    public String getAutori() { return autori; }
    public int getViti() { return viti; }
    public double getCmimi() { return cmimi; }

    @Override
    public String toString() {
        return id + " | " + titulli + " | " + autori + " | " + viti + " | " + cmimi + " EUR";
    }
}

