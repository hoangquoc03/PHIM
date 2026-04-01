package org.example;

import model.Movie;
import service.MovieManager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieManager<Movie> manager = new MovieManager<>();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Sửa phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Lọc rating > 8");
            System.out.println("0. Thoát");

            try {
                System.out.print("Chọn: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    // ===== THÊM =====
                    case 1:
                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Tên: ");
                        String title = sc.nextLine();

                        System.out.print("Đạo diễn: ");
                        String director = sc.nextLine();

                        System.out.print("Ngày phát hành (yyyy-MM-dd): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        System.out.print("Rating: ");
                        double rating = Double.parseDouble(sc.nextLine());

                        manager.add(new Movie(id, title, director, date, rating));
                        System.out.println("Thêm thành công!");
                        break;

                    // ===== SỬA =====
                    case 2:
                        System.out.print("Nhập ID cần sửa: ");
                        Movie m = manager.findById(sc.nextLine());

                        if (m == null) {
                            System.out.println("Không tìm thấy!");
                            break;
                        }

                        System.out.print("Tên mới: ");
                        m.setTitle(sc.nextLine());

                        System.out.print("Đạo diễn mới: ");
                        m.setDirector(sc.nextLine());

                        System.out.print("Ngày mới: ");
                        m.setReleaseDate(LocalDate.parse(sc.nextLine()));

                        System.out.print("Rating mới: ");
                        m.setRating(Double.parseDouble(sc.nextLine()));

                        System.out.println("Sửa thành công!");
                        break;

                    // ===== XÓA =====
                    case 3:
                        System.out.print("Nhập ID cần xóa: ");
                        manager.delete(sc.nextLine());
                        System.out.println("Xóa thành công!");
                        break;

                    // ===== HIỂN THỊ =====
                    case 4:
                        manager.display();
                        break;

                    // ===== TÌM =====
                    case 5:
                        System.out.print("Nhập tên: ");
                        manager.searchByName(sc.nextLine());
                        break;

                    // ===== LỌC =====
                    case 6:
                        manager.filterByRating();
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        return;

                    default:
                        System.out.println("Sai lựa chọn!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Rating phải là số!");
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Sai định dạng ngày (yyyy-MM-dd)!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}