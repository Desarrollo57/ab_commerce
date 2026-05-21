package com.sena.ab_commerce.domain;

import com.mongodb.lang.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serial;
import java.io.Serializable;

public class TipoDocumento implements Serializable {

    @Id
    private String id;

    @NonNull
    @Indexed(unique = true)
    @Field("Sigla")
    private String sigla;

    @NonNull
    @Field("nombre_documento")
    private String nombreDocumento;

    @NonNull
    @Field("estado")
    private String estado;

    public TipoDocumento(String id, String sigla, String nombreDocumento, String estado) {
        this.id = id;
        this.sigla = sigla;
        this.nombreDocumento = nombreDocumento;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
