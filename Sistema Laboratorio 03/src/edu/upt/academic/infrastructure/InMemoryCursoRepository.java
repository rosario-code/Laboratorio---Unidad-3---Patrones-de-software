package edu.upt.academic.infrastructure;
import edu.upt.academic.domain.Curso;
import edu.upt.academic.domain.CursoRepository;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryCursoRepository implements CursoRepository {
    private final Map<String, Curso> cursos = new LinkedHashMap<>();

    @Override
    public Optional<Curso> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(cursos.get(codigo));
    }

    @Override
    public List<Curso> listar() {
        return new ArrayList<>(cursos.values());
    }

    @Override
    public void guardar(Curso curso) {
        cursos.put(curso.getCodigo(), curso);
    }
}
