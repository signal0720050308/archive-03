public final class Verity {
    private static final double FLIP_TICKS = 32.4;
    private static final long REWARD_LOOK_NANOS = 94_650_000_000L;
    private static final long PHRASE_DURATION_MS = 6_000L;
    private static final int SECRET_CLICKS = 67;

    private static int[] memory() {
        return new int[]{(int) Math.round(FLIP_TICKS * 10),
                (int) (REWARD_LOOK_NANOS / 1_000_000L),
                (int) PHRASE_DURATION_MS, SECRET_CLICKS};
    }

    private static final int[] RECORD = {216, 149, 24, 136, 173, 206, 14, 181, 39, 212, 37, 182, 168, 198, 204};

    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[A-Z]{5}")) {
            System.out.println("71 84 69 67 72   /   A-Z x 5");
            return;
        }
        int[] cycle = memory();
        int n = RECORD.length;
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int sample = RECORD[n - 1 - i];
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
            mask.setCharAt(1 + 3 * (i - 11), out.charAt(i));
        }
        System.out.println("IV / " + mask);
    }
}
