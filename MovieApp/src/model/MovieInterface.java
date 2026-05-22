package model;

import java.util.List;

public interface MovieInterface {
    void insert(Movie m);
    void update(Movie m);
    void delete(int id);
    List<Movie> getAll();
}
