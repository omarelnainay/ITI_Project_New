package loyalty;

import student.IStudent;

public interface IredeemPoints {

    boolean redeemPoints(IStudent student, ILoyaltyProgram loyaltyProgram);

}