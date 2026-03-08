package ap1._2.brenda.delao.service;

import ap1._2.brenda.delao.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    
    Flux<Product> findAll();

    Mono<Product> findById(String id);

    Mono<Product> save(Product product);

    Mono<Product> update(Product product);

    Mono<Product> delete(String id);

    Mono<Product> activate(String id);
    
}
