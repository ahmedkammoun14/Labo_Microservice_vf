package tn.enis.proxy;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import tn.enis.bean.MembreBean;

@FeignClient(name = "MEMBRESERVICE")
public interface MemberProxyService {
    
    @GetMapping("/members/{id}")
    MembreBean getMemberById(@PathVariable("id") Long id);
    
    @GetMapping("/members")
    List<MembreBean> getAllMembers();
    
    @GetMapping("/members/by-publication/{publicationId}")
    List<MembreBean> getAuteursByPublication(@PathVariable Long publicationId);
    
    @GetMapping("/members/{membreId}/publications")
    List<Long> getPublicationIdsByMembre(@PathVariable Long membreId);    
}