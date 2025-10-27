package org.carlos.webapp.jaxws.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import org.carlos.webapp.jaxws.models.Curso;

import java.util.List;

@WebService()
public interface ServicioWs {


    String saludar(String mensaje);

    List<Curso> listar();

    Curso crear(Curso curso);
}
