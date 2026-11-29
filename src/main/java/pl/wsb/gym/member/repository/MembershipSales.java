package pl.wsb.gym.member.repository;

import java.math.BigDecimal;

public interface MembershipSales {
    String getMembershipName();
    long getMemberCount();
    BigDecimal getTotalRevenue();
}