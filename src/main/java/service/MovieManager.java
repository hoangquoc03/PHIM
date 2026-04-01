package service;

import model.Movie;
import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {

    private List<T> list = new ArrayList<>();
    public void add(T movie) {
        list.add(movie);
    }

    public T findById(String id) {
        for (T m : list) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    public void delete(String id) throws Exception {
        T m = findById(id);
        if (m == null) {
            throw new Exception("Không tìm thấy phim!");
        }
        list.remove(m);
    }

    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (T m : list) {
            System.out.println(m);
        }
    }

    public void searchByName(String keyword) {
        boolean found = false;

        for (T m : list) {
            if (m.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(m);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phim!");
        }
    }

    public void filterByRating() {
        for (T m : list) {
            if (m.getRating() > 8.0) {
                System.out.println(m);
            }
        }
    }
}