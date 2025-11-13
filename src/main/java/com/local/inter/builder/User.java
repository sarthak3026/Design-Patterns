package com.local.inter.builder;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String address;
    private List<String> friends;
    private String aadhar;

    private User(Builder builder) {
        this.name = builder.name;
    }

    public static class Builder {
        private final String name;
        private String address;
        private List<String> friends = new ArrayList<>();
        private String aadhar;

        public Builder(String name) {
            this.name = name;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder aadhar(String aadhar) {
            this.aadhar = aadhar;
            return this;
        }

        public Builder addFriend(String friedName) {
            this.friends.add(friedName);
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
