package serviceImpl;

import base.Database;
import models.Library;
import service.LibraryService;

import java.util.List;

public class LibraryServiceImpl implements LibraryService {

    @Override
    public List<Library> saveLibrary(List<Library> libraries) {
        Database.libraries.addAll(libraries);
        return Database.libraries;
    }

    @Override
    public List<Library> getAllLibraries() {
        return Database.libraries;
    }

    @Override
    public Library getLibraryById(Long id) {
        for(Library library: Database.libraries) {
            if (library.getId() == id) {
                return library;
            }
        }
        return null;
    }

    @Override
    public Library updateLibrary(Long id, Library newlibrary) {
        for (int i = 0; i < Database.libraries.size(); i++) {
            if (Database.libraries.get(i).getId() == id) {
                Database.libraries.set(i,newlibrary);
            }
        }
        return null;
    }

    @Override
    public String deleteLibrary(Long id) {
        boolean removed = Database.libraries.removeIf(library -> library.getId()==id);
        if (removed){
            return "удалено";
        }else {
            return "не существует такого ID";
        }
    }
}
