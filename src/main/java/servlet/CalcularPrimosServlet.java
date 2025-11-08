package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet: CalcularPrimosServlet
 *
 * Autor: Gabriel Quijije Pazmiño
 * Fecha: 07/11/2025
 *
 * Descripción:
 * Este servlet recibe por GET dos parámetros (inicio y fin) desde un formulario HTML,
 * calcula los números primos en el intervalo [inicio, fin] y devuelve una página HTML
 * con el resultado: la lista de primos y la cantidad encontrada.
 *
 * Además provee un enlace que llama al servlet /descargarPDF para generar un PDF con
 * el mismo resultado.
 *
 * Nota: la URL para acceder a este servlet (por la anotación) es "/calcularPrimos".
 */
@WebServlet("/calcularPrimos") // Mapea este servlet a la ruta /calcularPrimos
public class CalcularPrimosServlet extends HttpServlet {

    /**
     * doGet:
     * Método que maneja las solicitudes HTTP GET.
     * Recibe los parámetros "inicio" y "fin" desde el request, calcula los primos
     * y escribe la respuesta en formato HTML en el response.
     *
     * @param request  Objeto que contiene la información enviada por el cliente (parámetros, headers, etc).
     * @param response Objeto que se utiliza para enviar la respuesta al cliente (HTML, cabeceras, etc).
     * @throws IOException Si ocurre un error de entrada/salida al escribir la respuesta.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        // --- LECTURA DE PARÁMETROS ---
        // Obtenemos el parámetro "inicio" enviado desde el formulario.
        // request.getParameter devuelve un String o null si no existe el parámetro.
        // Integer.parseInt convierte la cadena a entero; puede lanzar NumberFormatException
        // si la cadena no representa un número válido. (No se maneja aquí para mantener
        // el código simple; en producción se debería validar.)
        int inicio = Integer.parseInt(request.getParameter("inicio"));

        // Obtenemos el parámetro "fin" de la misma forma que "inicio".
        int fin = Integer.parseInt(request.getParameter("fin"));


        // --- CÁLCULO DE NÚMEROS PRIMOS ---
        // Llamamos al método obtenerPrimos que devuelve una lista con todos los números
        // primos en el rango [inicio, fin].
        List<Integer> primos = obtenerPrimos(inicio, fin);

        // --- PREPARAR RESPUESTA HTML ---
        // Definimos el tipo de contenido que vamos a devolver (HTML con codificación por defecto).
        response.setContentType("text/html");

        // Obtenemos un PrintWriter para escribir el cuerpo de la respuesta (el HTML).
        PrintWriter out = response.getWriter();


        // --- GENERAR HTML ---
        // Empezamos a escribir la estructura básica del documento HTML.
        out.println("<html>");
        out.println("<head><title>Resultado de los numeros Primos</title></head>");
        out.println("<body>");

        // Título de la página con el resultado.
        out.println("<h2>Resultado del calculo de los numeros que son primos</h2>");

        // Mostramos el rango ingresado por el usuario.
        // Usamos strong para resaltar el rango en la salida.
        out.println("<p>Rango ingresado: <strong>" + inicio + " - " + fin + "</p>");

        // Mostramos la cantidad de números primos encontrados (tamaño de la lista).
        out.println("<p>Cantidad de los numerps primos encontrados: <strong>" + primos.size() + "</strong></p>");

        // Encabezado para la lista de primos.
        out.println("<p>Lista de los numeros q son primos:</p>");

        // Imprimimos la lista completa tal cual (ArrayList.toString produce una representación tipo [2, 3, 5, ...]).
        out.println("<p>" + primos + "</p>");

        // Espacio y enlace para descargar el resultado en PDF.
        // Este enlace invoca el servlet /descargarPDF pasando los mismos parámetros inicio y fin.
        out.println("<br>");
        out.println("<a href='descargarPDF?inicio=" + inicio + "&fin=" + fin + "'>Descargar resultado en PDF</a>");

        // Enlace para volver al formulario (index.html).
        out.println("<br><br>");
        out.println("<a href='index.html'>Volver al inicio</a>");

        // Cerramos las etiquetas HTML.
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * obtenerPrimos:
     * Recorre el intervalo [inicio, fin] y construye una lista con los números primos encontrados.
     *
     * @param inicio Valor inicial del rango (incluido).
     * @param fin    Valor final del rango (incluido).
     * @return Lista de enteros que son primos dentro del rango.
     */
    private List<Integer> obtenerPrimos(int inicio, int fin) {
        // Creamos la lista que contendrá los primos hallados.
        List<Integer> lista = new ArrayList<>();

        // Recorremos desde inicio hasta fin (inclusive).
        // Si inicio > fin, este bucle no agregará nada; en versiones mejoradas podríamos intercambiar.
        for (int i = inicio; i <= fin; i++) {
            // Si el número i es primo, lo añadimos a la lista.
            if (esPrimo(i)) {
                lista.add(i);
            }
        }
        // Devolvemos la lista de primos.
        return lista;
    }

    /**
     * esPrimo:
     * Determina si un número n es primo.
     *
     * Regla básica: un número es primo si es mayor o igual a 2 y no tiene divisores distintos de 1 y sí mismo.
     * Implementación: comprobamos divisibilidad desde 2 hasta la raíz cuadrada de n.
     *
     * @param n Número a evaluar.
     * @return true si n es primo; false en caso contrario.
     */
    private boolean esPrimo(int n) {
        // Números menores que 2 no son primos.
        if (n < 2) return false;

        // Iteramos desde 2 hasta la raíz cuadrada de n.
        // Si encontramos un divisor exacto, retornamos false.
        // Usamos Math.sqrt(n) para reducir iteraciones.
        for (int i = 2; i <= Math.sqrt(n); i++) {
            // Si n es divisible por i, entonces no es primo.
            if (n % i == 0) return false;
        }

        // Si no encontramos divisores, entonces n es primo.
        return true;
    }
}
