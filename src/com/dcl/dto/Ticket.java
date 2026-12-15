package com.dcl.dto;

public class Ticket {
	private int ticketId;
	private String title;
	private String description;
	private String severity;      
	private String status;       
	private int reportedBy;
	private Integer assignedTo;   
	private java.sql.Timestamp createdAt;
	private java.sql.Timestamp resolvedAt;
	public int getTicketId() {
		return ticketId;
	}
	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getSeverity() {
		return severity;
	}
	public void setSeverity(String severity) {
		this.severity = severity;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getReportedBy() {
		return reportedBy;
	}
	public void setReportedBy(int reportedBy) {
		this.reportedBy = reportedBy;
	}
	public Integer getAssignedTo() {
		return assignedTo;
	}
	public void setAssignedTo(Integer assignedTo) {
		this.assignedTo = assignedTo;
	}
	public java.sql.Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(java.sql.Timestamp createdAt) {
		this.createdAt = createdAt;
	}
	public java.sql.Timestamp getResolvedAt() {
		return resolvedAt;
	}
	public void setResolvedAt(java.sql.Timestamp resolvedAt) {
		this.resolvedAt = resolvedAt;
	}
	
	@Override
	public String toString() {
		return "Ticket [ticketId=" + ticketId + ", title=" + title + ", description=" + description + ", severity="
				+ severity + ", status=" + status + ", reportedBy=" + reportedBy + ", assignedTo=" + assignedTo
				+ ", createdAt=" + createdAt + ", resolvedAt=" + resolvedAt + "]";
	}
	
	
}
