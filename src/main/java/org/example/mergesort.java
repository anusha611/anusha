package org.example;

public class mergesort {

        static void mergeSort(int[] arr, int l, int r) {
            if (l < r) {
                int m = (l + r) / 2;
                mergeSort(arr, l, m);
                mergeSort(arr, m + 1, r);
                merge(arr, l, m, r);
            }
        }

        static void merge(int[] arr, int l, int m, int r) {
            int[] temp = new int[r - l + 1];
            int i = l, j = m + 1, k = 0;

            while (i <= m && j <= r)
                temp[k++] = (arr[i] < arr[j]) ? arr[i++] : arr[j++];

            while (i <= m) temp[k++] = arr[i++];
            while (j <= r) temp[k++] = arr[j++];

            for (i = 0; i < k; i++)
                arr[l + i] = temp[i];
        }

        public static void main(String[] args) {
            int[] arr = {38, 27, 43, 3, 9, 82, 10};

            mergeSort(arr, 0, arr.length - 1);

            for (int x : arr)
                System.out.print(x + " ");
        }
    }

