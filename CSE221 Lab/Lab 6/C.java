import java.io.*;
import java.util.*;


public class C {
    public static void main(String args[]) throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());

        StringTokenizer st=new StringTokenizer(br.readLine());
        int x1=Integer.parseInt(st.nextToken());
        int y1=Integer.parseInt(st.nextToken());
        int x2=Integer.parseInt(st.nextToken());
        int y2=Integer.parseInt(st.nextToken());

        //x=row, y=col .  jodi x+2 korle 2 ta row pore chole jabe
        int moves[][]={{2,-1},{2,1},{1,2},{-1,2},{1,-2},{-1,-2},{-2,1},{-2,-1}};// row 2 komai/barai then ekta column komano barano. or row ekta komai barai then duita colum komano barano.

        boolean[][] vis= new boolean [n+1][n+1];

        int ans=-1;
        
        ArrayDeque<int[]> que= new ArrayDeque<>();

        que.add( new int[] {x1,y1,0});//[row x,col y,moves 0]
        vis[x1][y1]=true;

        while(!que.isEmpty()){
            int [] current_position=que.poll();
            int  curx=current_position[0];
            int cury=current_position[1];
            int jump=current_position[2];

            if (curx==x2 && cury== y2){
                ans=jump;
                break;
            }

            for (int []m:moves){
            int newx= curx+m[0];//new postion er new x,y,
            int newy=cury+m[1];
            
            

            if(newx>=1 && newx<=n && newy>=1 && newy<=n){

                if (!vis[newx][newy]){
                    vis[newx][newy]=true;
                    que.add(new int[] {newx,newy,jump+1});
                }
            }


        }

    }

   System.out.println(ans);

    }
    
}

