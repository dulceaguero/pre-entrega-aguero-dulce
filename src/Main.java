import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    ArrayList<Producto> productosDB = obtenerProductosPasteleria();
    int opcionUsuario;

    System.out.println("🌸 Bienvenida a Dulces Magnolias 🌸");

    while (true) {
      System.out.println("""
            Ingrese la opción que desea:
            0 - Salir de la aplicación
            1 - Crear Producto
            2 - Listar Productos
            3 - Búsqueda por nombre
            4 - Editar nombre del producto
            5 - Borrar producto
            """);

      opcionUsuario = entrada.nextInt();
      entrada.nextLine(); // limpiar buffer

      switch (opcionUsuario) {
        case 1 -> crearProducto(productosDB);
        case 2 -> listarProducto(productosDB);
        case 3 -> buscarProducto(productosDB);
        case 4 -> editarProducto(productosDB);
        case 5 -> borrarProducto(productosDB);
        case 0 -> {
          System.out.println("Gracias por elegirnos 💕 ¡Hasta pronto!");
          return;
        }
        default -> System.out.println("Opción incorrecta, intente de nuevo.");
      }
    }
  }

  public static void crearProducto(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese el nombre del nuevo producto: ");
    String nombre = entrada.nextLine();
    productos.add(new Producto(nombre));
    System.out.println("Producto agregado con éxito.");
    pausa();
  }

  public static void listarProducto(List<Producto> productos) {
    System.out.println("======================================");
    System.out.println("         LISTADO DE PRODUCTOS         ");
    System.out.println("======================================");

    if (productos.isEmpty()) {
      System.out.println("No hay productos para mostrar.");
    } else {
      int contador = 1;
      for (Producto producto : productos) {
        System.out.printf("%2d. %s%n", contador++, producto.getNombre());
      }
    }

    System.out.println("======================================");
    pausa();
  }

  public static void buscarProducto(List<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese el nombre del producto a buscar: ");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> encontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (estaIncluido(producto.getNombre(), busqueda)) {
        encontrados.add(producto);
      }
    }

    listarProducto(encontrados);
  }

  public static void editarProducto(ArrayList<Producto> productos) {
    int indice = obtenerIdProducto(productos);
    if (indice != -1) {
      Scanner entrada = new Scanner(System.in);
      Producto original = productos.get(indice);
      System.out.println("Producto actual: " + original.getNombre());
      System.out.print("Nuevo nombre: ");
      String nuevoNombre = entrada.nextLine();
      original.setNombre(nuevoNombre);
      System.out.println("Producto actualizado con éxito.");
    }
    pausa();
  }

  public static void borrarProducto(ArrayList<Producto> productos) {
    int indice = obtenerIdProducto(productos);
    if (indice != -1) {
      Producto eliminado = productos.remove(indice);
      System.out.println("Se eliminó: " + eliminado.getNombre());
    }
    pausa();
  }

  public static int obtenerIdProducto(List<Producto> productos) {
    listarProducto(productos);
    Scanner entrada = new Scanner(System.in);
    System.out.print("Ingrese el número del producto: ");
    int indice = entrada.nextInt() - 1;
    if (indice < 0 || indice >= productos.size()) {
      System.out.println("Índice inválido.");
      return -1;
    }
    return indice;
  }

  public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
    return nombreCompleto.toLowerCase().contains(nombreParcial.toLowerCase().trim());
  }

  public static void pausa() {
    Scanner entrada = new Scanner(System.in);
    System.out.println("Presione Enter para continuar...");
    entrada.nextLine();
    for (int i = 0; i < 30; i++) System.out.println();
  }

  public static ArrayList<Producto> obtenerProductosPasteleria() {
    ArrayList<Producto> productos = new ArrayList<>();

    productos.add(new Producto("Alfajor de chocolate"));
    productos.add(new Producto("Alfajor de maicena"));
    productos.add(new Producto("Tarta de frutilla"));
    productos.add(new Producto("Brownie con nuez"));
    productos.add(new Producto("Medialuna de manteca"));
    productos.add(new Producto("Chocotorta"));
    productos.add(new Producto("Cupcake de vainilla"));
    productos.add(new Producto("Lemon pie"));
    productos.add(new Producto("Bizcochuelo marmolado"));
    productos.add(new Producto("Cookies con chips de chocolate"));
    productos.add(new Producto("Tarta de manzana"));
    productos.add(new Producto("Alfajor triple"));
    productos.add(new Producto("Cheesecake"));
    productos.add(new Producto("Brownie clásico"));
    productos.add(new Producto("Cupcake de chocolate"));
    productos.add(new Producto("Galleta de avena"));
    productos.add(new Producto("Tarta de durazno"));
    productos.add(new Producto("Medialuna rellena"));
    productos.add(new Producto("Torta rogel"));
    productos.add(new Producto("Tarta de coco y dulce"));

    return productos;
  }
}