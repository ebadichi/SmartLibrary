    package com.example.smartlibrary;
    public class Book {
        public String id;
        public String title;
        public String author;
        public String category;
        public String imageUrl;
        public boolean isLoaned;

        public Book() {
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }

        public boolean isLoaned() {
            return isLoaned;
        }

        public void setLoaned(boolean loaned) {
            isLoaned = loaned;
        }

        public Book(String id, String title, String author, String category, String imageUrl) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.category = category;
            this.imageUrl = imageUrl;
            this.isLoaned = false;
        }
    }

