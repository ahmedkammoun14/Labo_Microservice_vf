package tn.enis.firebase;


import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;

import reactor.core.publisher.Mono;

@Component
public class FirebaseAuthFilter implements GlobalFilter, Ordered {
    
	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

	    HttpMethod method = exchange.getRequest().getMethod();
	    String path = exchange.getRequest().getURI().getPath();

	    // ✅ Always allow CORS preflight
	    if (method == HttpMethod.OPTIONS) {
	        return chain.filter(exchange);
	    }

	    // ✅ Allow public GET endpoints


	    // 🔒 Everything else requires authentication
	    String token = extractToken(exchange.getRequest());
	    if (token == null) {
		    if (isPublicEndpoint(method, path)) {
		        return chain.filter(exchange);
		    }
	        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
	        return exchange.getResponse().setComplete();
	    }

	    try {
	        FirebaseToken decodedToken =
	            FirebaseAuth.getInstance().verifyIdToken(token);

	        ServerHttpRequest modifiedRequest = exchange.getRequest()
	            .mutate()
	            .header("X-User-UID", decodedToken.getUid())
	            .header("X-User-Email", decodedToken.getEmail())
	            .build();

	        return chain.filter(exchange.mutate()
	            .request(modifiedRequest)
	            .build());

	    } catch (FirebaseAuthException e) {
	        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
	        return exchange.getResponse().setComplete();
	    }
	}
    
    private String extractToken(ServerHttpRequest request) {
        String bearerToken = request.getHeaders().getFirst("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
    
    @Override
    public int getOrder() {
        return -1; // High priority
    }
    
    public record PublicEndpoint(HttpMethod method, String pathPrefix) {}
    
    private static final List<PublicEndpoint> PUBLIC_ENDPOINTS = List.of(
    	    //new PublicEndpoint(HttpMethod.GET, "/MEMBRESERVICE/members"),
    	    new PublicEndpoint(HttpMethod.GET, "/EVENEMENTSERVICE/evenements/**"),
    	    new PublicEndpoint(HttpMethod.GET, "/OUTILSERVICE/outils/**"),
    	    new PublicEndpoint(HttpMethod.GET, "/PUBLICATIONSERVICE1/publications/**"),
    	    new PublicEndpoint(HttpMethod.GET, "/MEMBRESERVICE/members/**")
    	);
    
    private boolean isPublicEndpoint(HttpMethod method, String path) {
        return PUBLIC_ENDPOINTS.stream().anyMatch(ep -> {
            if (!ep.method().equals(method)) return false;

            String prefix = ep.pathPrefix();
            if (prefix.endsWith("/**")) {
                prefix = prefix.substring(0, prefix.length() - 3); // remove /** 
            }
            return path.startsWith(prefix);
        });
    }


}