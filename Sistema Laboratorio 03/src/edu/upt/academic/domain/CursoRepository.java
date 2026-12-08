package edu.upt.academic.domain;
import java.util.List;
import java.util.Optional;

public interface CursoRepository {
    Optional<Curso> buscarPorCodigo(String codigo);
    List<Curso> listar();

    void guardar(Curso curso);
}
