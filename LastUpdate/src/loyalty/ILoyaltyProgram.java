package loyalty;

public interface ILoyaltyProgram extends ILoyaltyPointsManager, ILoyaltyRedemption {

    int getLoyaltyPoints(student.IStudent student);

}