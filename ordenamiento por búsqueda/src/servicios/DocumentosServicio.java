package servicios;

import modelos.Predio;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;



public class DocumentosServicio {

    private static List<Predio> predios = Collections.emptyList();

    private static String[] encabezados = new String[] {
        "#",
        "NPN",
        "Municipio",
        "Dirección",
        "Ficha"
};

    public static String[] getEncabezados() {
        return encabezados;
    }

    public static void cargar(String nombreArchivo) {

        try {

            var lineas = Files.lines(Paths.get(nombreArchivo));

            predios = lineas
                    .skip(1)
                    .map(linea -> linea.split(","))
                    .map(partes -> new Predio(
                            partes[0],
                            partes[1],
                            partes[2],
                            partes[3]))
                    .collect(Collectors.toList());

        } catch (Exception e) {

            predios = Collections.emptyList();
        }
    }

    public static void mostrar(JTable tbl) {

        var datos = predios.stream()
                .map(predio -> new String[] {
        String.valueOf(predios.indexOf(predio) + 1),
        predio.getNpn(),
        predio.getMunicipio(),
        predio.getDireccion(),
        predio.getFicha()
})
                .collect(Collectors.toList())
                .toArray(String[][]::new);

        var dtm = new DefaultTableModel(datos, encabezados);

        tbl.setModel(dtm);
    }

    // ==========================================
    // COMPARAR
    // ==========================================

    private static boolean esMayor(
        Predio p1,
        Predio p2,
        int criterio) {

    switch (criterio) {

        case 0:
            return p1.getNpn()
                    .compareToIgnoreCase(
                            p2.getNpn()) > 0;

        case 1:
            return p1.getMunicipio()
                    .compareToIgnoreCase(
                            p2.getMunicipio()) > 0;

        case 2:
            return p1.getDireccion()
                    .compareToIgnoreCase(
                            p2.getDireccion()) > 0;

        case 3:
            return p1.getFicha()
                    .compareToIgnoreCase(
                            p2.getFicha()) > 0;

        default:
            return false;
    }
    
 } 
    // ==========================================
    // INTERCAMBIAR
    // ==========================================

    private static void intercambiar(int i, int j) {

        if (0 <= i &&
                i < predios.size() &&
                0 <= j &&
                j < predios.size()) {

            var aux = predios.get(i);

            predios.set(i, predios.get(j));

            predios.set(j, aux);
        }
    }

    

   

    // ==========================================
    // QUICK SORT
    // ==========================================

    private static int getPivote(
        int inicio,
        int fin,
        int criterio) {

    Predio pivote =
            predios.get(inicio);

    int izquierda = inicio + 1;
    int derecha = fin;

    while (izquierda <= derecha) {

        while (izquierda <= fin &&
                !esMayor(
                        pivote,
                        predios.get(izquierda),
                        criterio)) {

            izquierda++;
        }

        while (derecha > inicio &&
                esMayor(
                        pivote,
                        predios.get(derecha),
                        criterio)) {

            derecha--;
        }

        if (izquierda < derecha) {

            intercambiar(
                    izquierda,
                    derecha);
        }
    }

    intercambiar(
            inicio,
            derecha);

    return derecha;
}

   private static void ordenarRapido(
        int inicio,
        int fin,
        int criterio) {

    if (inicio >= fin) {
        return;
    }

    int pivote =
            getPivote(
                    inicio,
                    fin,
                    criterio);

    ordenarRapido(
            inicio,
            pivote - 1,
            criterio);

    ordenarRapido(
            pivote + 1,
            fin,
            criterio);
}

public static void ordenarRapido(
        int criterio) {

    if (predios == null ||
            predios.size() <= 1) {

        return;
    }

    ordenarRapido(
            0,
            predios.size() - 1,
            criterio);
}
    // ==========================================
    // MERGE SORT
    // ==========================================

    public static void ordenarMezcla(int criterio) {

        ordenarMezclaRecursivo(
                0,
                predios.size() - 1,
                criterio);
    }

