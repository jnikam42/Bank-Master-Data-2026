package com.sarvatra.masterdataservice.db.model;

import jakarta.persistence.*;

@Entity
@Table(name = SmtDistrict.SMT_DISTRICT)
public class SmtDistrict {
	
	final static String SMT_DISTRICT = "smt_district";
	private static final String ID = "id";
	private static final String DISTRICT_NAME = "district_name";
	private static final String STATE_ID = "smt_state_id";
	private static final String SEQUENCE_NAME = "SMT_DESTRICT_SEQ";
	
	@Id
	@Column(name = ID, length = 40)
	@SequenceGenerator(name = "seqGen", sequenceName = SEQUENCE_NAME, allocationSize = 1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="seqGen")
	private Integer id ;
	
	@Column(name = STATE_ID, length = 40)
	private Integer state;
	
	@Column(name = DISTRICT_NAME, length = 50)
	private String districtName;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDistrictName() {
		return districtName;
	}
	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}
	public Integer getState() {
		return state;
	}
	public void setState(Integer state) {
		this.state = state;
	}
}
