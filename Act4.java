import java.io.*;
import java.nio.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

static class AddressBook {
    Path path = Path.of("agenda.csv");
    HashMap<String, String> contactos = new HashMap<>();
    String numero;
    String nombre;

    void load() {
        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
            if (!Files.isWritable(path)) {
                System.exit(0);
            }
        } catch (IOException e) {
            System.out.println("Ocurrio un error en la lectura de datos.");
        }
    }

    void save() {
        for (Map.Entry<String, String> entry : contactos.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            try (BufferedWriter writer = Files.newBufferedWriter(path)) {
                writer.write("{" + key + "},{" + value + "}" + "," + "\n");
            } catch (IOException e) {
                System.out.println("Ocurrio un error en la escritura de datos.");
            }
        }
    }

     void list() {
        for (Map.Entry<String, String> entry : contactos.entrySet()) {
            numero = entry.getKey();
            nombre = entry.getValue();
            System.out.print("{" + numero + "} : ");
            System.out.println("{" + nombre + "}");
        }
        System.out.println("");
    }

    void create() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        nombre = scanner.nextLine();
        System.out.print("Numero: ");
        numero = scanner.nextLine();
        System.out.println();
        contactos.put(numero, nombre);
    }

    void delete() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero que desea borrar: ");
        numero = scanner.nextLine();
        contactos.remove(numero);
    }
}

public static void main(String[] args) {
    AddressBook book = new AddressBook();
    Scanner scanner = new Scanner(System.in);

    do {
        System.out.println("Seleccione una de las siguientes opciones:");
        System.out.println("list: Mostrar contactos");
        System.out.println("create: Crear contacto");
        System.out.println("delete: Borrar contacto");
        System.out.println("end: Terminar programa");
        System.out.println();

        switch (scanner.nextLine()) {
            case "list", "List":
                book.list();
                break;

            case "create", "Create":
                book.load();
                book.create();
                book.save();
                break;

            case "delete", "Delete":
                book.delete();
                break;

            case "end", "End":
                System.exit(0);
                break;
        }
    } while (true);
}