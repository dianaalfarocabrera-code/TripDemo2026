package com.claseafe.proymvc01.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.claseafe.proymvc01.model.Trip;

@Service
public class TripServiceImpl implements ITripService {
	List<Trip> lista = null;
	public TripServiceImpl() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-mm-yyyy");
		lista = new LinkedList<Trip>();
		try {
			Trip trip1 = new Trip();
			trip1.setId(1);
			trip1.setNombre("Rapel en Volcatenango");
			trip1.setDescripcion("Hacer rapel en los circuitos de volcatenango");
			trip1.setFecha(sdf.parse("10-05-2026"));
			trip1.setCosto(5.0);
			trip1.setDestacado(1);
			trip1.setImagen("trip01.png");
			trip1.setEstatus("Creado");
			
			
			Trip trip2 = new Trip();
			trip2.setId(2);
			trip2.setNombre("Deslizadero en Pinic");
			trip2.setDescripcion("Desliazarte en un divertido tobogán sobre la colina");
			trip2.setFecha(sdf.parse("10-05-2026"));
			trip2.setCosto(5.0);	
			trip2.setDestacado(1);
			trip2.setImagen("trip02.png");
			trip2.setEstatus("Creado");
			
			Trip trip3 = new Trip();
			trip3.setId(3);
			trip3.setNombre("Comida y Flores");
			trip3.setDescripcion("Disfrutar de un amplio jardin el cual podras comprar");
			trip3.setFecha(sdf.parse("10-05-2026"));
			trip3.setCosto(1.0);	
			trip3.setDestacado(0);
			trip3.setImagen("trip03.png");
			trip3.setEstatus("Eliminado");
			
			Trip trip4 = new Trip();
			trip4.setId(4);
			trip4.setNombre("Caminatas");
			trip4.setDescripcion("Disfrutar de hacer senderismo por las montañas chalatecas");
			trip4.setFecha(sdf.parse("10-05-2026"));
			trip4.setCosto(1.0);	
			trip4.setDestacado(1);
			trip4.setEstatus("Creado");
				
			lista.add(trip1);
			lista.add(trip2);
			lista.add(trip3);
			lista.add(trip4);

		} catch (ParseException e) {
			System.out.println(e.getMessage());
		}
	}
	
	@Override
	public List<Trip> buscarTodos(){
		return lista;
	}
	
	@Override
	public Trip buscarPorId(Integer idTrip) {
		for (Trip trip : lista)
			if (trip.getId()==idTrip)
				return trip;
		
		return null;
	}
	
	@Override
	public void guardar(Trip trip) {
		lista.add(trip);
	}

}
