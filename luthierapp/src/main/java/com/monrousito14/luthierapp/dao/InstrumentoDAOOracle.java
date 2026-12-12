package com.monrousito14.luthierapp.dao;

import com.monrousito14.luthierapp.model.Instrumento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.monrousito14.luthierapp.db.ConexionDB;
import com.monrousito14.luthierapp.model.Guitarra;
import com.monrousito14.luthierapp.model.Teclado;

import com.monrousito14.luthierapp.model.Percusion;
import com.monrousito14.luthierapp.model.Musico;
import com.monrousito14.luthierapp.model.Estado;

public class InstrumentoDAOOracle implements InstrumentoDAO{
    
    private ConexionDB conexion;

    public InstrumentoDAOOracle(){
        this.conexion = new ConexionDB();
    }
    @Override
    public boolean registrar(Instrumento instrumento) {
    
        if (instrumento == null || instrumento.getMusico() == null) {
            return false;
        }

        try (Connection conn = conexion.obtenerConexion()) {

            conn.setAutoCommit(false);

            try {

                int idMusico = obtenerIdMusico(conn, instrumento.getMusico().getRut());

                if (idMusico == -1) {

                    conn.rollback();
                    return false;
                }

                 String sql = "INSERT INTO instrumento " + "(codigo, estado, modelo, marca, anio_fabricacion, costo_base, tipo_instrumento, id_musico) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                  int idInstrumento;

                 try (PreparedStatement ps = conn.prepareStatement(sql, new String[]{"ID"})) {


                    ps.setString(1, instrumento.getCodigo());
                    ps.setString(2, instrumento.getEstado().name());
                    ps.setString(3, instrumento.getModelo());
                    ps.setString(4, instrumento.getMarca());
                    ps.setInt(5, instrumento.getAnioFabricacion());
                    ps.setDouble(6, instrumento.getCostoBase());
                    ps.setString(7, instrumento.getTipo());
                    ps.setInt(8, idMusico);

                    int filasInsertadas = ps.executeUpdate();

                    if (filasInsertadas != 1) {
                        throw new SQLException("No se pudo registrar el instrumento");
                    }

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (rs.next()) {

                            idInstrumento = rs.getInt(1);
                        } else {
                            throw new SQLException("No se pudo obtener el ID del instrumento");
                        }
                    }




                 }

                 if (instrumento instanceof Guitarra) {

                    Guitarra guitarra = (Guitarra) instrumento;

                    String sqlGuitarra = "INSERT INTO guitarra (id, cuerdas, tipo_guitarra) " + "VALUES (?, ?, ?)";

                    try (PreparedStatement psGuitarra = conn.prepareStatement(sqlGuitarra)) {

                        psGuitarra.setInt(1, idInstrumento);
                        psGuitarra.setInt(2, guitarra.getCuerdas());
                        psGuitarra.setString(3, guitarra.getTipoGuitarra());

                        if (psGuitarra.executeUpdate() != 1) {
                            throw new SQLException("No se pudo registrar la guitarra");
                        }
                    }

                 } else if (instrumento instanceof Teclado) {

                    Teclado teclado = (Teclado) instrumento;

                    String sqlTeclado = "INSERT INTO teclado (id, teclas, tipo_accion) " + "VALUES (?, ?, ?) ";

                    try (PreparedStatement psTeclado = conn.prepareStatement(sqlTeclado)) {

                        psTeclado.setInt (1, idInstrumento);
                        psTeclado.setInt(2, teclado.getTeclas());
                        psTeclado.setString(3, teclado.getTipoAccion());

                        if (psTeclado.executeUpdate() != 1) {
                            throw new SQLException("No se pudo registrar el teclado");
                        }
                    }

                 } else if (instrumento instanceof Percusion) {


                    Percusion percusion = (Percusion) instrumento;

                    String sqlPercusion = "INSERT INTO percusion (id, cantidad_piezas, tipo_parche) " + "VALUES (?, ?, ?)";

                    try (PreparedStatement psPercusion = conn.prepareStatement(sqlPercusion)) {

                        psPercusion.setInt(1, idInstrumento);
                        psPercusion.setInt(2, percusion.getPiezas());
                        psPercusion.setString(3, percusion.getTipoParche());

                        if (psPercusion.executeUpdate() != 1) {
                            throw new SQLException("No se pudo registrar el instrumento de percusion");
                        }
                    }

                 } else {
                    throw new SQLException("Tipo de instrumento no reconocido");
                 }

                conn.commit();
                return true;

            } catch (SQLException e) {

                conn.rollback();
                e.printStackTrace();
                return false;

            }

           
        } catch (SQLException e) {
            e.printStackTrace();

            return false;
        }
    }

    @Override
    public List<Instrumento> listarTodos() {
    
        List<Instrumento> instrumentos = new ArrayList<>();

        String sql = "SELECT " + "i.codigo, i.estado, i.modelo, i.marca, " 
        + "i.anio_fabricacion, i.costo_base, i.tipo_instrumento, " 
        + "m.rut, m.nombre, m.apellido, m.telefono, m.correo, " 
        + "g.cuerdas, g.tipo_guitarra, " + "t.teclas, t.tipo_accion, " 
        + "p.cantidad_piezas, p.tipo_parche " + "FROM instrumento i " 
        + "JOIN musico m ON i.id_musico = m.id " 
        + "LEFT JOIN guitarra g ON i.id = g.id " 
        + "LEFT JOIN teclado t ON i.id = t.id " 
        + "LEFT JOIN percusion p ON i.id = p.id";

        try (Connection conn = conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery() ) {

                while (rs.next()) {

                Musico musico = new Musico(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                    );

                    Estado estado = Estado.valueOf(rs.getString("estado"));

                    String tipo = rs.getString("tipo_instrumento");

                    Instrumento instrumento;

                    if (tipo.equals("GUITARRA")) {

                        instrumento = new Guitarra(rs.getString("codigo"),
                                                rs.getString("marca"),
                                                rs.getString("modelo"),
                                                rs.getInt("anio_fabricacion"),
                                                rs.getDouble("costo_base"),
                                                estado,
                                                musico,
                                                rs.getInt("cuerdas"),
                                                rs.getString("tipo_guitarra"));
                    } else if (tipo.equals("TECLADO")) {

                        instrumento = new Teclado(rs.getString("codigo"),
                                                    rs.getString("marca"),
                                                    rs.getString("modelo"),
                                                rs.getInt("anio_fabricacion"),
                                            rs.getDouble("costo_base"),
                                        estado,
                                    musico, 
                                rs.getInt("teclas"),
                            rs.getString("tipo_accion")
                        );
                    } else if (tipo.equals("PERCUSION")) {

                        instrumento = new Percusion(rs.getString("codigo"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("anio_fabricacion"),
                    rs.getDouble("costo_base"),
                    estado,
                    musico,
                    rs.getInt("cantidad_piezas"),
                    rs.getString("tipo_parche")
                );
                    } else {
                        throw new SQLException("Tipo de instrumento desconocido: " + tipo);
                    }

                    instrumentos.add (instrumento);
                    musico.agregarInstrumento(instrumento);

                }
             } catch (SQLException e) {
                e.printStackTrace();
             }

             return instrumentos;
    }

    @Override
    public Instrumento buscarPorCodigo(String codigo) {
    
        String sql = "SELECT " + "i.codigo, i.estado, i.modelo, i.marca, " + "i.anio_fabricacion, i.costo_base, i.tipo_instrumento, " + "m.rut, m.nombre, m.apellido, m.telefono, m.correo, " + "g.cuerdas, g.tipo_guitarra, " + "t.teclas, t.tipo_accion, " + "p.cantidad_piezas, p.tipo_parche " + "FROM instrumento i " + "JOIN musico m ON i.id_musico = m.id " + "LEFT JOIN guitarra g ON i.id = g.id " + "LEFT JOIN teclado t ON i.id = t.id " + "LEFT JOIN percusion p ON i.id = p.id " + "WHERE i.codigo = ?" ;

        try (Connection conn = conexion.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, codigo);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {

                        return null;

                    }

                    Musico musico = new Musico(rs.getString("rut"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),
                    rs.getString("correo")

                );

                Estado estado = Estado.valueOf(rs.getString("estado"));

                String tipo = rs.getString("tipo_instrumento");

                Instrumento instrumento;

                if (tipo.equals("GUITARRA")) {

                    instrumento = new Guitarra(

                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        rs.getDouble("costo_base"),
                        estado,
                        musico,
                        rs.getInt("cuerdas"),
                        rs.getString("tipo_guitarra")
                    );
                } else if (tipo.equals("TECLADO")) {

                    instrumento = new Teclado(

                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        rs.getDouble("costo_base"),
                        estado,
                        musico,
                        rs.getInt("teclas"),
                        rs.getString("tipo_accion")
                    );
                } else if (tipo.equals("PERCUSION")) {

                    instrumento = new Percusion(

                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        rs.getDouble("costo_base"),
                        estado,
                        musico,
                        rs.getInt("cantidad_piezas"),
                        rs.getString("tipo_parche")
                    );

                } else {

                    throw new SQLException("Tipo de instrumento desconocido: " + tipo);
                }

                musico.agregarInstrumento(instrumento);

                return instrumento;

                }
             } catch (SQLException e) {
                e.printStackTrace();
             }

             return null;
    }

    @Override
    public boolean actualizar(Instrumento instrumento) {
    
      if (instrumento == null || instrumento.getMusico() == null) {

            return false;
      }

      try (Connection conn = conexion.obtenerConexion()) {

        conn.setAutoCommit(false);

        try {

            int idMusico = obtenerIdMusico(conn, instrumento.getMusico().getRut());

            if (idMusico == -1) {
                conn.rollback();
                return false;
            }

            int idInstrumento;
            String tipoRegistrado;

            String sqlId = "SELECT id, tipo_instrumento " + "FROM instrumento WHERE codigo = ?";

            try (PreparedStatement ps = conn.prepareStatement(sqlId)) { 

                ps.setString(1, instrumento.getCodigo());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }

                    idInstrumento = rs.getInt("id");
                    tipoRegistrado = rs.getString("tipo_instrumento");
                }
            }

            if (!tipoRegistrado.equals(instrumento.getTipo())) {

                conn.rollback();
                return false;
            }

            String sql = "UPDATE instrumento SET " 
                    + "estado = ?, modelo = ?, marca = ?, "
                    + "anio_fabricacion = ?, costo_base = ?, "
                    + "id_musico = ? "
                    + "WHERE codigo = ?";

                    try (PreparedStatement ps = conn.prepareStatement(sql)) {

                        ps.setString(1, instrumento.getEstado().name());
                        ps.setString(2, instrumento.getModelo());
                        ps.setString(3, instrumento.getMarca());
                        ps.setInt(4, instrumento.getAnioFabricacion());
                        ps.setDouble(5, instrumento.getCostoBase());
                        ps.setInt(6, idMusico);
                        ps.setString(7, instrumento.getCodigo());

                        if (ps.executeUpdate() != 1) { 
                            throw new SQLException("No se puede actualizar el instrumento");
                        }
                    }

                    if (instrumento instanceof Guitarra) {

                        Guitarra guitarra = (Guitarra) instrumento;

                        String sqlGuitarra = "UPDATE guitarra SET " + "cuerdas = ?, tipo_guitarra = ? WHERE id = ?";

                        try (PreparedStatement ps = conn.prepareStatement(sqlGuitarra)) {

                            ps.setInt(1, guitarra.getCuerdas());
                            ps.setString(2, guitarra.getTipoGuitarra());
                            ps.setInt(3, idInstrumento);

                            if (ps.executeUpdate() != 1) {

                                throw new SQLException("No se pudo actualizar la guitarra");
                            }
                        }
                    } else if (instrumento instanceof Teclado) {

                        Teclado teclado = (Teclado) instrumento;

                        String sqlTeclado = "UPDATE teclado SET " + "teclas = ?, tipo_accion = ? WHERE id = ?";

                        try (PreparedStatement ps = conn.prepareStatement(sqlTeclado)) {

                            ps.setInt(1, teclado.getTeclas());
                            ps.setString(2, teclado.getTipoAccion());
                            ps.setInt(3, idInstrumento);

                            if (ps.executeUpdate() != 1) {

                                throw new SQLException("No se pudo actualizar el teclado");
                            }
                        }
                    } else if (instrumento instanceof Percusion) {

                        Percusion percusion = (Percusion) instrumento;

                        String sqlPercusion = "UPDATE percusion SET " + "cantidad_piezas = ?, tipo_parche = ? WHERE id = ?";

                        try (PreparedStatement ps = conn.prepareStatement(sqlPercusion)) {

                            ps.setInt(1, percusion.getPiezas());
                            ps.setString(2, percusion.getTipoParche());
                            ps.setInt(3, idInstrumento);

                            if (ps.executeUpdate() != 1) {
                                
                                throw new SQLException("No se pudo actualizar la percusion");
                            }
                        }
                    } else {

                        throw new SQLException("Tipo de instrumento desconocido");
                    }

                    conn.commit();
                    return true;

       
      } catch (SQLException e) {


        conn.rollback();
        e.printStackTrace();
        return false; 

      } } catch (SQLException e) {
        
        e.printStackTrace();
        return false;
    }


    }

    @Override
    public boolean eliminar(String codigo) {
    
        String sqlBuscar = "SELECT id, tipo_instrumento FROM instrumento WHERE codigo = ?";

        try (Connection conn = conexion.obtenerConexion()) {

            conn.setAutoCommit(false);

            try {

                int id;
                String tipo;

                try (PreparedStatement ps = conn.prepareStatement(sqlBuscar)) {

                    ps.setString(1, codigo);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {

                            conn.rollback();
                            return false;
                        }

                        id = rs.getInt("id");
                        tipo = rs.getString("tipo_instrumento");
                    }
                }

                String tabla;

                switch (tipo) {
                    case "GUITARRA":

                    tabla = "guitarra";
                        
                    break;

                    case "TECLADO":

                    tabla = "teclado";

                    break;

                    case "PERCUSION" :

                    tabla = "percusion";

                    break;
                
                    default:

                    throw new SQLException("Tipo de instrumento desconocido");
                }

                String sqlDetalle = "DELETE FROM " + tabla +  " WHERE id = ?";

                try (PreparedStatement ps = conn.prepareStatement(sqlDetalle)) {

                    ps.setInt(1, id);
                    ps.executeUpdate();
                }

                String sqlInstrumento = "DELETE FROM instrumento WHERE id = ?";

                try (PreparedStatement ps = conn.prepareStatement(sqlInstrumento)) {

                    ps.setInt(1, id);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException("No se pudo eliminar el instrumento");
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e ) {

                conn.rollback();
                e.printStackTrace();
                return false;

            }
        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }

    }

    private int obtenerIdMusico (Connection conn, String rut) throws SQLException {

        String sql = "SELECT id FROM musico WHERE rut = ?";

        try (PreparedStatement ps = conn.prepareStatement (sql)) {

            ps.setString(1, rut);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id");
                }

                return -1;
            }
        }
    }

}
