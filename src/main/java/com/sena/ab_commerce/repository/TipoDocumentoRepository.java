package com.sena.ab_commerce.repository;


import com.sena.ab_commerce.domain.TipoDocumento;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TipoDocumentoRepository extends MongoRepository<TipoDocumento, String> {
}
