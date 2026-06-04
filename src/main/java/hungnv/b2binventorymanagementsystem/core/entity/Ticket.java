package hungnv.b2binventorymanagementsystem.core.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "ticket_number", nullable = false, unique = true, length = 50)
	private String ticketNumber;
	@Column(name = "ticket_type", nullable = false, unique = false, length = 50)
	@Enumerated(EnumType.STRING)
	private String ticketType;
	@Column(name = "ticket_status", nullable = false, unique = false, length = 50)
	@Enumerated(EnumType.STRING)
	private String ticketStatus;
	@Column(name = "source", nullable = true, unique = false, length = 50)
	private Long source;
	@Column(name = "destination", nullable = true, unique = false, length = 50)
	private Long destination;
	@Column(name = "created_by", nullable = false, unique = false, length = 50)
	private Long createdBy;
	@Column(name = "processed_by", nullable = false, unique = false, length = 50)
	private Long processedBy;
	@Column(name = "created_at", nullable = false, unique = false, length = 50)
	private LocalDateTime createdAt;
	
	@PrePersist
	protected void onCreate() {
		this.createdAt = LocalDateTime.now();
	}
}
