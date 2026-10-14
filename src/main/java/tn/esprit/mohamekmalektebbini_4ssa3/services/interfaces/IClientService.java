package tn.esprit.mohamekmalektebbini_4ssa3.services.interfaces;

import tn.esprit.mohamekmalektebbini_4ssa3.entity.Client;
import java.util.List;

public interface IClientService {
    Client ajouterClient(Client c);
    Client updateClient(Client c);
    void deleteClient(Long id);
    Client getClient(Long id);
    List<Client> getClients();
}