package br.com.fiapatofood.fiapatofood.services;

import br.com.fiapatofood.fiapatofood.dtos.CreateEnderecoDTO;
import br.com.fiapatofood.fiapatofood.entities.Endereco;
import br.com.fiapatofood.fiapatofood.repositories.EnderecoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EnderecoService {
    private EnderecoRepository enderecoRepository;
    public EnderecoService(EnderecoRepository enderecoRepository) {
        this.enderecoRepository = enderecoRepository;
    }
    public void updateEnderecoById(long idEndereco,
                                   CreateEnderecoDTO createEnderecoDTO) {

        var enderecoEntity = enderecoRepository.findById(idEndereco);

        if (enderecoEntity.isPresent()) {
            var endereco = enderecoEntity.get();

            if (createEnderecoDTO.rua() != null) {
                endereco.setRua(createEnderecoDTO.rua());
            }
            if (createEnderecoDTO.numero() != null) {
                endereco.setNumero(createEnderecoDTO.numero());
            }
            if (createEnderecoDTO.complemento() != null) {
                endereco.setComplemento(createEnderecoDTO.complemento());
            }
            if (createEnderecoDTO.cidade() != null) {
                endereco.setCidade(createEnderecoDTO.cidade());
            }
            if (createEnderecoDTO.estado() != null) {
                endereco.setEstado(createEnderecoDTO.estado());
            }
            if (createEnderecoDTO.cep() != null) {
                endereco.setCep(createEnderecoDTO.cep());
            }

            enderecoRepository.save(endereco);
        }

    }

    public void deleteEnderecoById(long idEndereco) {

        var enderecoExists = enderecoRepository.existsById(idEndereco);

        if (enderecoExists) {
            enderecoRepository.deleteById(idEndereco);
        }
    }

}
