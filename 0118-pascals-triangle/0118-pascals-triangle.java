class Solution {
    public List<List<Integer>> generate(int numrows) {
        List<List<Integer>> res=new ArrayList<>();
        if(numrows==0){
            return res;
        }
        List<Integer> row1=new ArrayList<>();
        row1.add(1);
        res.add(row1);
        if(numrows==1){
            return res;
        }
        for(int i=1;i<numrows;i++)
        {
            List<Integer> prerow=res.get(i-1);
            List<Integer> row=new ArrayList<>();
            row.add(1);
            for(int j=0;j<i-1;j++)
            {
                row.add(prerow.get(j)+prerow.get(j+1));
            }
            row.add(1);
            res.add(row);
        }
        
return res;
    }
}