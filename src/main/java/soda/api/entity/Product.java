package soda.api.entity;

import jakarta.persistence.*;

// OTRO COMENTARIO TRUCHO
@Entity
@Table(name = "products")
public class Product {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @Column(name = "description", nullable = false)
  private String description;

  @Column(name = "price", nullable = false)
  private double price;

  @ManyToOne()
  @JoinColumn(name = "id_category")
  private Category category;

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public Category getCategory() {
    return category;
  }

  public void setCategory(Category category) {
    this.category = category;
  }

  @Override
  public String toString() {
    return "Product [id=" + id + ", description=" + description + ", price=" + price + ", category=" + category + "]";
  }

}