package hungnv.b2binventorymanagementsystem.core.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product_variants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductVariant {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "sku", nullable = false, unique = true, length = 50)
	private String SKU;
	@Column(name = "product_color", nullable = true, unique = false)
	private String productColor;
	@Column(name = "product_size", nullable = true, unique = false)
	private String productSize;
	@Column(name = "product_dimension", nullable = true, unique = false)
	private String productDimension;
}
