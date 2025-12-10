package com.sellcar.entity.car;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "car_evaluation_photo")
public class CarEvaluationPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "photo_url", nullable = false)
    private String photoURL;

    @ManyToOne
    @JoinColumn(name = "car_detail_evaluation_id")
    private CarDetailEvaluation carDetailEvaluation;

    public CarDetailEvaluation getCarDetailEvaluation() {
        return carDetailEvaluation;
    }

    public void setCarDetailEvaluation(CarDetailEvaluation carDetailEvaluation) {
        this.carDetailEvaluation = carDetailEvaluation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhotoURL() {
        return photoURL;
    }

    public void setPhotoURL(String photoURL) {
        this.photoURL = photoURL;
    }
}