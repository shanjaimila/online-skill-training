
package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.*;

@Entity
public class Payment
{
  @Id
  private Long paymentId;
  private Double amount;
  private Date paymentDate;
  private Long memberId;
  public Payment()
  {

  }
  public Long getPaymentId() {
    return paymentId;
  }
  public void setPaymentId(Long paymentId) {
    this.paymentId = paymentId;
  }
  public Double getAmount() {
    return amount;
  }
  public void setAmount(Double amount) {
    this.amount = amount;
  }
  public Date getPaymentDate() {
    return paymentDate;
  }
  public void setPaymentDate(Date paymentDate) {
    this.paymentDate = paymentDate;
  }
  public Long getMemberId() {
    return memberId;
  }
  public void setMemberId(Long memberId) {
    this.memberId = memberId;
  }
  
  

  
}


