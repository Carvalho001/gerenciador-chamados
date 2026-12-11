
package br.com.faculdade.gerenciadorchamados;

import br.com.faculdade.gerenciadorchamados.model.Chamado;
import br.com.faculdade.gerenciadorchamados.model.Prioridade;
import br.com.faculdade.gerenciadorchamados.model.StatusChamado;
import br.com.faculdade.gerenciadorchamados.repository.ChamadoRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner iniciarDados(ChamadoRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                repository.saveAll(Arrays.asList(

                        new Chamado(null, "Computador nao liga",
                                "Carlos Silva", "TI",
                                Prioridade.ALTA, StatusChamado.ABERTO),

                        new Chamado(null, "Problema na impressora",
                                "Maria Santos", "Financeiro",
                                Prioridade.MEDIA, StatusChamado.EM_ANDAMENTO),

                        new Chamado(null, "Solicitacao de acesso ao sistema",
                                "Joao Oliveira", "RH",
                                Prioridade.BAIXA, StatusChamado.ABERTO),

                        new Chamado(null, "Internet sem funcionamento",
                                "Ana Costa", "TI",
                                Prioridade.ALTA, StatusChamado.EM_ANDAMENTO),

                        new Chamado(null, "Erro no sistema financeiro",
                                "Pedro Souza", "Financeiro",
                                Prioridade.ALTA, StatusChamado.ABERTO),

                        new Chamado(null, "Atualizacao cadastral",
                                "Lucas Almeida", "RH",
                                Prioridade.BAIXA, StatusChamado.RESOLVIDO),

                        new Chamado(null, "Teclado com defeito",
                                "Fernanda Lima", "TI",
                                Prioridade.MEDIA, StatusChamado.RESOLVIDO),

                        new Chamado(null, "Problema no pagamento",
                                "Roberto Mendes", "Financeiro",
                                Prioridade.ALTA, StatusChamado.EM_ANDAMENTO),

                        new Chamado(null, "Solicitacao de ferias",
                                "Juliana Rocha", "RH",
                                Prioridade.MEDIA, StatusChamado.ABERTO),

                        new Chamado(null, "Instalacao de software",
                                "Marcos Pereira", "TI",
                                Prioridade.BAIXA, StatusChamado.RESOLVIDO)

                ));

                System.out.println("10 chamados cadastrados com sucesso!");

            }

        };
    }
}
