import java.util.ArrayList;
import java.util.List;



//prob 2
import java.util.ArrayList;
import java.util.List;

public class Student {
    private String nume;
    private String grupa;
    private List<Integer> note;

    public Student(String nume, String grupa) {
        this.nume = nume;
        this.grupa = grupa;
        this.note = new ArrayList<Integer>();
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getGrupa() {
        return grupa;
    }

    public void setGrupa(String grupa) {
        this.grupa = grupa;
    }

    public List<Integer> getNote() {
        return note;
    }

    public void addNote(int nota) {
        note.add(nota);
    }

    public double getMedie() {
        if (note.isEmpty()) return 0;
        double suma = 0;
        for (int n : note) {
            suma += n;
        }
        return suma / note.size();
    }

    public int getNumarRestante() {
        int restante = 0;
        for (int n : note) {
            if (n < 5) restante++;
        }
        return restante;
    }
}







