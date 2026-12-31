//HashMap + Geometry
class CountSquares {
    //store freq of each point
    private Map<String,Integer> map;
    public CountSquares() {
        map=new HashMap<>();
    }
    
    public void add(int[] point) {
        String key=point[0]+","+point[1];
        map.put(key,map.getOrDefault(key,0)+1);
    }
    
    public int count(int[] point) {
        int x=point[0];
        int y=point[1];
        int total=0;

        for(String key:map.keySet()){
            String[] coord=key.split(",");

            int x2=Integer.parseInt(coord[0]);
            int y2=Integer.parseInt(coord[1]);

            //sqaure must have positive area
            if(x==x2 || y==y2){
                continue;
            }
            //check whether side length are equal
            if(Math.abs(x2-x)!=Math.abs(y2-y)){
                continue;
            }
            String p1=x+","+y2;
            String p2=x2+","+y;

            int count1=map.getOrDefault(p1,0);
            int count2=map.getOrDefault(p2,0);
            int diagonalCount=map.get(key);

            total+=count1*count2*diagonalCount;
        }
        return total;
    }
}
