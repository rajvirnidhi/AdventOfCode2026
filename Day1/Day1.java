import java.io.*;
import java.util.*;

class Day1{
    public static void main(String[] args) throws FileNotFoundException, IOException{
        
        List<Integer> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            list.add(Integer.parseInt(line.trim()));
        }

        br.close();

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < list.size(); i++){
            map.put(list.get(i), map.getOrDefault(list.get(i), 0) + 1);
        }
        
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue()
        );
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            pq.add(entry);
        }

        int a = pq.poll().getKey();
        int b = pq.poll().getKey();
        int c = pq.poll().getKey();

        System.out.println(a * b * c);
    }


}
