package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.*;

@Entity
public class Membership
{
  @Id
  private Long membershipId;
  private Long memberId;
  private Long typeId;
  private Date starDate;
  private Date endDate;
  public Membership()
  {

  }

  public Long getMembershipId() {
    return membershipId;
  }
  public void setMembershipId(Long membershipId) {
    this.membershipId = membershipId;
  }
  public Long getMemberId() {
    return memberId;
  }
  public void setMemberId(Long memberId) {
    this.memberId = memberId;
  }
  public Long getTypeId() {
    return typeId;
  }
  public void setTypeId(Long typeId) {
    this.typeId = typeId;
  }
  public Date getStarDate() {
    return starDate;
  }
  public void setStarDate(Date starDate) {
    this.starDate = starDate;
  }
  public Date getEndDate() {
    return endDate;
  }
  public void setEndDate(Date endDate) {
    this.endDate = endDate;
  }
}
