package com.example.SpringDataJpa_10Dec.repository;

import com.example.SpringDataJpa_10Dec.entity.Library;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LibraryRepository {
    @PersistenceContext // to get object of entity manager from entity manager factory
    private EntityManager entityManager;

    @Transactional
    public void save(Library library){
        entityManager.persist(library); // persist in persistance container
    }

    @Transactional
    public Library findById(Long id){
        return entityManager.find(Library.class,id);
    }

    @Transactional
    public void saveAll(List<Library> libraryList){
        int counter = 0;
        int batchSize = 100;

        for(Library library : libraryList){
            save(library);
            if(counter % batchSize == 0){
                entityManager.flush(); // save in database
                entityManager.clear(); // clear persistance
            }
            counter++;
        }
        entityManager.flush();
        entityManager.clear();
    }

}
