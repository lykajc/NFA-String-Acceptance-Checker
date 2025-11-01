import java.util.*;

public class LabAct_2 {
    private Map<String, Map<Character, Set<String>>> checker;
    private String states;
    private Set<String> statechecker;

    public LabAct_2(){
        checker = new HashMap<>();
        statechecker = new HashSet<>();
        nfa();
    }
    private void nfa(){
        states = "q0";
        statechecker.add("q2");

        //q0
        Map<Character,Set<String>> q0 = new HashMap<>();
        q0.put('a', new HashSet<>(Arrays.asList("q0","q1")));
        q0.put('b', new HashSet<>(List.of("q0")));
        checker.put("q0", q0);

        //q1
        Map<Character,Set<String>> q1 = new HashMap<>();
        q1.put('a', new HashSet<>(Arrays.asList("q0","q1")));
        q1.put('b', new HashSet<>(Arrays.asList("q0","q2")));
        checker.put("q1", q1);

        //q2
        Map<Character,Set<String>> q2 = new HashMap<>();
        q2.put('a', new HashSet<>(List.of("q2")));
        q2.put('b', new HashSet<>(List.of("q2")));
        checker.put("q2", q2);
    }



    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        LabAct_2 NFA = new LabAct_2();

        while (true) {
            System.out.print("\n----------NFA string checker---------- ");
            System.out.print("\nEnter any binary string or (type exit to quit): ");
            String input = scan.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbyee poo.....");
                break;
            }

            // 0 AND 1 ONLY
            if (!NFA.isValidInput(input)) {
                System.out.println("Invalid input! Please enter only a's and b's.\n");
                continue;
            }
            boolean accepted = NFA.simulateQueue(input);
            System.out.println("Output:" + (accepted? "Accepted" : "Rejected"));
        }
        scan.close();
    }
    public boolean simulateQueue(String input) {
        Set<String> curStat = new HashSet<>();
        curStat.add(states);

        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);
            Set<String> nextStat = new HashSet<>();

            for (String state : curStat) {
                nextStat.addAll(getNextStates(state, symbol));
            }

            curStat = nextStat;
        }

        for (String state : curStat) {
            if (statechecker.contains(state)) {
                return true;
            }
        }

        return false;
    }

    private Set<String> getNextStates(String state, char symbol) {
        if (checker.containsKey(state)) {
            Map<Character, Set<String>> stateTrans = checker.get(state);
            if (stateTrans.containsKey(symbol)) {
                return new HashSet<>(stateTrans.get(symbol));
            }
        }
        return new HashSet<>();
    }
    private boolean isValidInput(String input) {
        return input != null && !input.isEmpty() && input.matches("[ab]+");
    }
}
