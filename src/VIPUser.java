public class VIPUser extends User{
    private int bonusPoints;

    public VIPUser(long id, String fullName, String email, int age, int bonusPoints) {
        super(id, fullName, email, age);
        this.bonusPoints = bonusPoints;
    }


    public int getBonusPoints() {
        return bonusPoints;
    }

    public void setBonusPoints(int bonusPoints) {
        this.bonusPoints = bonusPoints;
    }

    @Override
    public void showInfo() {
        System.out.println("VIP Пользователь: " + getFullName() + "ID: " + getId() + "Бонусы: " + bonusPoints);
    }


}
