class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<CarSpeed> carSpeedList = new ArrayList<>();
        for (int i = 0; i < speed.length; i++) {
            carSpeedList.add(new CarSpeed(position[i], speed[i], (double) (target - position[i]) / speed[i]));
        }
        carSpeedList.sort((el1, el2) -> el2.position() - el1.position());
        int fleets = 1;
        double prevTime = carSpeedList.getFirst().timeForDest();
        for (int i = 1; i < speed.length; i++) {
            double currentTime = carSpeedList.get(i).timeForDest();
            if (currentTime > prevTime) {
                fleets++;
                prevTime = currentTime;
            }
        }
        return fleets;
    }
}

record CarSpeed(int position, int speed, double timeForDest) {
}
