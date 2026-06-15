public class EventService {
    private User user;
    private VIPUser vipUser;
    private Event event;

    public void createUser(User user){
        this.user = user;
    }

    public void createVIPUser(VIPUser vipUser){
        this.vipUser = vipUser;
    }

    public void createEvent(Event event){
        this.event = event;
    }

    public void registerUser(){
        if (event == null){
            System.out.println("Сначала создайте мероприятие!");
            return;
        }

        if(event.getCurrentCount() < event.getMaxParticipants()){
            event.setCurrentCount(event.getCurrentCount() + 1);
            System.out.println("Успешная регистрация! Текущее кол-во: " + event.getCurrentCount());
        }else {
            System.out.println("Мест нет");
        }
    }

    public void cancelRegister(){
        if(event == null)
            return;

        if(event.getCurrentCount() > 0){
            event.setCurrentCount(event.getCurrentCount() - 1);
            System.out.println("Регистрация отменена. Текущее кол-во: " + event.getCurrentCount());
        } else {
            System.out.println("Нет зарегистрированных пользователей");
        }
    }

    public void showAllInfo(){
        System.out.println("--- ИНФОРМАЦИЯ О СИСТЕМЕ ---");
        if(user != null) user.showInfo();
        if(vipUser != null) vipUser.showInfo();
        if(event != null) event.printEventInfo();
    }

    public void print(Person person){
        if(person != null){
            person.showInfo();
        }
    }






}
