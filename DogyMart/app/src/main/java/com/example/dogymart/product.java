package com.example.dogymart;

public class product {

        private int id;
        private String name;
        private double price;
        private String category;
        private String description;
        private String location;
        private byte[] image;

        public product(int id, String name, double price, String category,  String description, String location, byte[] image) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.category = category;
            this.description = description;
            this.location = location;
            this.image = image;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getLocation() {
            return location;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public byte[] getImage() {
            return image;
        }

        public void setImage(byte[] image) {
            this.image = image;
        }
    }

