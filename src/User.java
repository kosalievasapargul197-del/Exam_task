public class User extends Person implements Printable{

    private String email;
    private int age;
    public User(long id, String fullName,String email, int age) {
        super(id, fullName);
        this.email = email;
        this.age = age;
    }

    @Override
    public void showInfo() {
        System.out.println("Пользователь: " + getFullName() + "ID: " + getId() + "Email: " + email + "Возраст: " + age);
    }


    @Override
    public void printInfo() {
        showInfo();
    }
}
