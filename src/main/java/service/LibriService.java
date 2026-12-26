package service;

import exceptions.LibriValidationException;
import model.Libri;
import Repository.LibriRepository;
import java.sql.SQLException;
import java.util.ArrayList;

public class LibriService {
    private final LibriRepository repository = new LibriRepository();

    public void create(Libri s) throws LibriValidationException, SQLException {
        if (s.getTitulli().isBlank() || s.getAutori().isBlank()) {
            throw new LibriValidationException("Plotesoni titullin dhe autorin.");
        }
        if (s.getCmimi() < 0) {
            throw new LibriValidationException("Cmimi nuk mund te jete negativ.");
        }
        if (s.getViti() <= 0) {
            throw new LibriValidationException("Viti nuk eshte valid.");
        }
        repository.create(s);
    }

    public ArrayList<Libri> findAll() throws SQLException {
        return repository.findAll();
    }

    public ArrayList<Libri> search(String fjala) throws SQLException {
        return repository.search(fjala.trim());
    }

    public void delete(int id) throws LibriValidationException, SQLException {
        if (!repository.delete(id)) {
            throw new LibriValidationException("Nuk ekziston libri me ID " + id);
        }
    }
}