    private static void ordenarMezclaRecursivo(
            int izquierda,
            int derecha,
            int criterio) {

        if (izquierda < derecha) {

            int medio = (izquierda + derecha) / 2;

            ordenarMezclaRecursivo(
                    izquierda,
                    medio,
                    criterio);

            ordenarMezclaRecursivo(
                    medio + 1,
                    derecha,
                    criterio);

            mezclar(
                    izquierda,
                    medio,
                    derecha,
                    criterio);
        }
    }

    private static void mezclar(
            int izquierda,
            int medio,
            int derecha,
            int criterio) {

        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        Predio[] izquierdaArray = new Predio[n1];
        Predio[] derechaArray = new Predio[n2];

        // Copiar datos

        for (int i = 0; i < n1; i++) {

            izquierdaArray[i] =
                    predios.get(izquierda + i);
        }

        for (int j = 0; j < n2; j++) {

            derechaArray[j] =
                    predios.get(medio + 1 + j);
        }

        int i = 0;
        int j = 0;
        int k = izquierda;

        // Mezclar

        while (i < n1 && j < n2) {

            if (!esMayor(
                    izquierdaArray[i],
                    derechaArray[j],
                    criterio)) {

                predios.set(k, izquierdaArray[i]);

                i++;

            } else {

                predios.set(k, derechaArray[j]);

                j++;
            }

            k++;
        }

        // Sobrantes izquierda

        while (i < n1) {

            predios.set(k, izquierdaArray[i]);

            i++;
            k++;
        }

        // Sobrantes derecha

        while (j < n2) {

            predios.set(k, derechaArray[j]);

            j++;
            k++;
        }
    }
// ==========================================
// OBTENER VALOR SEGÚN CRITERIO
// ==========================================

private static String obtenerValor(
        Predio p,
        int criterio) {

    switch (criterio) {

        case 0:
            return p.getNpn();

        case 1:
            return p.getMunicipio();

        case 2:
            return p.getDireccion();

        case 3:
            return p.getFicha();

        default:
            return "";
    }
}

// ==========================================
// BÚSQUEDA BINARIA
// ==========================================

private static int busquedaBinaria(
        String texto,
        int criterio) {

    int izquierda = 0;
    int derecha = predios.size() - 1;

    texto = texto.toLowerCase();

    while (izquierda <= derecha) {

        int medio =
                (izquierda + derecha) / 2;

        String valor =
                obtenerValor(
                        predios.get(medio),
                        criterio)
                                .toLowerCase();

        if (valor.contains(texto)) {

            return medio;
        }

        if (valor.compareTo(texto) < 0) {

            izquierda = medio + 1;

        } else {

            derecha = medio - 1;
        }
    }

    return -1;
}

// ==========================================
// BUSCAR
// ==========================================

public static List<Predio> buscar(
        String texto,
        int criterio) {

    List<Predio> resultado =
            new ArrayList<>();

    texto = texto.toLowerCase();

    for (Predio p : predios) {

    String valor =
            obtenerValor(
                    p,
                    criterio)
                            .toLowerCase();

    if (valor.startsWith(texto)) {

        resultado.add(p);
    }
}

    return resultado;
}

// ==========================================
// MOSTRAR RESULTADO DE BÚSQUEDA
// ==========================================

public static void mostrarBusqueda(
        JTable tbl,
        List<Predio> lista) {

    String[][] datos =
            new String[lista.size()][5];

    for (int i = 0; i < lista.size(); i++) {

        Predio p = lista.get(i);

        datos[i][0] =
                String.valueOf(i + 1);

        datos[i][1] =
                p.getNpn();

        datos[i][2] =
                p.getMunicipio();

        datos[i][3] =
                p.getDireccion();

        datos[i][4] =
                p.getFicha();
    }

    tbl.setModel(
            new DefaultTableModel(
                    datos,
                    encabezados));
}
}
