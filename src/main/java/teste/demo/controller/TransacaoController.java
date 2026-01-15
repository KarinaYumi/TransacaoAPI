package teste.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import teste.demo.business.services.TransacaoService;
import teste.demo.controller.dtos.TransacaoRequestDTO;

@RequiredArgsConstructor
@RestController
@RequestMapping("/transaco")
public class TransacaoController {

    private final TransacaoService transacaoService;

    @PostMapping
    @Operation(description = "Endpoint responsável por adicionar transaçoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Transaçao adicionada com sucesso."),
            @ApiResponse(responseCode = "422", description = "Campos nao atendem os requisitos da transaçao"),
            @ApiResponse(responseCode = "400", description = "Erro de requisiçao"),
            @ApiResponse(responseCode = "500", description = "Erro interno")
    })
    public ResponseEntity<Void> adicionarTransacao(@RequestBody TransacaoRequestDTO dto){
        transacaoService.adicionarTransacao(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    @Operation(description = "Endpoint responsável por deletar transaçoes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Transaçoes deletadas com sucesso."),
            @ApiResponse(responseCode = "400", description = "Erro de requisiçao"),
            @ApiResponse(responseCode = "500", description = "Erro interno")
    })
    public ResponseEntity<Void> deletarTransacao(){
        transacaoService.deletarTransacao();
        return ResponseEntity.ok().build();
    }
}
