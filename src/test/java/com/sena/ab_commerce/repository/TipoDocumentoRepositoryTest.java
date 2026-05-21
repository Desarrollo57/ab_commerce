package com.sena.ab_commerce.repository;

import com.sena.ab_commerce.domain.TipoDocumento;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest //para indicar que será una prueba de integración de mongo
class TipoDocumentoRepositoryTest {

    @Autowired //permite la inyección de dependencias
    private TipoDocumentoRepository tipoDocumentoRepository;

    @Test
    void insert() {
        TipoDocumento tipoDocumento = new TipoDocumento(null, "CC","cedula de ciudadania", "Activo");
        tipoDocumentoRepository.save(tipoDocumento);
    }
}