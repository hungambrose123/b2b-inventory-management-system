package hungnv.b2binventorymanagementsystem.core.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "product_name", nullable = false, unique = false, length = 50)
	private String productName;
	@Column(name = "product_description", nullable = true, unique = false, length = 500)
	private String productDescription;
	@Column(name = "product_brand", nullable = true, unique = false, length = 500)
	private String productBrand;
	
	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
	private List<Stock> stockDistributions = new ArrayList<>();
;
}
