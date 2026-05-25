package tn.enis.service;


import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tn.enis.bean.MembreBean;
import tn.enis.dao.EvenementRepository;
import tn.enis.entities.Evenement;
import tn.enis.proxy.MemberProxyService;
@Service
@AllArgsConstructor

public class EvenementServiceImpl implements IEvenementService {
	EvenementRepository evenementRepository;
	
	MemberProxyService memberProxyService;
	
    @Override
    public Evenement saveEvenement(Evenement e) {
        return evenementRepository.save(e);
    }

    @Override
    public Evenement updateEvenement(Evenement e) {
        return evenementRepository.save(e);
    }

    @Override
    public void deleteEvenement(Long id) {
        evenementRepository.deleteById(id);
    }

    @Override
    public Evenement findEvenement(Long id) {
        return evenementRepository.findById(id).orElse(null);
    }

    @Override
    public List<Evenement> findAllEvenements() {
        return evenementRepository.findAll();
    }

    @Override
    public List<Evenement> chercherParTitre(String mc) {
        return evenementRepository.chercher("%" + mc + "%");
    }

    @Override
    public List<Evenement> chercherParDateDebut(Date date) {
        return evenementRepository.findByDateDebut(date);
    }

    @Override
    public List<Evenement> chercherParLieu(String lieu) {
        return evenementRepository.findByLieu(lieu);
    }

	@Override
	public List<Evenement> findAllEvenementsWithAuthors() {
        // 1. Fetch all publications
        List<Evenement> evenements = evenementRepository.findAll();

        // 2. Map each publication to PublicationFullDTO with authors
        return evenements.stream().map(evenement -> {

            // Fetch authors from Membre-Service via Feign
            List<MembreBean> participants =
                    memberProxyService.getMembresByEvenement(evenement.getId());


            evenement.setParticipants(participants);

            return evenement;

        }).collect(Collectors.toList());
	}

	@Override
	public Evenement getEvenementWithAuthors(Long id) {
		// TODO Auto-generated method stub
        // 1. Fetch the publication
		Evenement evenement = evenementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evenement not found with id: " + id));

        // 2. Fetch the authors from Membre-Service via Feign
        List<MembreBean> participants = memberProxyService.getMembresByEvenement(id);

        // 3. Map data to the DTO

        evenement.setParticipants(participants);

        return evenement;
	}

   

}
