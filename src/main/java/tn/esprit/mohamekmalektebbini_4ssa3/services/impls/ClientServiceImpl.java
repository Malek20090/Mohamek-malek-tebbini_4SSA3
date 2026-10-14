package tn.esprit.mohamekmalektebbini_4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.mohamekmalektebbini_4ssa3.entity.Client;
import tn.esprit.mohamekmalektebbini_4ssa3.repositories.ClientRepository;
import tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces.IClientService;
import java.util.List;

@AllArgsConstructor
@Service
public class ClientServiceImpl implements IClientService {

    ClientRepository clientRepository;

    @Override
    public Client ajouterClient(Client c) {
        return clientRepository.save(c);
    }

    @Override
    public Client updateClient(Client c) {
        return clientRepository.save(c);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public Client getClient(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public List<Client> getClients() {
        return clientRepository.findAll();
    }
}