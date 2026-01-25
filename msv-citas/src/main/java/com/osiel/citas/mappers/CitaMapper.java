package com.osiel.citas.mappers;

import org.springframework.stereotype.Component;

import com.example.demo.dto.DatosMedico;
import com.example.demo.dto.DatosPaciente;
import com.example.demo.dto.MedicoResponse;
import com.example.demo.dto.PacienteResponse;
import com.example.demo.enums.EstadoCita;
import com.example.demo.enums.EstadoRegistro;
import com.example.demo.mappers.CommonMapper;
import com.osiel.citas.dtos.CitaRequest;
import com.osiel.citas.dtos.CitaResponse;
import com.osiel.citas.entities.Cita;

@Component
public class CitaMapper implements CommonMapper<CitaRequest, CitaResponse, Cita> {

	@Override
	public CitaResponse entityToResponse(Cita entity) {
if(entity == null) return null;
		
		
		return new CitaResponse(
				entity.getId(), 
				null, 
				null,
				entity.getFechaCita(), 
				entity.getSintomas(),  
				entity.getEstadoCita().getDescripcion());
	
		}
	
	
	public CitaResponse entityToResponse(Cita entity, PacienteResponse paciente, MedicoResponse medico) {
		if(entity == null) return null;
				
				return new CitaResponse(
						entity.getId(), 
						datosPacienteFromPacienteResponse(paciente),
						
						datosMedicoFromMedicoResponse(medico),
						entity.getFechaCita(), 
						entity.getSintomas(),  
						entity.getEstadoCita().getDescripcion());	
				}

	@Override
	public Cita requestToEntity(CitaRequest request) {
		if(request == null) return null;
		
		Cita cita = new Cita();
		
		cita.setIdPaciente(request.idPaciente());
		cita.setIdMedico(request.idMedico());
		cita.setFechaCita(request.fechaCita());;
		cita.setSintomas(request.sintomas());
		cita.setEstadoCita(EstadoCita.PENDIENTE);
		cita.setEstadoRegistro(EstadoRegistro.ACTIVO);
		
		return cita;
	}

	@Override
	public Cita updateEntityFromRequest(CitaRequest request, Cita entity) {
		if(entity == null || request == null ) return null;
		
		entity.setIdPaciente(request.idPaciente());
		entity.setIdMedico(request.idMedico());
		entity.setFechaCita(request.fechaCita());;
		entity.setSintomas(request.sintomas());
		
		return entity;
	}
	
	
	public Cita updateEntityFromRequest(CitaRequest request, Cita entity, EstadoCita estadoCita) {
		if(entity == null || request == null ) return null;
		
		Cita cita = updateEntityFromRequest(request, entity);
		
		cita.setEstadoCita(estadoCita);
		
		return entity;
	}
	
	private DatosPaciente datosPacienteFromPacienteResponse(PacienteResponse paciente) {
	    if (paciente == null) return null;

	    
	    String diagnosticoIMC = obtenerDiagnosticoIMC(paciente.imc());

	    return new DatosPaciente(
	            paciente.nombre(),
	            paciente.numeroExpediente(),
	            paciente.edad() + " años",
	            paciente.peso() + "kg.",
	            paciente.estatura() + "m.",
	            String.format("%.2f - %s", paciente.imc(), diagnosticoIMC), 
	            paciente.telefono()
	    );
	}
	
	private DatosMedico datosMedicoFromMedicoResponse(MedicoResponse medico) {
		if(medico == null) return null;
		
		return new DatosMedico(
				medico.nombre(),
				medico.cedulaProfesional(),
				medico.especialidad()
				);
	}
	
	private String obtenerDiagnosticoIMC(Double imc) {
	    if (imc == null) return "Sin datos";

	    if (imc < 18.5) {
	        return "Bajo peso";
	    } else if (imc <= 24.9) {
	        return "Normal";
	    } else if (imc <= 29.9) {
	        return "Sobre peso";
	    } else if (imc <= 34.9) {
	        return "Obesidad I";
	    } else if (imc <= 39.9) {
	        return "Obesidad II";
	    } else {
	        return "Obesidad Extrema III";
	    }
	}

}
