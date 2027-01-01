class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        // initially all bulbs are off
        int arr[] = new int[101];

        // changing the state of bulb
        for(int i = 0; i < bulbs.size(); i++) {
            int b = bulbs.get(i);

            // if bulb is on then off, otherwise on
            if(arr[b] == 0) {
                arr[b] = 1;
            }
            else {
                arr[b] = 0;
            }
        }

        List<Integer> ans = new ArrayList<>();

        // adding only those bulbs which are on
        for(int i = 1; i <= 100; i++) {
            if(arr[i] == 1) {
                ans.add(i);
            }
        }

        return ans;
    }
}