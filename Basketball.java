public final class Basketball {
    private static final int DUNK_DURATION_TICKS = 18;
    private static final int DUNK_SLAM_TICK = 10;
    private static final int CROSSOVER_TICKS = 10;
    private static final int CROSSOVER_PROTECTION_TICKS = 28;
    private static final int CROSSOVER_COOLDOWN_TICKS = 36;

    private static int[] court() {
        return new int[]{DUNK_DURATION_TICKS, DUNK_SLAM_TICK, CROSSOVER_TICKS,
                CROSSOVER_PROTECTION_TICKS, CROSSOVER_COOLDOWN_TICKS};
    }

    private static final int[] RECORD = {55, 155, 3, 87, 39, 189, 44, 46, 106, 190, 121, 217, 41, 214};

    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[A-Z]{5}")) {
            System.out.println("71 84 69 67 72   /   A-Z x 5");
            return;
        }
        int[] cycle = court();
        int n = RECORD.length;
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int sample = RECORD[(3 * i + 1) % n];
            int shift = cycle[i % cycle.length] + (i + 1) * args[0].charAt(i % 5);
            int value = Math.floorMod(sample - shift, 256);
            out.append(value >= 33 && value <= 126 ? (char) value : '?');
        }
        if (!out.toString().matches("[A-Za-z0-9_-]+")) {
            System.out.println("NO SIGNAL");
            return;
        }
        System.out.println("https://youtu.be/" + out.substring(0, 11));
        StringBuilder mask = new StringBuilder("...........");
        for (int i = 11; i < n; i++) {
            mask.setCharAt(2 + 3 * (i - 11), out.charAt(i));
        }
        System.out.println("IV / " + mask);
    }
}
