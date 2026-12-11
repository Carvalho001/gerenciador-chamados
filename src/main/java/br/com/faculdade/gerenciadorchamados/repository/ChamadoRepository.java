
package br.com.faculdade.gerenciadorchamados.repository;

import br.com.faculdade.gerenciadorchamados.model.Chamado;
import br.com.faculdade.gerenciadorchamados.model.Prioridade;
import br.com.faculdade.gerenciadorchamados.model.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    List<Chamado> findBySetorIgnoreCase(String setor);

    List<Chamado> findByPrioridade(Prioridade prioridade);

    List<Chamado> findByTituloContainingIgnoreCase(String titulo);

    List<Chamado> findByPrioridadeAndStatusNot(
            Prioridade prioridade, StatusChamado status);

    long countByStatus(StatusChamado status);

}
