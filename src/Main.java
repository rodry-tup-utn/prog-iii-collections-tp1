import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Alumno> listaAlumnos = new ArrayList<>();
        listaAlumnos.add(new Alumno("Rodrigo", 8));
        listaAlumnos.add(new Alumno("Rocio", 8));
        listaAlumnos.add(new Alumno("Juan", 9));
        listaAlumnos.add(new Alumno("Clara", 9));
        listaAlumnos.add(new Alumno("Hernan", 7));
        listaAlumnos.add(new Alumno("Gisela", 7));

        for (Alumno alumno: listaAlumnos) {
            System.out.println(alumno);
        }
    }
}