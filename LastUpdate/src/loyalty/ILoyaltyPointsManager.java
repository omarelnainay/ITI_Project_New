package loyalty;

import student.IStudent;

public interface ILoyaltyPointsManager {

    void awardPoints(IStudent student, double orderTotal);

    void addPoints(IStudent student, int points);

    void deductPoints(IStudent student, int points);

}