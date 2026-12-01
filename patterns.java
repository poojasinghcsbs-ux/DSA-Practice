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
    void main(){
        int n= 4;
        for(int row=1;row<=5;row++){
            for(int col=1;col<=row-1;col++){
                System.out.print("  ");
            }
            for(int col=1;col<=2*n-2*row+1;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }