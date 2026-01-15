package teste.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import teste.demo.business.services.EstatisticaService;
import teste.demo.business.services.TransacaoService;
import teste.demo.controller.dtos.EstatisticasResponseDTO;

@RestController
@RequestMapping("/estatistica")
@RequiredArgsConstructor
public class EstatisticasController {

    public final EstatisticaService estatisticaService;

    @GetMapping
    @Operation(description = "Endpoint responsável por buscar estatísticas de transaçoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Busca efetuada com sucesso."),
            @ApiResponse(responseCode = "400", description = "Erro na busca de transaçoes"),
            @ApiResponse(responseCode = "500", description = "Erro interno")
    })
    public ResponseEntity<EstatisticasResponseDTO> buscarEstatisticas(
            @RequestParam(value = "intervaloBusca", required = false, defaultValue = "60") Integer intervaloBusca){

        return ResponseEntity.ok(estatisticaService.calcularEstatisticasTransacoes(intervaloBusca));
    }

}
