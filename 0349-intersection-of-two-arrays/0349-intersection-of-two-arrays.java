class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        // Arrays.sort(nums1);
        // Arrays.sort(nums2);
        // int i=0;
        // int j=0;
        // int n1=nums1.length;
        // int n2=nums2.length;
        // List<Integer> arr=new ArrayList<>();
        // while(i<n1 && j<n2){
        //     if(nums1[i]==nums2[j]){
        //         if(!arr.contains(nums1[i])){
        //             arr.add(nums1[i]);
        //         }
        //         i++;
        //         j++;
        //     }
        //     else if(nums1[i]>nums2[j]){
        //         j++;
        //     }
        //     else{
        //         i++;
        //     }
        // }


        Set<Integer> hs=new HashSet<>();
        for(int num:nums1){
            hs.add(num);
        }

        List<Integer> arr=new ArrayList<>();
        for(int num:nums2){
            if(hs.contains(num)){
                arr.add(num);
                hs.remove(num);
            }
        }
        int ans[]=new int[arr.size()];
        for(int p=0;p<arr.size();p++){
            ans[p]=arr.get(p);
        }
        return ans;
    }
}