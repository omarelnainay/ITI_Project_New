package loyalty;

import student.IStudent;

public interface ILoyaltyRedemption {

    void incrementRedemption(int n);

    void setRedeemStrategy(IredeemPoints strategy);

    boolean redeemPoints(IStudent student);
}