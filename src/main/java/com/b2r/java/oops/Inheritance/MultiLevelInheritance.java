package com.b2r.java.oops.Inheritance;

class Author {
    void write() {
        System.out.println("writing...");
    }
}
class Book extends Author {
    void read() {
        System.out.println("reading...");
    }
}

class EBook extends Book {
    void download() {
        System.out.println("downloading...");
    }
}
public class MultiLevelInheritance {
    public static void main(String[] args) {
        EBook ebook = new EBook();
        ebook.write();
        ebook.read();
        ebook.download();
    }
}
