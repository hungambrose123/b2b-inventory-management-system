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
@Table(name = "retailers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Retailer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "retailer_name", nullable = false, unique = true, length = 50)
	private String retailerName;
	@Column(name = "retailer_description", nullable = true, unique = false, length = 500)
	private String retailerDescription;
	@Column(name = "retailer_location", nullable = true, unique = false, length = 500)
	private String retailerLocation;
}
