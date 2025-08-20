package com.himani.e_com.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    private LocalDate releaseDate;
    private boolean productAvailable;
    private int stockQuantity;

    private String imageName;
    private String imageType;

    @Lob
    private byte[] imageDate;

//    public void setImageName(String originalFilename) {
//    }
//
//    public void setImageType(String contentType) {
//    }
//
//    public void setImageDate(byte[] bytes) {
//    }
//
//    public byte[] getImageDate() {
//        return new byte[0];
//    }
//
//    public String getImageType() {
//        return "";
//    }
}
