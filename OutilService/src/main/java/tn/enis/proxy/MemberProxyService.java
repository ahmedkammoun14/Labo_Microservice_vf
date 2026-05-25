package tn.enis.proxy;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import tn.enis.bean.MembreBean;
import tn.enis.entity.Outil;

@FeignClient(name = "MEMBRESERVICE")
public interface MemberProxyService {
    
    @GetMapping("/members/{id}")
    MembreBean getMemberById(@PathVariable("id") Long id);
    
    @GetMapping("/members")
    List<MembreBean> getAllMembers();
    
    @GetMapping("/members/by-outil/{outilId}")
    List<MembreBean> getAuteursByOutil(@PathVariable Long outilId);
    
    @GetMapping("/members/{membreId}/outils")
    List<Long> getOutilsIdsByMembre(@PathVariable Long membreId);
   
    
    
}