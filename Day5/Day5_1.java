import java.util.*;

class Day5_1{
    public static void main(String[] args){
        String input = "[6] [*8] [9] [oct] [bksp] [*9] [/3] [0->5] [1->9]";

        String[] buttons = input.split(" ");

        Set<Integer> reachable = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        reachable.add(0);
        queue.add(0);

        while (!queue.isEmpty()) {
            int current = queue.remove();

            for (String button : buttons) {
                int result = processInput(button, current);

                // A button does nothing if its result exceeds four digits.
                if (result > 9999) {
                    result = current;
                }

                // Set.add returns true only when the number is new.
                if (reachable.add(result)) {
                    queue.add(result);
                }
            }
        }

        long sum = 0;
        for (int value : reachable) {
            sum += value;
        }

        System.out.println("Reachable numbers: " + reachable.size());
        System.out.println("Sum: " + sum);
    }

    public static int processInput(String button, int i) {
        if (button.matches("\\[\\d+\\]")) {
            i = i *10 + Integer.parseInt(button.substring(1, button.length() - 1));
        }
        else if (button.matches("\\[\\*\\d+\\]")) {
            i = i * Integer.parseInt(button.substring(2, button.length() - 1));
        }
        else if (button.matches("\\[\\/\\d+\\]")) {
            i = i / Integer.parseInt(button.substring(2, button.length() - 1));
        }
        else if (button.matches("\\[\\d+->\\d+\\]")) {
            //replace the number before -> in i with the number after ->
            String[] nums = button.substring(1, button.length() - 1).split("->");
            int rep = Integer.parseInt(nums[1]);
            i = Integer.parseInt(String.valueOf(i).replace(nums[0], String.valueOf(rep)));
        }
        else if (button.matches("\\[bksp\\]")) {
            i = i / 10;
        }
        else if (button.matches("\\[oct\\]")) {
            i = Integer.parseInt(Integer.toOctalString(i));
        }
        return i;
    }
}
