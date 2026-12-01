class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final Map<Integer, Integer> freqMap = new HashMap<>();
        Integer currVal;
        for (int num: nums) {
            currVal = freqMap.get(num);
            if (currVal == null) {
                currVal = 0;
            }
            freqMap.put(num, currVal+1);
        }
        final Map<Integer, List<Integer>> freqNumMap = new HashMap<>();
        for (int num: freqMap.keySet()) {
            freqNumMap.computeIfAbsent(freqMap.get(num), t -> new ArrayList<>()).add(num);
        }
        final List<Integer> sortedKeys = freqNumMap.keySet().stream().sorted(Comparator.reverseOrder()).toList();
        final int[] topK = new int[k];
        int pending = k, curr = 0, idx = 0;
        while (pending > 0) {
            List<Integer> values = freqNumMap.get(sortedKeys.get(idx++));
            for (int value: values.subList(0, Math.min(values.size(), pending))) {
                topK[curr++] = value;
            }
            pending -= Math.min(values.size(), pending);
        }
        return topK;
    }
}
