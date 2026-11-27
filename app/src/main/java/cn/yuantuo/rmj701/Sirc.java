package cn.yuantuo.rmj701;

public final class Sirc {
    public static final int CARRIER = 40000;
    public static final int REPEATS = 3;
    public static final int PERIOD_US = 45000;
    private Sirc() {}

    /** Array alternates carrier on/off in microseconds, starts with on. */
    public static int[] encode(int address, int command) {
        if (address < 0 || address > 31 || command < 0 || command > 127)
            throw new IllegalArgumentException("Sony12 address/command out of range");
        int bits = (address << 7) | command;
        int[] out = new int[(2 + 12 * 2) * REPEATS];
        int i = 0;
        for (int frame = 0; frame < REPEATS; frame++) {
            out[i++] = 2400;
            out[i++] = 600;
            int duration = 3000;
            for (int bit = 0; bit < 12; bit++) {
                int mark = ((bits >>> bit) & 1) == 0 ? 600 : 1200;
                out[i++] = mark;
                duration += mark;
                int space = bit == 11 ? PERIOD_US - duration : 600;
                out[i++] = space;
                duration += space;
            }
        }
        return out;
    }
}
