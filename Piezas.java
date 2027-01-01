package com.cafetecnologico.convertidor;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

/**
 * La ampliación de sonidos está en GitHub como texto base64, partida en piezas. Son dos ZIP y
 * cada uno tiene cuatro piezas. Aquí se unen, se decodifican y se comprueba que el ZIP sea exacto.
 */
final class Piezas {

    private Piezas() {}

    static final String CARPETA = "/raw/main/ampliacion-sonidos/";
    static final int PARTES = 2;
    static final int PIEZAS_POR_PARTE = 4;
    /** Bytes de texto que se descargan por cada parte. */
    static final long[] BYTES_PARTE = {15245892L, 15246608L};
    static final String[] SHA256_ZIP = {
        "66c628c96d375c1b6c541668bc4f1b96ea78e7d48c1ab4818eab3d42777e93e1",
        "578884f60c707cd1f8b60afba2e6a03fab4e33902b5ad3b312aac4af653aa058"
    };

    /** Los sonidos de la parte 1; todos los demás de la ampliación vienen en la parte 2. */
    static final List<String> DE_LA_PARTE_1 = Arrays.asList(
        "efecto-abeja-zumbido-35845.ogg",
        "efecto-alien-803951.ogg",
        "efecto-ametralladora-212606.ogg",
        "efecto-aplausos-178610.ogg",
        "efecto-aplausos-de-fondo-480687.ogg",
        "efecto-avion-453710.ogg",
        "efecto-bar-729329.ogg",
        "efecto-beep-103587.ogg",
        "efecto-bostezo-151240.ogg",
        "efecto-camion-405086.ogg",
        "efecto-cascada-696495.ogg",
        "efecto-chimenea-382616.ogg",
        "efecto-ciudad-825591.ogg",
        "efecto-cuenta-regresiva-264383.ogg",
        "efecto-error-192196.ogg",
        "efecto-error-493163.ogg",
        "efecto-espacio-509249.ogg",
        "efecto-estornudo-185415.ogg",
        "efecto-explosion-750822.ogg",
        "efecto-explosion-caricaturesca-805089.ogg",
        "efecto-explosion-game-425336.ogg",
        "efecto-fantasma-380511.ogg",
        "efecto-fuego-157185.ogg",
        "efecto-gente-481781.ogg",
        "efecto-grito-miedo-467283.ogg",
        "efecto-horno-431210.ogg",
        "efecto-horror-tension-177101.ogg",
        "efecto-latido-documental-418866.ogg",
        "efecto-lavadora-608720.ogg",
        "efecto-masticacion-429597.ogg",
        "efecto-metro-721022.ogg",
        "efecto-mono-773004.ogg",
        "efecto-motocicleta-450034.ogg",
        "efecto-motocicleta-518173.ogg",
        "efecto-motor-encendiendo-401554.ogg",
        "efecto-outro-470921.ogg",
        "efecto-pasos-concreto-807868.ogg",
        "efecto-pasos-grava-384890.ogg",
        "efecto-pasos-madera-148796.ogg",
        "efecto-pasos-nieve-384424.ogg",
        "efecto-piano-melody-665766.ogg",
        "efecto-piscina-817172.ogg",
        "efecto-playa-757932.ogg",
        "efecto-pop-619828.ogg",
        "efecto-pop-up-377020.ogg",
        "efecto-power-up-478343.ogg",
        "efecto-reloj-57211.ogg",
        "efecto-robot-252860.ogg",
        "efecto-ronquido-180336.ogg",
        "efecto-serpiente-siseo-541656.ogg",
        "efecto-silla-chirriando-689167.ogg",
        "efecto-sirena-692523.ogg",
        "efecto-sirena-ambulancia-811245.ogg",
        "efecto-sirena-antiaerea-828939.ogg",
        "efecto-sirena-bomberos-710537.ogg",
        "efecto-sirena-bomberos-787528.ogg",
        "efecto-suspiro-469103.ogg",
        "efecto-taladro-501174.ogg",
        "efecto-taladro-516606.ogg",
        "efecto-teclado-546046.ogg",
        "efecto-tension-477644.ogg",
        "efecto-tos-45577.ogg",
        "efecto-tsunami-613956.ogg",
        "efecto-viento-fuerte-146914.ogg",
        "efecto-volcan-181337.ogg",
        "efecto-zap-482235.ogg");

    static int parteDe(String archivo) {
        return DE_LA_PARTE_1.contains(archivo) ? 0 : 1;
    }

    /** "parte1-01.txt": parte y pieza se cuentan desde cero. */
    static String nombrePieza(int parte, int pieza) {
        return "parte" + (parte + 1) + "-0" + (pieza + 1) + ".txt";
    }

    /** Une las piezas en orden, decodifica (ignora espacios y saltos) y comprueba el SHA-256. */
    static void unir(File[] piezas, File zip, String sha256) throws Exception {
        List<InputStream> entradas = new ArrayList<>();
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        try {
            for (File f : piezas) entradas.add(new FileInputStream(f));
            try (InputStream in = Base64.getMimeDecoder().wrap(
                         new SequenceInputStream(Collections.enumeration(entradas)));
                 OutputStream out = new BufferedOutputStream(new FileOutputStream(zip))) {
                byte[] buf = new byte[32768];
                int n;
                while ((n = in.read(buf)) > 0) {
                    md.update(buf, 0, n);
                    out.write(buf, 0, n);
                }
            }
        } finally {
            for (InputStream e : entradas) e.close();
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : md.digest()) sb.append(String.format("%02x", b & 0xFF));
        if (!sb.toString().equals(sha256)) {
            zip.delete();
            throw new Exception("La descarga llegó incompleta o dañada. Vuelve a intentarlo.");
        }
    }
}
