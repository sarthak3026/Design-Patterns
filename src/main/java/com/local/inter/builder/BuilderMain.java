package com.local.inter.builder;

public class BuilderMain {
    public static void main(String[] args) {
        User user1 = new User.Builder("Sarthak").build();
        User user2 = new User.Builder("Samarth")
                .aadhar("1234")
                .addFriend("Hello")
                .address("Bangalore")
                .build();
    }
}
