class Solution {
    public String sortVowels(String s) {

        int[] freq = new int[5];
        int[] first = new int[5];

        char[] vowels = {'a', 'e', 'i', 'o', 'u'};

        Arrays.fill(first, Integer.MAX_VALUE);

        for( int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            for( int j = 0; j < 5; j++) {
                if( ch == vowels[j]) {
                    freq[j]++;

                    if( first[j] == Integer.MAX_VALUE) {
                        first[j] = i;
                    }
                }
            }
        }

        Integer[] order = {0, 1,2,3,4};

        Arrays.sort(order, (a, b)-> {
            if(freq[a] != freq[b]){
                return freq[b] - freq[a];
            }
            return first[a] - first[b];
        });

        char[] result = s.toCharArray();

        int index = 0;

        for( int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if( "aeiou".indexOf(ch) != -1) {
                while(freq[order[index]] == 0) {
                    index++;
                }

                result[i] = vowels[order[index]];

                freq[order[index]]--;
            }
            
        }
        

     return new String(result);
        
    }
}