// solid square pattern
// void main(){
//     int n = 8;
//     for( int row = 1; row <= n; row++){
//         for(int col = 1; col <= n; col++){
//             System.out.print("* ");
//         }
//         System.out.println();
//     }
// }


// solid rectangular pattern
// void main(){
//     int n  = 3;
//     for(int row = 1; row <= n; row++){
//         for(int col = 1; col <= 5; col++){
//             System.out.print("* ");
//         }
//         System.out.println();
//     }
// }

// triangle star pattern
// void main(){
//     int n= 5;
//     for(int row = 1; row <= n; row++){
//         for(int col = 1; col <= row; col++){
//             System.out.print("* ");
//         }
//           System.out.println();
//     } 
// }

// rombus pattern printing
// void main(){
//     int n = 5;
//     for(int row = 1; row <= n; row++){
//        for(int col = 1; col <= n-row; col++){
//         System.out.print("  ");
//        }
//        for(int col = 1; col <= n; col++){
//         System.out.print("* ");
//        }
//        System.out.println();
//     }
// }



// printing alphabets in bottom to down 
// formula lagega n-r+1 for each row me 
    //  void main(){
    //     int n=5;
    //     for(int row = 1;row<=n;row++){
    //         for(int col=1;col<= n-row+1;col++){
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    //  }


    // triangle star pattern
    // void main(){
    //     int n=5;
    //     for(int row=1;row<=5;row++){
    //         for(int col=1;col<=n-row;col++){
    //             System.out.print("  ");
    //         }
    //         for(int col=1;col<=2*row-1;col++){
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    // } 

    // trainagle opposite pattern
    // void main(){
    //     int n= 4;
    //     for(int row=1;row<=5;row++){
    //         for(int col=1;col<=row-1;col++){
    //             System.out.print("  ");
    //         }
    //         for(int col=1;col<=2*n-2*row+1;col++){
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
   

    
    // hallow sqaure pattern
    // void main(){
    //     int n=4;
    //     for(int row=1;row<=n;row++){
    //         // for each row -> 6columns
    //         for(int col=1;col<=6;col++){
    //             if(row==1|| row==n){
    //                 System.out.print("* ");
    //             }
    //             else{
    //                 // middle rows
    //                 if(col==1||col==6){
    //                     System.out.print("* ");
    //                 }
    //                 else{
    //                     // middle columns
    //                     System.out.print("  ");
    //                 }
    //             }
    //         }
    //         // move to next row
    //         System.out.println();
    //     }
    // }
    

    // void main(){
    //    int n = 10; 
    //    for(int row = 1; row <= n; row++){
    //     // for each row -> variable columns
    //    if(row==1 || row == 2 || row == n){
    //     for (int col=1;col <= row; col++){
    //         System.out.print("* ");
    //     }
    //    } 
    //    else{
    //     // middle rows
    //     // 1*
    //     System.out.print("* ");
    //     // (row-2)spaces
    //     for(int col=1;col<=(row-2);col++){
    //         System.out.print("  ");
    //     }

    //     System.out.print("* ");
    //    }
    // //    move to next line
    // System.out.println(" ");
    //    }

    // }
    
