
/**
 * Write a description of class Scenario_Two_SimpleRulesDemo here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scenario_Two_SimpleRulesDemo {
    public static void main(String[] args) {

        String categories[] = {"Fiction", "Nepali"};
        String titles[][] = {{"Asahamati - 5"}, {null}};
        double prices[][] = {{750.0}, {500.0}};

        for(int i = 0; i < categories.length; i++) {
            System.out.print(categories[i] + " ");

            if(titles[i][0] != null) {
                System.out.print(titles[i][0] + " ");
            } else {
                System.out.print("[no title] ");
            }

            System.out.printf("%.2f\n", prices[i][0]);
        }

        double avg = (prices[0][0] + prices[1][0]) / 2;
        System.out.printf("%.2f\n", avg);
    }
}
