package org.carlos.webapp.jaxws.services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.carlos.webapp.jaxws.models.Curso;

import java.util.Arrays;
import java.util.List;

@WebService(endpointInterface = "org.carlos.webapp.jaxws.services.ServicioWs")
public class ServicioWsImpl implements ServicioWs {
    private  int contador;

    @WebMethod()
    @Override
    public String saludar(@WebParam(name = "mensaje") String mensaje) {
        System.out.println("Imprimiendo dentro del servicio web con instancia: "+this);
        contador++;
        System.out.println("Valor contador en el metodo saludar: "+ contador);
        return "Hola como estas "+mensaje;
    }

    @WebMethod()
    @Override
    public List<Curso> listar() {
        return Arrays.asList(new Curso("java"), new Curso("spring"), new Curso("jakartaEE"));
    }

    @WebMethod()
    @Override
    public Curso crear(Curso curso) {
        System.out.println("Curso guardado con exito ..." + curso);
        Curso nuevoCurso = new Curso();
        nuevoCurso.setNombre(curso.getNombre());
        return nuevoCurso;
    }
}
