package com.parkease.service;
import com.parkease.model.ParkingRecord;import com.fasterxml.jackson.databind.ObjectMapper;import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.nio.file.*;import java.io.*;import java.util.*;
public class ExportService {
 public void json(List<ParkingRecord> records,Path path)throws IOException{new ObjectMapper().registerModule(new JavaTimeModule()).writerWithDefaultPrettyPrinter().writeValue(path.toFile(),records);}
 public void csv(List<ParkingRecord> records,Path path)throws IOException{try(BufferedWriter w=Files.newBufferedWriter(path)){w.write("ID,Plate,Owner,Space,Check In,Check Out,Fee,Status\n");for(ParkingRecord r:records)w.write(r.getId()+","+q(r.getPlate())+","+q(r.getOwner())+","+q(r.getSpaceId())+","+q(""+r.getCheckIn())+","+q(""+r.getCheckOut())+","+r.getFee()+","+q(r.getStatus())+"\n");}}
 private String q(String s){return "\""+(s==null?"":s.replace("\"","\"\""))+"\"";}
}
