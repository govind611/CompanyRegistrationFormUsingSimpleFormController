package com.example.model;

public class CodeSet {

	private int id;
	private String codesetId; // CODESET_ID
	private String codeValue; // CODE_VALUE
	private String codeDescription; // CODE_DESCRIPTION
	private String parent; // PARENT

	// Default Constructor
	
	  public CodeSet() {
	  
	  } 

	// --- Getters and Setters for all fields ---
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodesetId() {
		return codesetId;
	}

	public void setCodesetId(String codesetId) {
		this.codesetId = codesetId;
	}

	public String getCodeValue() {
		return codeValue;
	}

	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}

	public String getCodeDescription() {
		return codeDescription;
	}

	public void setCodeDescription(String codeDescription) {
		this.codeDescription = codeDescription;
	}

	public String getParent() {
		return parent;
	}

	public void setParent(String parent) {
		this.parent = parent;
	}

	@Override
	public String toString() {
		return "CodeSet [id=" + id + ", codesetId=" + codesetId + ", codeValue=" + codeValue + ", codeDescription=" + codeDescription + ", parent=" + parent + "]";
	}
}