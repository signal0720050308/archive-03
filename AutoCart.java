public final class AutoCart {
    private static final int RANGE = 48, QUEUE_LIMIT = 12, MAX_AGE = 100;
    private static final int TIMEOUT = 20;

    private static int steps(boolean straight) {
        return straight ? 40 : 160;
    }

    private static int[] trajectory() {
        return new int[]{RANGE, QUEUE_LIMIT, MAX_AGE, steps(true), steps(false), TIMEOUT};
    }

    private static final int[] RECORD = {228, 19, 163, 172, 103, 239, 191, 131, 243, 106, 242, 102, 251, 3, 205};

    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[A-Z]{5}")) {
            System.out.println("71 84 69 67 72   /   A-Z x 5");
            return;
        }
        int[] cycle = trajectory();
        int n = RECORD.length;
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int sample = RECORD[i];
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
            mask.setCharAt(0 + 3 * (i - 11), out.charAt(i));
        }
        System.out.println("IV / " + mask);
    }
}
