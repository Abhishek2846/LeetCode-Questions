class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for (int b : bulbs) freq[b]++;
        //frequency array lai lidho badha no hve jeni frequency 2 no multiple nai ho to e on j rese.
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++)
            if (freq[i] % 2 == 1) ans.add(i);

        return ans;
    }
}