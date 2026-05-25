package tn.enis.proxies;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import tn.enis.Bean.EvenementBean;

@FeignClient(name="EVENEMENTSERVICE")
public interface EvenementProxyService {
	@GetMapping("/evenements/{id}")
	public EvenementBean findEvenementById(@PathVariable(name="id")long id);
}
