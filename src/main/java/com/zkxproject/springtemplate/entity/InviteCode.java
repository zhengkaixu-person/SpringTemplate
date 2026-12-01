package com.zkxproject.springtemplate.entity;

public class InviteCode {

  private long id;
  private String codeHash;
  private String remark;
  private long accessDurationMinutes;
  private java.sql.Timestamp redeemExpireAt;
  private int status;
  private java.sql.Timestamp usedAt;
  private String sessionId;
  private String requestIdHash;
  private java.sql.Timestamp createdAt;
  private java.sql.Timestamp updatedAt;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getCodeHash() {
    return codeHash;
  }

  public void setCodeHash(String codeHash) {
    this.codeHash = codeHash;
  }


  public String getRemark() {
    return remark;
  }

  public void setRemark(String remark) {
    this.remark = remark;
  }


  public long getAccessDurationMinutes() {
    return accessDurationMinutes;
  }

  public void setAccessDurationMinutes(long accessDurationMinutes) {
    this.accessDurationMinutes = accessDurationMinutes;
  }


  public java.sql.Timestamp getRedeemExpireAt() {
    return redeemExpireAt;
  }

  public void setRedeemExpireAt(java.sql.Timestamp redeemExpireAt) {
    this.redeemExpireAt = redeemExpireAt;
  }


  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }


  public java.sql.Timestamp getUsedAt() {
    return usedAt;
  }

  public void setUsedAt(java.sql.Timestamp usedAt) {
    this.usedAt = usedAt;
  }


  public String getSessionId() {
    return sessionId;
  }

  public void setSessionId(String sessionId) {
    this.sessionId = sessionId;
  }


  public String getRequestIdHash() {
    return requestIdHash;
  }

  public void setRequestIdHash(String requestIdHash) {
    this.requestIdHash = requestIdHash;
  }


  public java.sql.Timestamp getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(java.sql.Timestamp createdAt) {
    this.createdAt = createdAt;
  }


  public java.sql.Timestamp getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(java.sql.Timestamp updatedAt) {
    this.updatedAt = updatedAt;
  }

}
