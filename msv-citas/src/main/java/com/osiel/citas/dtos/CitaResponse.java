package com.osiel.citas.dtos;

import java.time.LocalDateTime;

import com.example.demo.dto.DatosMedico;
import com.example.demo.dto.DatosPaciente;
import com.fasterxml.jackson.annotation.JsonFormat;

public record CitaResponse(
		Long id,
		DatosPaciente datosPaciente,
		DatosMedico datosMedico,
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
		LocalDateTime fechaCita,
		String sintomas,
		String estadoCita
		) {

}
