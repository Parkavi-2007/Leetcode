class Solution {
    public int[] buildArray(int[] nums) {
        ArrayList<Integer> list=new ArrayList<>();
        for(int num:nums)
        {
            list.add(num);
        }
        ArrayList<Integer> list1=new ArrayList<>();
        for(int i=0;i<list.size();i++)
        {
            list1.add(i,list.get(list.get(i)));
        }
        int arr[]=new int[list1.size()];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=list1.get(i);
        }
        return arr;
    }
}