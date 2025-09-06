class SortednRotated {
    public boolean isSortedRotated(int[] arr) {
        int n=arr.length;
        int incBreaks =0;
        int decBreaks =0;
        
        for(int i=0;i<n;i++){
            if(arr[i] > arr[(i+1)%n]) incBreaks++;
            if(arr[i] < arr[(i+1)%n]) decBreaks++;
        }
        if(incBreaks==1 && arr[0]>arr[n-1])return true;
        if(decBreaks==1 && arr[0]<arr[n-1])return true;
        return false;
    }
}