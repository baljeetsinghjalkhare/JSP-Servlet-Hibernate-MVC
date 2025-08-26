package com.bs.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="ticket_data")
public class Ticket {
	@Id
	@Column(name="ticket_code")
    private int tcode;
	
	@Column(name="ticket_name")
	private String text;
	
	@Column(name="raise_date")
	private Date raiseDate;

}
