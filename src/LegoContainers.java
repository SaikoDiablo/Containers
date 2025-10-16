public class LegoContainers {
    public class LegoContainersRandom {
    public static void main(String[] args) {
        //Generate a random odd number between 50 and 100 for total bricks
        int amountOfBricks = 50 + (int)(Math.random() * 51); // 50–100
        if (amountOfBricks % 2 == 0) {
            amountOfBricks += 1; // make it odd
        }
        System.out.println("Random total number of Lego bricks (odd): " + amountOfBricks);

        //Generate a random even number between 5 and 10 for container capacity
        int[] possibleCapacities = {6, 8, 10};
        int containerCapacity = possibleCapacities[(int)(Math.random() * possibleCapacities.length)];
        System.out.println("Random container capacity (even) between 5 and 10: " + containerCapacity);

        //Calculate full containers
        int fullContainers = amountOfBricks / containerCapacity;
        System.out.println("Number of FULL containers: " + fullContainers);

        //Calculate leftover bricks in the not full container
        int leftoverBricks = amountOfBricks % containerCapacity;
        System.out.println("Number of bricks in the not completely full container: " + leftoverBricks);

        //Calculate total containers 
        int totalContainers = fullContainers + (leftoverBricks > 0 ? 1 : 0);
        System.out.println("Total number of containers needed (full and not full): " + totalContainers);

        //Explanation
        System.out.println("We used integer division (/) to calculate full containers and modulo (%) to find leftover bricks.");
    }
}

}
