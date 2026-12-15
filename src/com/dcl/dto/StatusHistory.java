package com.dcl.dto;

import java.sql.Timestamp;

public class StatusHistory {
	   private int historyId;
	    private int ticketId;
	    private String oldStatus;      // null for the very first entry of a ticket
	    private String newStatus;
	    private int changedBy;         // user_id of the person who changed it
	    private Timestamp changedAt;
	    
	    
		public int getHistoryId() {
			return historyId;
		}
		public void setHistoryId(int historyId) {
			this.historyId = historyId;
		}
		public int getTicketId() {
			return ticketId;
		}
		public void setTicketId(int ticketId) {
			this.ticketId = ticketId;
		}
		public String getOldStatus() {
			return oldStatus;
		}
		public void setOldStatus(String oldStatus) {
			this.oldStatus = oldStatus;
		}
		public String getNewStatus() {
			return newStatus;
		}
		public void setNewStatus(String newStatus) {
			this.newStatus = newStatus;
		}
		public int getChangedBy() {
			return changedBy;
		}
		public void setChangedBy(int changedBy) {
			this.changedBy = changedBy;
		}
		public Timestamp getChangedAt() {
			return changedAt;
		}
		public void setChangedAt(Timestamp changedAt) {
			this.changedAt = changedAt;
		}
		
		@Override
		public String toString() {
			return "StatusHistory [historyId=" + historyId + ", ticketId=" + ticketId + ", oldStatus=" + oldStatus
					+ ", newStatus=" + newStatus + ", changedBy=" + changedBy + ", changedAt=" + changedAt + "]";
		}
	    
	    
}
