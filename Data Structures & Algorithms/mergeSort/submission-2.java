// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        divide(pairs, 0, pairs.size() - 1);
        return pairs;
    }
    private void divide(List<Pair> pairs, int l, int r) {
        if(l >= r) return;
        int m = (l + r) >> 1; // Update to bit operation
        divide(pairs, l, m);
        divide(pairs, m + 1, r);
        conquer(pairs, l, m, r);
    }
    private void conquer(List<Pair> pairs, int l, int m, int r) {
        List<Pair> tmp = new ArrayList<>();
        int i = l, j = m + 1;
        while(i <= m && j <= r) {
            if(pairs.get(i).key <= pairs.get(j).key) {
                tmp.add(pairs.get(i++));
            } else {
                tmp.add(pairs.get(j++));
            }
        }
        while(i <= m) {
            tmp.add(pairs.get(i++));
        }
        while(j <= r) {
            tmp.add(pairs.get(j++));
        }
        for(i = l; i <= r; i++) {
            pairs.set(i, tmp.get(i - l));
        }
    }
}
