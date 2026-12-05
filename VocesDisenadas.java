package com.cafetecnologico.convertidor;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/** Voces creadas con Diseño de voz (versión 1.12.0): datos, guardado y reparto en conversaciones. */
final class VocesDisenadas {

    static final String IDIOMA = "es-419";
    /** Máximo de intervenciones (peticiones) en una conversación con voces diseñadas. */
    static final int MAX_PETICIONES = 24;

    static final class Voz {
        final String id;
        String nombre;
        final String genero;

        Voz(String id, String nombre, String genero) {
            this.id = id;
            this.nombre = nombre;
            this.genero = genero;
        }

        String etiqueta() {
            String g = Audio.Biblioteca.generoEs(genero);
            return nombre + (g.isEmpty() ? "" : ", " + g);
        }

        /** Voz de las 30 de siempre que se usa si esta falla. */
        String respaldo() {
            return "male".equals(genero) ? "Charon" : "Kore";
        }
    }

    static boolean esDisenada(String id) {
        return id != null && id.startsWith("voice_");
    }

    static List<Voz> leer(String guardado) {
        List<Voz> r = new ArrayList<>();
        try {
            JSONArray a = new JSONArray(guardado);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                r.add(new Voz(o.getString("id"), o.optString("nombre", "Voz sin nombre"),
                        o.optString("genero", "")));
            }
        } catch (Exception ignorada) {
            // sin voces guardadas
        }
        return r;
    }

    static String escribir(List<Voz> voces) {
        JSONArray a = new JSONArray();
        try {
            for (Voz v : voces) {
                a.put(new JSONObject().put("id", v.id).put("nombre", v.nombre)
                        .put("genero", v.genero));
            }
        } catch (Exception ignorada) {
            // no ocurre con textos
        }
        return a.toString();
    }

    static Voz porId(List<Voz> voces, String id) {
        for (Voz v : voces) {
            if (v.id.equals(id)) return v;
        }
        return null;
    }

    static Voz porNombre(List<Voz> voces, String nombre) {
        String n = Audio.Conversacion.normalizar(nombre);
        for (Voz v : voces) {
            if (Audio.Conversacion.normalizar(v.nombre).equals(n)) return v;
        }
        return null;
    }

    /**
     * Reparte las voces de una conversación. Primero, cada nombre que coincide con una voz
     * diseñada usa esa voz. De los demás, el primero usa la elegida, el siguiente la segunda
     * (si hay) y el resto, voces de las 30 de siempre sin repetir.
     */
    static void repartir(Audio.Conversacion conv, List<Voz> voces, Voz elegida, Voz segunda) {
        int total = conv.nombres.length;
        String[] r = new String[conv.voces.length];
        List<String> usadas = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            Voz v = porNombre(voces, conv.nombres[i]);
            if (v != null) {
                r[i] = v.id;
                usadas.add(v.id);
            }
        }
        List<String> cola = new ArrayList<>();
        cola.add(elegida.id);
        if (segunda != null) cola.add(segunda.id);
        cola.add(Audio.Conversacion.vozAutomatica(elegida.respaldo()));
        for (String e : Audio.Conversacion.EXTRAS) cola.add(e);
        for (int i = 0; i < total; i++) {
            if (r[i] != null) continue;
            for (String c : cola) {
                if (!usadas.contains(c)) {
                    r[i] = c;
                    break;
                }
            }
            if (r[i] == null) r[i] = elegida.respaldo();
            usadas.add(r[i]);
        }
        System.arraycopy(r, 0, conv.voces, 0, total);
    }

    /** Junta las intervenciones seguidas de la misma persona, para gastar menos peticiones. */
    static List<Audio.Conversacion.Turno> juntar(List<Audio.Conversacion.Turno> turnos) {
        List<Audio.Conversacion.Turno> r = new ArrayList<>();
        for (Audio.Conversacion.Turno t : turnos) {
            Audio.Conversacion.Turno u = r.isEmpty() ? null : r.get(r.size() - 1);
            if (u != null && u.h == t.h
                    && Audio.bytesUtf8(u.t) + Audio.bytesUtf8(t.t) < MainActivity.BYTES_POR_BLOQUE) {
                u.t = u.t + " " + t.t;
            } else {
                r.add(new Audio.Conversacion.Turno(t.h, t.t));
            }
        }
        return r;
    }
}
