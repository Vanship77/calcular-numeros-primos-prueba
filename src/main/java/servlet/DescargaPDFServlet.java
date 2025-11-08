package servlet;

// Importamos las librerías necesarias para generar el documento PDF
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

// Importamos las librerías de Jakarta Servlet
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Librerías básicas de Java
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet: DescargaPDFServlet
 *
 * Autor: Gabriel Quijije Pazmiño
 * Fecha: 07/11/2025
 *
 * Descripción:
 * Este servlet genera un archivo PDF con el resultado del cálculo de números primos.
 * Recibe dos parámetros (inicio y fin) enviados desde el servlet CalcularPrimosServlet,
 * calcula los números primos dentro del rango y genera un documento PDF con:
 *  - El rango ingresado
 *  - La cantidad de números primos encontrados
 *  - La lista completa de los números primos
 *
 * Además, se configura la cabecera HTTP para que el navegador descargue directamente el PDF.
 *
 * La ruta de acceso a este servlet es: /descargarPDF
 */
@WebServlet("/descargarPDF") // Define el nombre con el que se accede al servlet en la URL
public class DescargaPDFServlet extends HttpServlet {

    /**
     * doGet:
     * Este método se ejecuta cuando el usuario accede al servlet por método GET.
     * Se encarga de obtener los parámetros, calcular los primos y generar el PDF.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        // --- LECTURA DE PARÁMETROS ---
        // Obtenemos los valores enviados desde el enlace del otro servlet (inicio y fin)
        // request.getParameter devuelve un String, por eso se convierte a int.
        int inicio = Integer.parseInt(request.getParameter("inicio"));
        int fin = Integer.parseInt(request.getParameter("fin"));

        // --- CÁLCULO DE LOS NÚMEROS PRIMOS ---
        // Llamamos al método obtenerPrimos para generar la lista de números primos dentro del rango.
        List<Integer> primos = obtenerPrimos(inicio, fin);

        // --- CONFIGURACIÓN DE LA RESPUESTA ---
        // Indicamos al navegador que la respuesta será un archivo PDF.
        response.setContentType("application/pdf");

        // Configuramos la cabecera para forzar la descarga con un nombre predeterminado.
        response.setHeader("Content-Disposition", "attachment; filename=resultado_primos.pdf");

        // --- GENERACIÓN DEL DOCUMENTO PDF ---
        try {
            // Creamos un nuevo documento PDF usando la librería iText.
            Document documento = new Document();

            // Conectamos el documento con la salida del navegador.
            PdfWriter.getInstance(documento, response.getOutputStream());

            // Abrimos el documento para comenzar a escribir dentro de él.
            documento.open();

            // Agregamos el contenido al PDF.
            documento.add(new Paragraph("CALCULO DE LOS NUMEROS PRIMOS"));
            documento.add(new Paragraph("Rango de los numeros ingresados: " + inicio + " - " + fin));
            documento.add(new Paragraph("Cantidad de los numeros que son primos: " + primos.size()));
            documento.add(new Paragraph("Lista de los numeros que son primos:"));
            documento.add(new Paragraph(primos.toString()));

            // Cerramos el documento para finalizar la escritura.
            documento.close();
        } catch (Exception e) {
            // Si ocurre un error al generar el PDF, se imprime el error en la consola.
            e.printStackTrace();
        }
    }

    /**
     * obtenerPrimos:
     * Genera una lista con todos los números primos dentro del rango recibido.
     *
     * @param inicio valor inicial del rango
     * @param fin valor final del rango
     * @return lista de números primos dentro del rango
     */
    private List<Integer> obtenerPrimos(int inicio, int fin) {
        // Creamos una lista vacía para guardar los primos encontrados.
        List<Integer> lista = new ArrayList<>();

        // Recorremos el rango desde el inicio hasta el fin (inclusive).
        for (int i = inicio; i <= fin; i++) {
            // Si el número actual es primo, lo agregamos a la lista.
            if (esPrimo(i)) {
                lista.add(i);
            }
        }
        // Retornamos la lista completa de primos.
        return lista;
    }

    /**
     * esPrimo:
     * Verifica si un número dado es primo o no.
     *
     * @param n número a evaluar
     * @return true si el número es primo, false si no lo es
     */
    private boolean esPrimo(int n) {
        // Los números menores a 2 no son primos.
        if (n < 2) return false;

        // Verificamos divisores desde 2 hasta la raíz cuadrada del número.
        for (int i = 2; i <= Math.sqrt(n); i++) {
            // Si el número es divisible por otro distinto de 1 y de sí mismo, no es primo.
            if (n % i == 0) return false;
        }

        // Si no encontramos ningún divisor, el número es primo.
        return true;
    }
}
