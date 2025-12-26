import java.util.*;

public class LabTestInfo {

    private List<String> testList = new ArrayList<>();

    public void addTestDetails(String testDetails) {
        testList.add(testDetails);
    }


    public List<String> getTestsWithinGivenCostRange(int minimumCost, int maximumCost) {
        List<String> filteredTests = new ArrayList<>();
        for (String detail : testList) {
            String[] parts = detail.split(":");
            String testName = parts[0];
            int cost = Integer.parseInt(parts[1]);
            if (cost >= minimumCost && cost <= maximumCost) {
                filteredTests.add(testName);
            }
        }
        return filteredTests;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LabTestInfo labTestInfo = new LabTestInfo();

        System.out.println("Enter the number of lab test details to be added");
        int n = Integer.parseInt(sc.nextLine());

        System.out.println("Enter lab test details (testName:cost)");
        for (int i = 0; i < n; i++) {
            String detail = sc.nextLine();
            labTestInfo.addTestDetails(detail);
        }

        System.out.println("Enter the minimum cost");
        int minCost = Integer.parseInt(sc.nextLine());

        System.out.println("Enter the maximum cost");
        int maxCost = Integer.parseInt(sc.nextLine());

        List<String> results = labTestInfo.getTestsWithinGivenCostRange(minCost, maxCost);

        if (results.isEmpty()) {
            System.out.println("No Tests found within the specified cost range");
        } else {
            System.out.println("Tests with cost between " + minCost + " and " + maxCost + " INR:");
            for (String test : results) {
                System.out.println(test);
            }
        }

        sc.close();
    }
}
