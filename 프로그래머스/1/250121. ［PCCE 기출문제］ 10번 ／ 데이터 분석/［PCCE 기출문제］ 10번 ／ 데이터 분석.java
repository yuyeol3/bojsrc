import java.util.*;


class Solution {
    Map<String, Integer> codeToIndex = Map.of("code", 0, "date", 1, "maximum", 2, "remain", 3);
    public Object[] solution(int[][] data, String ext, int val_ext, String sort_by) {
        int extIdx = codeToIndex.get(ext);
        int sortIdx = codeToIndex.get(sort_by);
        return  Arrays.stream(data)
            .filter((a) -> a[extIdx] < val_ext)
            .sorted((a, b)->Integer.compare(a[sortIdx], b[sortIdx]))
            .toArray();
        
        // return result;
    }
}