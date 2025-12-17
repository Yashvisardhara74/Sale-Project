package com.example.Sale_Champaign_Management.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="campaign")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDate startdate;
    private LocalDate enddate;
    private String title;
    @OneToMany(mappedBy = "campaign",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ChampaignDiscount> champaignDiscounts = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getStartdate() {
        return startdate;
    }

    public void setStartdate(LocalDate startdate) {
        this.startdate = startdate;
    }

    public LocalDate getEnddate() {
        return enddate;
    }

    public void setEnddate(LocalDate enddate) {
        this.enddate = enddate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<ChampaignDiscount> getChampaignDiscounts() {
        return champaignDiscounts;
    }

    public void setChampaignDiscounts(List<ChampaignDiscount> champaignDiscounts) {
        this.champaignDiscounts = champaignDiscounts;
    }
}
