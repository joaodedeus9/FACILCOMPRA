package com.facilcompra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @Column(length = 2000) private String description;
    @NotNull @DecimalMin("0.01") @Column(precision=12,scale=2) private BigDecimal price;
    @Column(precision=12,scale=2) private BigDecimal promotionalPrice;
    @Min(0) private int stock;
    private String category;
    @Column(length=1000) private String imageUrl;
    private String sellerName;
    @Column(name = "seller_id")
    private Long sellerId;
    public Product() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal price){this.price=price;}
    public BigDecimal getPromotionalPrice(){return promotionalPrice;} public void setPromotionalPrice(BigDecimal promotionalPrice){this.promotionalPrice=promotionalPrice;}
    public int getStock(){return stock;} public void setStock(int stock){this.stock=stock;}
    public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String imageUrl){this.imageUrl=imageUrl;}
    public String getSellerName(){return sellerName;} public void setSellerName(String sellerName){this.sellerName=sellerName;}
    public Long getSellerId(){return sellerId;}
public void setSellerId(Long sellerId){this.sellerId=sellerId;}
}
