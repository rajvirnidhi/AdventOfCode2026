
import java.util.HashMap;

class Day2_1{
    public static void main(String[] args){
        String input = "ryvgrvvyoovvoyygyrvogorovroogoyoryyyrgvovrvoyovgovovorygvggooogrryvygrvggrgroyvvgvoyororooyroorroygvvrrryyyvgvvooyvvyvgrgogoorrvvgvyvooyvgrvovoygrryroovoogvrgyyogrryyyoovvoyyyyyvyovvooyvvoyggyoooryyryoyoyryygrovoovrooyrgogorovvrovgrvyoorvoyyovyoyroorrrvgvogyyoovoovgryrgoogovrgvoyvvoorvoovvrgyroogrovoyooyvrvgryorgyoogyvgrryggrggrvovovvroygovgyvororvgrgyroorvgvyrgvoorryroyoygovovygoorryyoooggoooyoygvgvrgooovoyovoryvrorrorgygyrgogyrgggyyooovvygoyogvvoogrgoorrovvovovggvroyrvgvvvooyvovrooyroorvyyyyoygoyooogyogvvoygyrvrrroyrvoooooryovvyryovoyvgvrroooyvvvgyrgoooyooogrrorvroyyvroyvogvyvyorovooyroyrogoooryryyrrogogrgorrgrovyoyovvvvygovovovvrogggvvovrogoyvvorooyyryvoyvvrgooyvvvygrvrggvrorogvvovoorvyyvoogrgoroorvoorgvyryorvgggvyyogogyooovgrvvoovyyrrryryyroovyryvryovrgrorvrvvogoovoryoyoyrvvoorgyogvvvgogyrrvgrrvoogyrgggorvoorovrvyovyroroyoygyoyroyovyyvogoyygryvorgroyyygryvryrgrygvggvggryyyoovvyovyyygyorvvyyyorvgrrvrvyrvooooryooooogogvyrgvvggyrogovorryvvoyoorrvryyyrooroooogrogryvvvgggr";

        String str = "roygbv";
        HashMap<Character, Integer> map = new HashMap<>();
        
        for(int i = 0; i < input.length(); i++){
            map.put(input.charAt(i), map.getOrDefault(input.charAt(i), 0) + 1);
        }

        int dist = 0;
        char current = 'r';
        String order = "rvbgyo";



        for(int i = 0; i < order.length(); i++){
            if (!map.containsKey(order.charAt(i))) {
                continue;
            }
            if(order.charAt(i) == current){
                dist += 6;
                dist += (map.getOrDefault('r', 0) - 1) * 6;
            }
            else{
                int index = str.indexOf(order.charAt(i)) - str.indexOf(current);
                if(index < 0){
                    index += 6;
                }
                dist += index;
                dist += (map.getOrDefault(order.charAt(i), 0) - 1) * 6;
                current = order.charAt(i);
            }
        }

        System.out.println(dist);
    }
}