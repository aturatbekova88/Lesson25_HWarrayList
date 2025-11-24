package serviceImpl;

import base.Database;
import models.Library;
import models.Reader;
import service.ReaderService;

import java.util.List;

public class ReaderServiceImpl implements ReaderService {

    @Override
    public void saveReader(Reader reader) {
        Database.readers.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return Database.readers;
    }

    @Override
    public Reader getReaderById(Long id) {
        try {
            if (id <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (Reader reader : Database.readers) {
                if (reader.getId() == id) {
                    return reader;
                }
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
        return null;
    }

    @Override
    public Reader updateReader(Long id, Reader newReader) {
        try {
            if (id <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (int i = 0; i < Database.readers.size(); i++) {
                if (Database.readers.get(i).getId() == id) {
                    Database.readers.set(i, newReader);
                }
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
        return null;
    }

    @Override
    public void assignReaderToLibrary(Long readerId, Long libraryId) {
        Reader reader = null;
        Library library = null;
        try {
            if (readerId <= 0 || libraryId <= 0) {
                throw new RuntimeException("Ошибка, ID не должен быть меньше 0 или же равнятся 0 ");
            }
            for (Reader r : Database.readers) {
                if (r.getId() == readerId) {
                    reader = r;
                    break;
                }

            }
            for (Library l : Database.libraries) {
                if (l.getId() == libraryId) {
                    library = l;

                }
            }
            if (reader == null) {
                throw new RuntimeException("не существует такого Reader с таким ID");
            }
            if (library == null) {
                throw new RuntimeException("не существует такого Library с таким ID");
            }
            library.getReaders().add(reader);
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }
}



