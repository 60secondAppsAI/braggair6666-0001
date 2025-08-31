package com.braggair6666.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="communications")
@Getter @Setter @NoArgsConstructor
public class Communication {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="communication_id")
	private Integer communicationId;
    
  	@Column(name="sender_id")
	private Integer senderId;
    
  	@Column(name="receiver_id")
	private Integer receiverId;
    
  	@Column(name="message")
	private String message;
    
  	@Column(name="sent_date")
	private Date sentDate;
    

}
