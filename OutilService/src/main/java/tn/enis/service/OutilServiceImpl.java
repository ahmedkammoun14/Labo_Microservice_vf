package tn.enis.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tn.enis.bean.MembreBean;
import tn.enis.dao.OutilRepository;
import tn.enis.entity.Outil;
import tn.enis.proxy.MemberProxyService;
@Service
@AllArgsConstructor
public class OutilServiceImpl implements IOutilService {
	OutilRepository outilRepository;
	
	MemberProxyService memberProxyService;
	

    @Override
    public Outil saveOutil(Outil o) {
        return outilRepository.save(o);
    }

    @Override
    public Outil updateOutil(Outil o) {
        return outilRepository.save(o);
    }

    @Override
    public void deleteOutil(Long id) {
        outilRepository.deleteById(id);
    }

    @Override
    public Outil findOutil(Long id) {
        return outilRepository.findById(id).orElse(null);
    }

    @Override
    public List<Outil> findAllOutils() {
        return outilRepository.findAll();
    }

    @Override
    public List<Outil> chercherParSource(String mc) {
        return outilRepository.chercher("%" + mc + "%");
    }

	@Override
	public List<Outil> findAllOutilsWithAuthors() {

        // 1. Fetch all publications
        List<Outil> outils = outilRepository.findAll();

        // 2. Map each publication to PublicationFullDTO with authors
        return outils.stream().map(outil -> {

            // Fetch authors from Membre-Service via Feign
            List<MembreBean> createurs =
                    memberProxyService.getAuteursByOutil(outil.getId());


            outil.setCreateurs(createurs);

            return outil;

        }).collect(Collectors.toList());

	}

	@Override
	public Outil getOutilWithAuthors(Long publicationId) {
        // 1. Fetch the publication
		Outil outil = outilRepository.findById(publicationId)
                .orElseThrow(() -> new RuntimeException("Outil not found with id: " + publicationId));

        // 2. Fetch the authors from Membre-Service via Feign
        List<MembreBean> createurs = memberProxyService.getAuteursByOutil(publicationId);

        // 3. Map data to the DTO

        outil.setCreateurs(createurs);

        return outil;
	}

   
}
