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
    
    @GetMapping("/members/by-evenement/{evenementId}")
    List<MembreBean> getMembresByEvenement(@PathVariable Long evenementId);
    
    @GetMapping("/members/{membreId}/evenements")
    List<Long> getEvenementsIdsByMembre(@PathVariable Long membreId);
   
    
    
}