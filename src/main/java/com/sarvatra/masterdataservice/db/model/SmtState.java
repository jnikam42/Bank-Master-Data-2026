package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.*;

@Entity
@Table(name = SmtState.SMT_STATE)
public class SmtState {
	
	final static String SMT_STATE = "smt_state";
	private static final String ID = "id";
	private static final String STATE_NAME = "state_name";
	private static final String SEQUENCE_NAME = "SMT_STATE_SEQ";
	@Id
	@Column(name = ID, length = 40)
	@SequenceGenerator(name = "seqGen", sequenceName = SEQUENCE_NAME, allocationSize = 1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seqGen")
	private Integer id ;
	
	
	@Column(name = STATE_NAME, length = 50)
	private String stateName;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
}
