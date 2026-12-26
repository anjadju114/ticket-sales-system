package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Blagajnik implements ApstraktniDomenskiObjekat {

    private Long idBlagajnik;
    private String ime;
    private String prezime;
    private String username;
    private String password;

    public Blagajnik() {
    }

    public Blagajnik(Long idBlagajnik, String ime, String prezime, String username, String password) {
        this.idBlagajnik = idBlagajnik;
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.password = password;
    }

    public Long getIdBlagajnik() {
        return idBlagajnik;
    }

    public void setIdBlagajnik(Long idBlagajnik) {
        this.idBlagajnik = idBlagajnik;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final Blagajnik other = (Blagajnik) obj;
        return java.util.Objects.equals(this.idBlagajnik, other.idBlagajnik);
    }
    
    @Override
    public String toString() {
        return ime + " " + prezime + " (" + username + ")";
    }

    @Override
    public String nazivTabele() {
        return "blagajnik";
    }

    @Override
    public String alijas() {
        return "b";
    }

    @Override
    public String join() {
         return "";
    }

    @Override
    public String koloneZaInsert() {
        return "(ime, prezime, username, password)";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + ime + "','" + prezime + "','" + username + "','" + password + "'";
    }

    @Override
    public String vrednostiZaUpdate() {
         return "ime = '" + ime + "', prezime = '" + prezime + "', username = '" + username + "', password = '" + password + "'";
    }

    @Override
    public String uslov() {
       return "idBlagajnik = " + idBlagajnik;
    }

    @Override
    public String dodatniUslov() {
        StringBuilder uslov = new StringBuilder(" WHERE 1=1");
        if (username != null && !username.trim().isEmpty()) uslov.append(" AND b.username = '").append(username.trim()).append("'");
        return uslov.toString();
    }

    @Override
    public ArrayList<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Blagajnik b = new Blagajnik();
            b.setIdBlagajnik(rs.getLong("idBlagajnik"));
            b.setIme(rs.getString("ime"));
            b.setPrezime(rs.getString("prezime"));
            b.setUsername(rs.getString("username"));
            b.setPassword(rs.getString("password"));
            lista.add(b);
        }
        return lista;
    }
}
