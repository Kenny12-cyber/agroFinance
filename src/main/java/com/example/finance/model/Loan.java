package com.example.finance.model;

import jakarta.persistence.*;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---------------- BASIC LOAN INFO ----------------

    @ManyToOne
    @JoinColumn(name = "loan_type_id", nullable = false)
    private LoanTypeEntity loanType;

    @Column(nullable = false)
    private Double loanAmount;

    @Column(nullable = false)
    private Integer repaymentPeriod; // months

    @Column(nullable = false)
    private String purpose;

    // ---------------- FARM DETAILS ----------------

    @Column(nullable = false)
    private Double farmSize; // acres

    @Column(nullable = false)
    private String farmLocation;

    // ---------------- LOAN STATUS ----------------
    // ✅ ENUM INSTEAD OF STRING

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    // ---------------- RELATIONSHIP ----------------

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User farmer;

    // ---------------- CONSTRUCTORS ----------------

    public Loan() {
        this.status = LoanStatus.PENDING; // default
    }

    // ---------------- GETTERS & SETTERS ----------------

    public Long getId() {
        return id;
    }

    public LoanTypeEntity getLoanType() {
        return loanType;
    }

    public void setLoanType(LoanTypeEntity loanType) {
        this.loanType = loanType;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getRepaymentPeriod() {
        return repaymentPeriod;
    }

    public void setRepaymentPeriod(Integer repaymentPeriod) {
        this.repaymentPeriod = repaymentPeriod;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public Double getFarmSize() {
        return farmSize;
    }

    public void setFarmSize(Double farmSize) {
        this.farmSize = farmSize;
    }

    public String getFarmLocation() {
        return farmLocation;
    }

    public void setFarmLocation(String farmLocation) {
        this.farmLocation = farmLocation;
    }

    public User getFarmer() {
        return farmer;
    }

    public void setFarmer(User farmer) {
        this.farmer = farmer;
    }

    // ✅ ENUM GETTER & SETTER

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}