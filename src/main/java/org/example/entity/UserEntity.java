package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


    @NoArgsConstructor
    @AllArgsConstructor
    @Setter
    @Getter
    public class UserEntity implements Serializable {
        private String userId;
        private String fullName;
        private String phoneNumber;
        private String password;
        private String email;

        @Override
        public String toString() {
            return "FullName : " + fullName + "  " + "PhoneNumber : " + phoneNumber +  "  ";
        }
    }

