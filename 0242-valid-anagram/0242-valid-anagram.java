class Solution {
    public boolean isAnagram(String s, String t) {
        // Map<Character,Integer> hm1=new HashMap<>();
        // Map<Character,Integer> hm2=new HashMap<>();

        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        // }

        // for(int i=0;i<t.length();i++){
        //     char ch=t.charAt(i);
        //     hm2.put(ch,hm2.getOrDefault(ch,0)+1);
        // }

        // if(hm1.size()!=hm2.size()){
        //     return false;
        // }

        // for(char ch:hm1.keySet()){
        //     if(!hm2.containsKey(ch)){
        //         return false;
        //     }

        //     int a=hm1.get(ch);
        //     int b=hm2.get(ch);

        //     if(a!=b){
        //         return false;
        //     }
        // }
        // return true;

        int freq[]=new int[26];

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }

        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            freq[ch-'a']--;
        }

        for(int i=0;i<26;i++){
            if(freq[i]!=0){
                return false;
            }
        }
        return true;
    }
}