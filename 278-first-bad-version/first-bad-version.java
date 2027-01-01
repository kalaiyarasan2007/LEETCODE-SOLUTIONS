/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {

        int l = 1;
        int r = n;

        while (l < r) {

            int mid = l + (r - l) / 2;  // midlle find pananum athuku intah formula ;

            if (isBadVersion(mid)) {
                r = mid;// true na etha false um illa nu artham ;
            } else {
                l = mid + 1;// flase na etho misa take appo athuku apppuramm vara ellam mistake ;
            }
        }

        return l; // false ahh print pandrom;
    }
}