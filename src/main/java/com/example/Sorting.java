package com.example;

/**
 * 排序算法集合。目前提供原地快速排序（三路划分）。
 *
 * <p>三路划分可以把与枢轴相等的元素一次归位，因此含大量重复值的数组不会退化成 O(n^2)；
 * 小区间改用插入排序，减少递归开销。
 */
public final class Sorting {
    /** 小于等于该长度的区间改用插入排序。 */
    private static final int INSERTION_SORT_THRESHOLD = 16;

    private Sorting() {
    }

    /**
     * 对数组做原地升序排序。
     *
     * @param values 待排序数组，允许为 {@code null}
     */
    public static void quickSort(int[] values) {
        if (values == null || values.length < 2) {
            return;
        }
        quickSort(values, 0, values.length - 1);
    }

    private static void quickSort(int[] values, int low, int high) {
        while (low < high) {
            if (high - low + 1 <= INSERTION_SORT_THRESHOLD) {
                insertionSort(values, low, high);
                return;
            }

            int mid = low + (high - low) / 2;
            int pivot = medianOfThree(values, low, mid, high);

            // 三路划分：[low, lt) < pivot，[lt, gt] == pivot，(gt, high] > pivot
            int lt = low;
            int i = low;
            int gt = high;
            while (i <= gt) {
                if (values[i] < pivot) {
                    swap(values, lt++, i++);
                } else if (values[i] > pivot) {
                    swap(values, i, gt--);
                } else {
                    i++;
                }
            }

            // 先递归较短的一侧，保证递归深度为 O(log n)
            if (lt - low < high - gt) {
                quickSort(values, low, lt - 1);
                low = gt + 1;
            } else {
                quickSort(values, gt + 1, high);
                high = lt - 1;
            }
        }
    }

    /** 返回 a[i]、a[j]、a[k] 的中位数（会调整三个位置的元素）。 */
    private static int medianOfThree(int[] a, int i, int j, int k) {
        if (a[i] > a[j]) {
            swap(a, i, j);
        }
        if (a[j] > a[k]) {
            swap(a, j, k);
        }
        if (a[i] > a[j]) {
            swap(a, i, j);
        }
        return a[j];
    }

    private static void insertionSort(int[] values, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            int current = values[i];
            int j = i - 1;
            while (j >= low && values[j] > current) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = current;
        }
    }

    private static void swap(int[] values, int i, int j) {
        if (i == j) {
            return;
        }
        int tmp = values[i];
        values[i] = values[j];
        values[j] = tmp;
    }
}
