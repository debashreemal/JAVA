package Debss.demo.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vehicleId;
    private String brand;
    private String model;
    private String vehicleType;
    private String fuelType;
    private Integer manufacturingYear;
    private BigDecimal price;
    private String registrationNumber;

    public Integer getVehicleId() { return vehicleId; }
    public void setVehicleId(Integer v) { vehicleId = v; }

    public String getBrand() { return brand; }
    public void setBrand(String v) { brand = v; }

    public String getModel() { return model; }
    public void setModel(String v) { model = v; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String v) { vehicleType = v; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String v) { fuelType = v; }

    public Integer getManufacturingYear() { return manufacturingYear; }
    public void setManufacturingYear(Integer v) { manufacturingYear = v; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal v) { price = v; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String v) { registrationNumber = v; }
    
}
