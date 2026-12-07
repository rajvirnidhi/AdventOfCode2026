import java.util.*;

class Day5{
    public static void main(String[] args){
        String input = "[6] [*8] [9] [oct] [bksp] [*9] [/3] [0->5] [1->9]";

        HashSet<Integer> set = new HashSet<>();
        int i, j, k = 0;
        for (String part : input.split(" ")) {
            i = 0;
            if (part.matches("\\[\\d+\\]")) {
                i = Integer.parseInt(part.substring(1, part.length() - 1));
            }
            else if (part.matches("\\[\\d+->\\d+\\]")) {
                //replace the number before -> in i with the number after ->
                String[] nums = part.substring(1, part.length() - 1).split("->");
                int rep = Integer.parseInt(nums[1]);
                i = Integer.parseInt(String.valueOf(i).replace(nums[0], String.valueOf(rep)));
            }
            for (String part2 : input.split(" ")) {
                j = processInput(part2, i);
                for (String part3 : input.split(" ")) {
                    k = processInput(part3, j);
                    set.add(k);
                }
            }
        }

        int sum = 0;
        for (int val : set) {
            sum += val;
        }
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
