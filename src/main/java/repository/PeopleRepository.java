package repository;

import model.People;

import java.util.List;

public interface PeopleRepository extends BaseRepository<Long, People> {
    List<People> findByEmail(String email);

    People updateNameAndEmail(Long id, String name, String email);
}

