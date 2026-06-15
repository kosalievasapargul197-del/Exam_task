//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        EventService eventService = new EventService();

        User user = new User(1,"Иван Золо", "ivan@mail.ru", 23);
        VIPUser vipUser = new VIPUser(2, "Анна Смирнова", "anna@vip.com", 30, 500);
        Event event = new Event(100, "Java для новичков", EventType.CONFERENCE, 1,0);

        eventService.createUser(user);
        eventService.createVIPUser(vipUser);
        eventService.createEvent(event);

        eventService.showAllInfo();

        eventService.print(user);
        eventService.print(vipUser);
        System.out.println();

        System.out.println("--- Проверка регистрации ---");
        eventService.registerUser();
        eventService.registerUser();

        System.out.println("--- Проверка отмены ---");
        eventService.cancelRegister();
        eventService.cancelRegister();
        System.out.println();

        eventService.showAllInfo();

    }
}