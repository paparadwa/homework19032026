public class Main {
    public static void main(String[] args) {
        //task 1
        System.out.println("_____TASK 1_____");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + ' ' + firstName + ' ' + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);
        //task 2
        System.out.println("_____TASK 2_____");
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullName.toUpperCase());
        //task 3
        System.out.println("_____TASK 3_____");
        String fullName2 = "Иванов Семён Семёнович";
        System.out.println("fullName2 = " + fullName2.replace("ё", "е"));
    }
}