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
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "supplierr_name", nullable = false, unique = true, length = 50)
	private String supplierName;
	@Column(name = "supplier_description", nullable = true, unique = false, length = 500)
	private String supplierDescription;
	@Column(name = "supplier_location", nullable = true, unique = false, length = 500)
	private String supplierrLocation;
}
