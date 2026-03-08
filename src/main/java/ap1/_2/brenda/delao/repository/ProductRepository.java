package ap1._2.brenda.delao.repository;

import ap1._2.brenda.delao.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String>{
    
}

