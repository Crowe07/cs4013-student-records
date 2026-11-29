package ie.ul.records.repository;

import ie.ul.records.model.Module;
import java.io.IOException;
import java.util.List;

public interface ModuleRepository {

    boolean add(Module module) throws IOException;

    Module findByCode(String moduleCode) throws IOException;

    List<Module> findAll() throws IOException;
}