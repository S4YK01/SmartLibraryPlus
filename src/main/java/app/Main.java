package app;

import dao.*;
import entity.*;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDao bookDao = new BookDao();
        StudentDao studentDao = new StudentDao();
        LoanDao loanDao = new LoanDao();

        while (true) {
            System.out.println("\n1-Kitap Ekle\n2-Kitapları Listele\n3-Öğrenci Ekle\n4-Öğrencileri Listele\n5-Kitap Ödünç Ver\n6-Ödünç Listesi\n7-Kitap Geri Al\n0-Çıkış");
            int secim = sc.nextInt();

            if (secim == 0) break;

            if (secim == 1) {
                Book b = new Book();
                sc.nextLine();
                System.out.print("Başlık: ");
                b.setTitle(sc.nextLine());
                System.out.print("Yazar: ");
                b.setAuthor(sc.nextLine());
                System.out.print("Yıl: ");
                b.setYear(sc.nextInt());
                b.setStatus(Book.Status.AVAILABLE);
                bookDao.save(b);
            }

            if (secim == 2) {
                for (Book b : bookDao.getAll()) {
                    System.out.println(b.getId() + " - " + b.getTitle() + " (" + b.getStatus() + ")");
                }
            }

            if (secim == 3) {
                Student s = new Student();
                sc.nextLine();
                System.out.print("Ad: ");
                s.setName(sc.nextLine());
                System.out.print("Bölüm: ");
                s.setDepartment(sc.nextLine());
                studentDao.save(s);
            }

            if (secim == 4) {
                for (Student s : studentDao.getAll()) {
                    System.out.println(s.getId() + " - " + s.getName());
                }
            }

            if (secim == 5) {
                System.out.print("Öğrenci ID: ");
                int sid = sc.nextInt();
                System.out.print("Kitap ID: ");
                int bid = sc.nextInt();

                Book book = bookDao.getById(bid);
                if (book.getStatus() == Book.Status.BORROWED) {
                    System.out.println("Kitap zaten ödünçte!");
                    continue;
                }

                Loan loan = new Loan();
                loan.setStudent(studentDao.getById(sid));
                loan.setBook(book);
                loan.setBorrowDate(LocalDate.now());
                loanDao.save(loan);

                book.setStatus(Book.Status.BORROWED);
                bookDao.update(book);
            }

            if (secim == 6) {
                for (Loan l : loanDao.getAll()) {
                    System.out.println(
                        l.getStudent().getName() + " | " +
                        l.getBook().getTitle() + " | " +
                        l.getBorrowDate() + " | " +
                        l.getReturnDate()
                    );
                }
            }

            if (secim == 7) {
                System.out.print("Loan ID: ");
                int lid = sc.nextInt();
                Loan loan = loanDao.getAll().stream().filter(l -> l.getId() == lid).findFirst().orElse(null);
                if (loan != null) {
                    loan.setReturnDate(LocalDate.now());
                    loanDao.update(loan);

                    Book b = loan.getBook();
                    b.setStatus(Book.Status.AVAILABLE);
                    bookDao.update(b);
                }
            }
        }
    }
}
