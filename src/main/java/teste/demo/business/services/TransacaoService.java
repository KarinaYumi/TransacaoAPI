package teste.demo.business.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import teste.demo.controller.dtos.TransacaoRequestDTO;
import teste.demo.infrastructure.exceptios.UnprocessableEntity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransacaoService {

    private final List<TransacaoRequestDTO> listaTransacoes = new ArrayList<>();

    public void adicionarTransacao(TransacaoRequestDTO dto) {
        log.info("Processamento inicicado - Salvar transaçao " + dto);

        if (dto.dataHota().isAfter(OffsetDateTime.now())) {
            log.error("Data/Hora maiores qe a data/hora atual");
            throw new UnprocessableEntity("Data/Hora maiores que a data/hora atual");
        }

        if (dto.valor() < 0) {
            log.error("Valor de transaçao menor que R$0,00");
            throw new UnprocessableEntity("Valor de transaçao menor que R$0,00");
        }
        listaTransacoes.add(dto);
        log.info("Transacoes adicionadas com sucesso!");

    }

    public void deletarTransacao(){
        log.info("Iniciando procedimento - Deletar transaçoes");

        listaTransacoes.clear();

        log.info("Transacoes deletadas com sucesso!");

    }

    public List<TransacaoRequestDTO> buscarTransacoes(Integer intervaloBusca){
        log.info("Iniciando procedimento - Buscar transaçoes");

        OffsetDateTime dataHoraIntervalo = OffsetDateTime.now().minusSeconds(intervaloBusca);

        log.info("Transacoes retornadas com sucesso!");

        return listaTransacoes.stream()
                .filter(transacoes -> transacoes.dataHota()
                        .isAfter(dataHoraIntervalo)).toList();
    }

}
