// Complete the smallestLevel method
public class Task2 {

    //===================================TASK#2===================================
    // This method takes only 3 parameters
    // 1st one is root
    // 2nd one is an array where arr.length==depthOfTree
    // It means if the depth of the tree is 3 then the length of array is 3
    // 3rd one is there to help you count the levels
    // Updating the levelArray should be the main goal of this method
    // At times you may need to typeCast root.elem to Integer
    // This method doesn't return anything
    public static void smallestLevel( BTNode root, Integer[] levelArray, int lvl ){
        if (root==null ||lvl>=levelArray.length ){

            return;
        }
     
        Integer curr=(Integer) root.elem;

        if (levelArray[lvl]==null ||curr<levelArray[lvl]){
                levelArray[lvl]=curr;
            

        }
        smallestLevel(root.left,levelArray,lvl + 1);
        smallestLevel(root.right,levelArray,lvl + 1);


    }
    //============================================================================

}
// ### Recursive Call Sequence:

// 1. **Initial Call**: `smallestLevel(4, array, 0)`
//     - Processes node 4 (Level 0)
//     - Updates array[0] = 4
//     - Calls left: `smallestLevel(9, array, 1)`
// 2. **Call 1**: `smallestLevel(9, array, 1)`
//     - Processes node 9 (Level 1)
//     - Updates array[1] = 9
//     - Calls left: `smallestLevel(3, array, 2)`
// 3. **Call 2**: `smallestLevel(3, array, 2)`
//     - Processes node 3 (Level 2)
//     - Updates array[2] = 3
//     - Calls left: `smallestLevel(null, array, 3)` → **Returns immediately**
//     - Calls right: `smallestLevel(null, array, 3)` → **Returns immediately**
//     //     - **Returns to Call 2**

//     - **Returns to Call 1**
// 4. **Back in Call 1**: `smallestLevel(9, array, 1)`
//     - Now calls right: `smallestLevel(-5, array, 2)`
// 5. **Call 3**: `smallestLevel(-5, array, 2)`
//     - Processes node -5 (Level 2)
//     - Updates array[2] = -5 (since -5 < 3)
//     - Calls left: `smallestLevel(null, array, 3)` → **Returns immediately**
//     - Calls right: `smallestLevel(null, array, 3)` → **Returns immediately**
//     - **Returns to Call 1**
// 6. **Back in Call 1**: `smallestLevel(9, array, 1)`
//     - Has completed both left and right calls
//     - **Returns to Initial Call**
// 7. **Back in Initial Call**: `smallestLevel(4, array, 0)`
//     - Now calls right: `smallestLevel(2, array, 1)`
// 8. **Call 4**: `smallestLevel(2, array, 1)`
//     - Processes node 2 (Level 1)
//     - Updates array[1] = 2 (since 2 < 9)
//     - Calls left: `smallestLevel(null, array, 2)` → **Returns immediately**
//     - Calls right: `smallestLevel(7, array, 2)`
// 9. **Call 5**: `smallestLevel(7, array, 2)`
//     - Processes node 7 (Level 2)
//     - Doesn't update array[2] (since -5 < 7)
//     - Calls left: `smallestLevel(null, array, 3)` → **Returns immediately**
//     - Calls right: `smallestLevel(null, array, 3)` → **Returns immediately**
//     - **Returns to Call 4**
// 10. **Back in Call 4**: `smallestLevel(2, array, 1)`
//     - Has completed both left and right calls
//     - **Returns to Initial Call**
// 11. **Back in Initial Call**: `smallestLevel(4, array, 0)`
//     - Has completed both left and right calls
//     - **Final return**

// ### Key Return Points:

// 1. **Base Case Returns**: Whenever `root == null` (7 times in this example)
// 2. **Completion Returns**: After both left and right recursive calls complete (5 times)

// ### Recursion Tree Visualization:

// ```
// smallestLevel(4,0)
// ├── smallestLevel(9,1)
// │   ├── smallestLevel(3,2)
// │   │   ├── smallestLevel(null,3) → return
// │   │   └── smallestLevel(null,3) → return
// │   └── smallestLevel(-5,2)
// │       ├── smallestLevel(null,3) → return
// │       └── smallestLevel(null,3) → return
// └── smallestLevel(2,1)
//     ├── smallestLevel(null,2) → return
//     └── smallestLevel(7,2)
//         ├── smallestLevel(null,3) → return
//         └── smallestLevel(null,3) → return

// ```

// ### Final Level Array:

// - Level 0: 4
// - Level 1: 2 (updated from 9)
// - Level 2: -5 (updated from 3)

// The recursion works by:

// 1. Going as deep as possible down left branches first
// 2. Returning back up when hitting null nodes
// 3. Processing right branches on the way back up
// 4. Updating level minimums whenever it finds smaller values
// 5. Completing when all branches are explored

// Each "return" either:

// - Comes from the base case (null node), or
// - Comes after both left and right recursive calls complete