package org.firstinspires.ftc.teamcode.Math;

import java.util.Map;
import java.util.TreeMap;

public class Interpolation {
    private static final double RED_OPENING_X = 55;
    private static final double BLUE_OPENING_X = 89;
    private static final double NEAR_OPENING_Y = 56;
    private static final double FAR_OPENING_Y = 88;
    private static final double TURRET_FORWARD = -1;

    private final String ALLIANCE;
    private static final TreeMap<Double, Double> table = new TreeMap<>(Map.of(12.0,2400.0,
            14.0,2600.0));//add values later with Map.of()
    private final TreeMap<Double, Double> counterTable = new TreeMap<>();//add values later with Map.of()



    public Interpolation(String ALLIANCE) {
        this.ALLIANCE = ALLIANCE;

//        add(35, 2515);
//        add(41, 2350);
//        add(47, 2320);
//        add(53, 2345);
//        add(59, 2395);
//        add(65, 2460);
//        add(77, 2615);
    }

    public void add(double input, double output) {
        table.put(input, output);
    }

    public void addCounter(double input, double output) {
        counterTable.put(input, output);
    }

    public double get(double input) {
        return lookUp(table, input);
    }

    public double getCounter(double input) {
        return lookUp(counterTable, input);
    }

    private static double lookUp(TreeMap<Double, Double> points, double input) {
        Map.Entry<Double, Double> lower = points.floorEntry(input);
        Map.Entry<Double, Double> upper = points.ceilingEntry(input);

        if (lower == null) return upper.getValue();
        if (upper == null) return lower.getValue();
        if (lower.getKey().equals(upper.getKey())) return lower.getValue();

        double ratio = (input - lower.getKey()) / (upper.getKey() - lower.getKey());
        return lower.getValue() + ratio * (upper.getValue() - lower.getValue());
    }

    public double getDistToHive(double x, double y, double heading) {
        double turretX = x + TURRET_FORWARD * Math.cos(heading);
        double turretY = y + TURRET_FORWARD * Math.sin(heading);
        double openingX = ALLIANCE.equals("BLUE") ? BLUE_OPENING_X : RED_OPENING_X;
        double openingY = y <= 72 ? NEAR_OPENING_Y : FAR_OPENING_Y;
        return Math.hypot(openingX - turretX, openingY - turretY);
    }

    public double getTargetVelocity(double x, double y, double heading) {
        return get(getDistToHive(x, y, heading));
    }

    public double getCounterTargetVelocity(double x, double y, double heading) {
        return getCounter(getDistToHive(x, y, heading));
    }
}