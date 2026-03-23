package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Prestamo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PrestamoRepository {

    private List<Prestamo> listaPrestamos = new ArrayList<>();
    private int contadorId = 1; // para el id incrementable

    public List<Prestamo> obtenerPrestamos() {
        return listaPrestamos;
    }

    public Prestamo buscarPorId(int id) {
        for (Prestamo prestamo : listaPrestamos) {
            if (prestamo.getIdPrestamo() == id) {
                return prestamo;
            }
        }
        return null;
    }

    public Prestamo guardar(Prestamo prestamo) {
        prestamo.setIdPrestamo(contadorId++);
        listaPrestamos.add(prestamo);
        return prestamo;
    }

    public Prestamo actualizar(Prestamo prestamo) {
        int idPosicion = 0;

        for (int i = 0; i < listaPrestamos.size(); i++) {
            if (listaPrestamos.get(i).getIdPrestamo() == prestamo.getIdPrestamo()) {
                idPosicion = i;
            }
        }

        listaPrestamos.set(idPosicion, prestamo);
        return prestamo;
    }

    public void eliminar(int id) {
        listaPrestamos.removeIf(p -> p.getIdPrestamo() == id);
    }
}
