package ie.ul.records.repository;

import ie.ul.records.model.Programme;
import java.io.IOException;
import java.util.List;


//**
// Defines operations for storing and getting programmes
//  */

public interface ProgrammeRepository {

    boolean add(Programme programme) throws IOException;

    Programme findByCode(String programmeCode) throws IOException;

    List<Programme> findAll() throws IOException;
}