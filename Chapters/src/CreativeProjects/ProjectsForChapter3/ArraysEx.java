package CreativeProjects.ProjectsForChapter3;

public class ArraysEx {
    public static void main(String[] args) {

        int[][] array = new int[3][3];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = i + j;
            }
        }
//         int[] groceries = new int[3];
//        for (int i = 0; i < groceries.length; i++) {
//            groceries[i] = i + 1;
//        }
//
//        for (int i = 0; i < groceries.length; i++) {
//            System.out.println(groceries[i]);
//        }

        String[] foods = new String[3];
        String spinach = "Spinach";
        String pizza = "Pizza";
        String milk = "Milk";

        foods[0] = spinach;
        foods[1] = pizza;
        foods[2] = milk;

//        for (int i = 0; i < foods.length; i++) {
//            System.out.println(foods[i]);
//        }
        //System.out.println(foods[0] + "\n" + foods[1] + "\n" + foods[2]);

        String[][] twoFoods = new String[3][3];
        String[] pepperTypes = new String[3];
        String[] milkTypes = new String[3];
        String[] pizzaTypes = new String[3];

        pepperTypes[0] = "Red Pepper";
        pepperTypes[1] = "Green Pepper";
        pepperTypes[2] = "Yellow Pepper";

        milkTypes[0] = "Cow milk";
        milkTypes[1] = "Almond milk";
        milkTypes[2] = "Pepper milk";

        pizzaTypes[0] = "Quatroformagi Pizza";
        pizzaTypes[1] = "Salami Pizza";
        pizzaTypes[2] = "Cheese Pizza";

//        System.out.println();
//            for (int j = 0; j < pepperTypes.length; j++) {
//                System.out.print(pepperTypes[j] + ", ");
//            }
//
//        System.out.println();
//
//            for (int x = 0; x < milkTypes.length; x++) {
//                System.out.print(milkTypes[x] + ", ");
//            }
//
//            System.out.println();
//
//            for (int y = 0; y < pizzaTypes.length; y++) {
//                System.out.print(pizzaTypes[y] + ", ");
//            }
//
//        System.out.println();

            twoFoods[0][0] = pepperTypes[0];
            twoFoods[0][1] = pepperTypes[1];
            twoFoods[0][2] = pepperTypes[2];

            twoFoods[1][0] = milkTypes[0];
            twoFoods[1][1] = milkTypes[1];
            twoFoods[1][2] = milkTypes[2];

            twoFoods[2][0] = pizzaTypes[0];
            twoFoods[2][1] = pizzaTypes[1];
            twoFoods[2][2] = pizzaTypes[2];

//            for (int i = 0; i < twoFoods.length; i++) {
//                for (int j = 0; j < twoFoods[i].length; j++) {
//                    System.out.println(twoFoods[i][j]);
//                }
//            }

        int[][] boxes = new int[3][3];
        for (int i = 0; i < boxes.length; i++) {
            for (int j = 0; j < boxes[i].length; j++) {
                boxes[i][j] = i + j;
            }
        }
        for (int i = 0; i < boxes.length; i++) {
            for (int j = 0; j < boxes[i].length; j++) {
                System.out.print(boxes[i][j] + ", ");
            }
            System.out.println();
        }

        }

    }
