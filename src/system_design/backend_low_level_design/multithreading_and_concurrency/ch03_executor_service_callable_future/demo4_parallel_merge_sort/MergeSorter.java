package system_design.backend_low_level_design.multithreading_and_concurrency.ch03_executor_service_callable_future.demo4_parallel_merge_sort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class MergeSorter implements Callable<List<Integer>> {
    List<Integer> listToSort;
    ExecutorService es;

    MergeSorter(ExecutorService es,  List<Integer> listToSort){
        this.listToSort = listToSort;
        this.es = es;
    }

    @Override
    public List<Integer> call() throws Exception {
        // Logs which pool thread is handling which subarray
        IO.println(listToSort + " is processed by " + Thread.currentThread().getName());
        // Base case: a list of 0 or 1 element is already sorted
        if(listToSort.size() <= 1){
            return listToSort;
        }
        // Split listToSort into two halves
        List<Integer> firstHalf = new ArrayList<>();
        List<Integer> secondHalf = new ArrayList<>();
        for(int i = 0; i < listToSort.size(); i++){
            if(i < listToSort.size() / 2){
                firstHalf.add(listToSort.get(i));
            } else {
                secondHalf.add(listToSort.get(i));
            }
        }
        MergeSorter sorterForLeftHalf = new MergeSorter(es, firstHalf);
        MergeSorter sorterForRightHalf = new MergeSorter(es, secondHalf);

        // SEQUENTIAL (commented out): calling .call() directly runs on the SAME thread—no parallelism!
        // List<Integer> sortedFirstHalf = sorterForLeftHalf.call();
        // List<Integer> sortedSecondHalf = sorterForRightHalf.call();

        // PARALLEL: submit BOTH halves to the ExecutorService BEFORE calling .get() on either.
        // If you called .get() on the first half before submitting the second, it would run sequentially!
        Future<List<Integer>> promiseOfSortedFirstHalf = es.submit(sorterForLeftHalf);
        Future<List<Integer>> promiseOfSortedSecondHalf = es.submit(sorterForRightHalf);
        // Wait (block) until both child tasks finish and return their sorted halves
        List<Integer> sortedFirstHalf = promiseOfSortedFirstHalf.get();
        List<Integer> sortedSecondHalf = promiseOfSortedSecondHalf.get();
        return createSortedList(sortedFirstHalf, sortedSecondHalf);
    }

    private static List<Integer> createSortedList(List<Integer> sortedFirstHalf, List<Integer> sortedSecondHalf) {
        List<Integer> sortedList = new ArrayList<>();
        // Standard two-pointer merge of two sorted lists
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < sortedFirstHalf.size() && j < sortedSecondHalf.size()){
            if(sortedFirstHalf.get(i) <= sortedSecondHalf.get(j)){
                sortedList.add(sortedFirstHalf.get(i));
                i++;
                k++;
            } else {
                sortedList.add(sortedSecondHalf.get(j));
                j++;
                k++;
            }
        }
        while(i < sortedFirstHalf.size()){
            sortedList.add(sortedFirstHalf.get(i));
            i++;
            k++;
        }

        while(j < sortedSecondHalf.size()){
            sortedList.add(sortedSecondHalf.get(j));
            j++;
            k++;
        }
        return sortedList;
    }
}
