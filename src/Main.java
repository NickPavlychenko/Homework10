//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Задача 1");

        System.out.println();

        String firstName = "Ivan";
        String middleName = "Ivanov";
        String lastname = "Ivanovich";
        String fullName = middleName + " " + firstName + " " + lastname;
        System.out.println("Ф.И.О. сотрудника - " +fullName);

        System.out.println();

        System.out.println("Задача 2");

        System.out.println();
        String fullname = fullName.toUpperCase();
        System.out.println(fullname);

        System.out.println();

        System.out.println("Задача 3");

        System.out.println();

        String fullNameOther = "Иванов Семён Семёнович";
        fullNameOther = fullNameOther.replace('ё', 'е');
        System.out.println("Данные Ф.И.О. сотрудника - " + fullNameOther);

    }
}