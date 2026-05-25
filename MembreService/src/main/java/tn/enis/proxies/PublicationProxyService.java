package tn.enis.proxies;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import tn.enis.Bean.PublicationBean;

@FeignClient(name="PUBLICATIONSERVICE1")
public interface PublicationProxyService {
	@GetMapping("/publications/{id}")
	public PublicationBean findPublicationById(@PathVariable(name="id")long id);
}
