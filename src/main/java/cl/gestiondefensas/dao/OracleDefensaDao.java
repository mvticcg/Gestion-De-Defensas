package cl.gestiondefensas.dao;

import cl.gestiondefensas.model.DefensaProyecto;
import cl.gestiondefensas.model.EstadoDefensa;
import cl.gestiondefensas.model.Semestre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OracleDefensaDao implements DefensaDao {

    @Override
    public void insertar(DefensaProyecto defensa) {
        String sql = """
                INSERT INTO DEFENSAS (titulo_proyecto, fecha_hora, id_semestre, estado)
                VALUES (?, ?, (SELECT id_semestre FROM SEMESTRES WHERE codigo = ?), ?)
                """;

        EstadoDefensa estadoInicial = defensa.getEstado() != null ? defensa.getEstado() : EstadoDefensa.PROGRAMADA;

        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionOracle.obtenerConexion();
            ps = conn.prepareStatement(sql);
            ps.setString(1, defensa.getTituloProyecto());
            ps.setTimestamp(2, Timestamp.valueOf(defensa.getFechaHora()));
            ps.setString(3, defensa.getSemestre().getCodigo());
            ps.setString(4, estadoInicial.name());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new IllegalStateException("No se insertó ningún registro en DEFENSAS.");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al insertar defensa: " + e.getMessage(), e);
        } finally {
            ConexionOracle.cerrar(ps);
            ConexionOracle.cerrar(conn);
        }
    }

    @Override
    public void actualizar(DefensaProyecto defensa) {
        String sql = """
                UPDATE DEFENSAS
                SET titulo_proyecto = ?,
                    fecha_hora = ?,
                    id_semestre = (SELECT id_semestre FROM SEMESTRES WHERE codigo = ?),
                    estado = ?
                WHERE id_defensa = ?
                """;

        EstadoDefensa estadoActual = defensa.getEstado() != null ? defensa.getEstado() : EstadoDefensa.PROGRAMADA;

        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionOracle.obtenerConexion();
            ps = conn.prepareStatement(sql);
            ps.setString(1, defensa.getTituloProyecto());
            ps.setTimestamp(2, Timestamp.valueOf(defensa.getFechaHora()));
            ps.setString(3, defensa.getSemestre().getCodigo());
            ps.setString(4, estadoActual.name());
            ps.setInt(5, defensa.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new IllegalStateException("No existe defensa con ID " + defensa.getId() + " para actualizar.");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al actualizar defensa: " + e.getMessage(), e);
        } finally {
            ConexionOracle.cerrar(ps);
            ConexionOracle.cerrar(conn);
        }
    }

    @Override
    public void eliminar(int idDefensa) {
        String sql = "DELETE FROM DEFENSAS WHERE id_defensa = ?";

        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = ConexionOracle.obtenerConexion();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idDefensa);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new IllegalStateException("No existe defensa con ID " + idDefensa + " para eliminar.");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Error al eliminar defensa: " + e.getMessage(), e);
        } finally {
            ConexionOracle.cerrar(ps);
            ConexionOracle.cerrar(conn);
        }
    }

    @Override
    public List<DefensaProyecto> listarTodas() {
        String sql = """
                SELECT d.id_defensa, d.titulo_proyecto, d.fecha_hora, s.codigo, d.estado
                FROM DEFENSAS d
                JOIN SEMESTRES s ON d.id_semestre = s.id_semestre
                ORDER BY d.fecha_hora DESC
                """;

        List<DefensaProyecto> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionOracle.obtenerConexion();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapearDefensa(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al listar defensas: " + e.getMessage(), e);
        } finally {
            ConexionOracle.cerrar(rs);
            ConexionOracle.cerrar(ps);
            ConexionOracle.cerrar(conn);
        }
    }

    @Override
    public List<DefensaProyecto> buscarPorSemestre(Semestre semestre) {
        String sql = """
                SELECT d.id_defensa, d.titulo_proyecto, d.fecha_hora, s.codigo, d.estado
                FROM DEFENSAS d
                JOIN SEMESTRES s ON d.id_semestre = s.id_semestre
                WHERE s.codigo = ?
                ORDER BY d.fecha_hora DESC
                """;

        List<DefensaProyecto> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = ConexionOracle.obtenerConexion();
            ps = conn.prepareStatement(sql);
            ps.setString(1, semestre.getCodigo());
            rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapearDefensa(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new IllegalStateException("Error al buscar defensas por semestre: " + e.getMessage(), e);
        } finally {
            ConexionOracle.cerrar(rs);
            ConexionOracle.cerrar(ps);
            ConexionOracle.cerrar(conn);
        }
    }

    private DefensaProyecto mapearDefensa(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_defensa");
        String titulo = rs.getString("titulo_proyecto");
        Timestamp ts = rs.getTimestamp("fecha_hora");
        String codigoSemestre = rs.getString("codigo");
        String nombreEstado = rs.getString("estado");

        Semestre semestre = Semestre.fromCodigo(codigoSemestre);
        LocalDateTime fechaHora = ts != null ? ts.toLocalDateTime() : null;
        DefensaProyecto defensa = new DefensaProyecto(titulo, fechaHora, semestre);
        defensa.setId(id);
        defensa.setEstado(EstadoDefensa.fromNombre(nombreEstado));
        return defensa;
    }
}