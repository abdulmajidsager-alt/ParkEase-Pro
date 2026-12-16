package com.parkease.service;

import com.fasterxml.jackson.databind.ObjectMapper;import com.fasterxml.jackson.databind.SerializationFeature;import com.parkease.model.ParkingRecord;import java.nio.file.*;import java.util.List;
/** Strategy-style export facade: JSON is the portable interchange format. */
public class ExportService {
 private final ObjectMapper mapper=new ObjectMapper().findAndRegisterModules().enable(SerializationFeature.INDENT_OUTPUT);
 public void exportJson(List<ParkingRecord> records,Path target)throws Exception{mapper.writeValue(target.toFile(),records);}
 public List<ParkingRecord> importJson(Path source)throws Exception{return mapper.readerForListOf(ParkingRecord.class).readValue(source.toFile());}
}