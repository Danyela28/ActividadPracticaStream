package tgarciaactividadpractica;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import tgarciaactividadpractica.Clases.Usuario;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TGarciaActividadPractica {

    private static final String REGEX = "^([a-zA-Z]+-[a-zA-Z]+-\\d{2}/\\d{2}/\\d{4}-[a-zA-Z]+-[HM])(\\+[a-zA-Z]+-[a-zA-Z]+-\\d{2}/\\d{2}/\\d{4}-[a-zA-Z]+-[HM])*$";

    public static void main(String[] args) {
        Path archivo = Paths.get("C:/Users/digis/OneDrive/Documentos/Talia Daniela Garcia Ramirez/Usuario.txt");

        try (Stream<String> lineasStream = Files.lines(archivo)) {
             List<Usuario> usuarios = lineasStream
             .flatMap(linea -> Arrays.stream(linea.split(Pattern.quote("+"))))
             .map(TGarciaActividadPractica::cUser)
             .collect(Collectors.toList());

            // Obtener la persona mayor de edad más joven
            Optional<Usuario> usuarioMasJoven = usuarios.stream()
                .filter(u -> u.getEdad() >= 18)
                .min(Comparator.comparingInt(Usuario::getEdad));

            System.out.println("--- Persona mayor de edad más joven ---");
            usuarioMasJoven.ifPresentOrElse(
                u -> System.out.println(u),
                () -> System.out.println("No se encontró ningún adulto."));

            // Obtener las personas con correo de Hotmail
            List<Usuario> hotmailUsers = usuarios.stream()
                .filter(u -> u.getCorreo().toLowerCase().contains("@hotmail"))
                .collect(Collectors.toList());

            System.out.println("\n--- Personas con correo de Hotmail ---");
            hotmailUsers.forEach(System.out::println);

            // Obtener las personas hombres
            List<Usuario> hombres = usuarios.stream()
                .filter(u -> u.getGenero().trim().equalsIgnoreCase("H"))
                .collect(Collectors.toList());

            System.out.println("\n--- Personas que son hombres ---");
            hombres.forEach(System.out::println);

            // Obtener las personas mujeres
            List<Usuario> mujeres = usuarios.stream()
                .filter(u -> u.getGenero().trim().equalsIgnoreCase("M"))
                .collect(Collectors.toList());

            System.out.println("\n--- Personas que son mujeres ---");
            mujeres.forEach(System.out::println);
            
         } catch (Exception e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    private static Usuario cUser(String datosUsuario) {
        String[] parte = datosUsuario.split("-");
        String nombre = parte[0];
        String dominio = parte[1];
        String fechaStr = parte[2];
        String apellido = parte[3];
        String genero = parte[4];

         // a)Primera letra en mayusculas
        String nombreCompleto = capitalize(nombre) + " " + capitalize(apellido);

        // b) formato de la fecha
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaNacimiento = LocalDate.parse(fechaStr, formatter);

        // c)edad
        int edad = (int) ChronoUnit.YEARS.between(fechaNacimiento, LocalDate.now());

        // d)id
        String id = nombre.substring(0, 2) + edad + genero;
        String randomDigits = new Random().ints(4, 0, 10)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining());
        id += randomDigits;

        // e)Correo
        String correo = nombre + "." + edad + "." + id + "@" + dominio + ".com";

        return new Usuario(nombreCompleto, edad, genero, fechaNacimiento, correo, id);
    }

    private static String capitalize(String string) {
        if (string == null || string.isEmpty()) {
            return string;
    }
        return string.substring(0, 1).toUpperCase() + string.substring(1).toLowerCase();
    }
}
    
