import java.util.Arrays;

public class InsertionSortByStep {

    public static void insertionSortByStep(int[] list) {
        for (int i = 1; i < list.length; i++) {
            int currentElement = list[i];
            int k;
            for (k = i - 1; k >= 0 && list[k] > currentElement; k--) {
                list[k + 1] = list[k];
            }
            list[k + 1] = currentElement;
            
            System.out.println("Sau buoc " + i + " (chen " + currentElement + "): " + Arrays.toString(list));
        }
    }

    public static void main(String[] args) {
        int[] list = {9, 5, 1, 4, 3, 6, 8};
        
        System.out.println("Mang ban dau: " + Arrays.toString(list));
        System.out.println("Bat dau sap xep chen...");
        
        insertionSortByStep(list);
        
        System.out.println("Mang cuoi cung: " + Arrays.toString(list));
    }
}