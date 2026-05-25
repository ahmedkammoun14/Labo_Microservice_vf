package tn.enis.proxies;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import tn.enis.Bean.OutilBean;

@FeignClient(name="OUTILSERVICE")
public interface OutilProxyService {
	@GetMapping("/outils/{id}")
	public OutilBean findOutilById(@PathVariable(name="id")long id);
}
