public class water{
    	int[][] map = {
			{100, 99, 200, 200, 200, 200, 200, 200, 200, 200}, 
			{200, 98, 200, 200, 200, 200, 200, 200, 200, 200},
			{200, 97, 96, 200, 200, 200, 200, 200, 200, 200},
			{200, 200, 95, 200, 200, 200, 85, 84, 83, 200},
			{200, 200, 94, 93, 92, 200, 86, 200, 82, 200},
			{200, 150, 200, 200, 91, 200, 87, 200, 81, 200},
			{200, 200, 200, 200, 90, 89, 88, 200, 80, 200},
			{200, 150, 100, 200, 200, 200, 200, 200, 79, 200},
			{200, 200, 200, 200, 200, 200, 200, 200, 78, 77},
			{200, 98, 200, 200, 200, 200, 200, 200, 200, 76}		
	};

	public void main(String[] args) {
		System.out.print(canFlowOff(map,5,6));
	}
    public boolean canFlowOff(int[][] map, int row, int col){
		if(row==map.length-1||row==0||col==map[0].length-1||col==0){
			return true;
		}
		if(map[(row+1)][col]<map[row][col]){
			 if(canFlowOff(map,row+1,col)){
				return true;
			 }
		}
		if(map[(row-1)][col]<map[row][col]){
			 if(canFlowOff(map,row-1, col)){
				return true;
			 }
		}
		if(map[row][col+1]<map[row][col]){
			 if(canFlowOff(map,row, col+1)){
				return true;
			 }
		}
		if(map[row][col-1]<map[row][col]){
			 if(canFlowOff(map,row, col-1)){
				return true;
			 }
		}
		return false;

	}
}