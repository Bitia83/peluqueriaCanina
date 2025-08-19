
package com.mycompany.peluqueriamascota.logica;

import com.mycompany.peluqueriamascota.persistencia.ControladoraPersistencia;
import java.util.List;

/**
 *
 * @author Bitia
 */
public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public void guardar(String nombreMasco, String raza, String color, String observaciones, String alergico,
            String atenEsp, String nombreDuenio, String celDuenio) {
        Duenio duenio = new Duenio();
        //creamos el dueño y asignamos sus valores
        duenio.setNombre(nombreDuenio);
        duenio.setCelDuenio(celDuenio);
        
        //creamos mascota y asignamos sus valores
        Mascota masco = new Mascota();
        
        masco.setNombre(nombreMasco);
        masco.setRaza(raza);
        masco.setColor(color);
        masco.setAlergico(alergico);
        masco.setAtencion_especial(atenEsp);
        masco.setObservaciones(observaciones);
        masco.setUnDuenio(duenio);
        
        
        controlPersis.guardar(duenio, masco);
        
        
         }

    public List<Mascota> traerMascotas() {
        return controlPersis.traerMascotas();
    }

    public void borrarMascota(int num_cliente) {
        controlPersis.borrarMascota(num_cliente);
    }

    public Mascota traerMascota(int num_cliente) {
      return controlPersis.traerMascota(num_cliente);
    
    
    }

    public void modificarMascota(Mascota masco, String nombreMasco, String raza, String color,
            String observaciones, String alergico, String atenEsp, String nombreDuenio, String celDuenio) {
       masco.setNombre(nombreMasco);
       masco.setRaza(raza);
       masco.setColor(color);
       masco.setObservaciones(observaciones);
       masco.setAtencion_especial(atenEsp);
       masco.setAlergico(alergico);
       
       //modifico mascota
       controlPersis.modificarMascota(masco);
       
       //identificar al dueño, setear nuevos valores del dueño
       Duenio dueno = this.buscarDuenio(masco.getUnDuenio().getId_duenio());
       dueno.setCelDuenio(celDuenio);
       dueno.setNombre(nombreDuenio);
       
       //llamar a modificar dueño
       this.modificarDuenio(dueno);
       
       }

    private Duenio buscarDuenio(int id_duenio) {
       return controlPersis.traerDuenio(id_duenio);
    }

    private void modificarDuenio(Duenio dueno) {
       controlPersis.modificarDuenio(dueno);
    }

   }
