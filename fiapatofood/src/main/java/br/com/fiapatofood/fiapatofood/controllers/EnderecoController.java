package br.com.fiapatofood.fiapatofood.controllers;

import br.com.fiapatofood.fiapatofood.dtos.CreateEnderecoDTO;
import br.com.fiapatofood.fiapatofood.entities.Endereco;
import br.com.fiapatofood.fiapatofood.entities.Usuario;
import br.com.fiapatofood.fiapatofood.services.EnderecoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/enderecos")
public class EnderecoController {
    private EnderecoService enderecoService;
    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }
    @PutMapping("/update/{enderecoId}")
    public ResponseEntity<Void> updateEnderecoById(@PathVariable("enderecoId") long enderecoId,
                                                  @RequestBody CreateEnderecoDTO createEnderecoDTO) {
        enderecoService.updateEnderecoById(enderecoId, createEnderecoDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete/{enderecoId}")
    public ResponseEntity<Void> deleteEnderecoById(@PathVariable("enderecoId") long enderecoId) {
        enderecoService.deleteEnderecoById(enderecoId);
        return ResponseEntity.noContent().build();
    }
}
