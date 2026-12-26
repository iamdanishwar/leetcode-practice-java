class Solution {
    public int totalFruit(int[] fruits) {
        
        int n = fruits.length;
        int i = 0;
        int max = 0;

        Map<Integer, Integer> basket = new HashMap<>();

        for (int j = 0; j < n; j++) {
            basket.put(fruits[j], basket.getOrDefault(fruits[j], 0) + 1);

            if (basket.size() > 2) {
                basket.put(fruits[i], basket.get(fruits[i]) - 1);

                if (basket.get(fruits[i]) == 0) {
                    basket.remove(fruits[i]);
                }

                i++;
            }

            if (basket.size() <= 2) {
                max = Math.max(max, j - i + 1);
            }
        }

        return max;
    }
}
