package org.firstinspires.ftc.teamcode.Math;
import java.util.Map;
import java.util.TreeMap;
import org.firstinspires.ftc.teamcode.Utils.Constants;

public class Interpolation {
    private final String ALLIANCE;
    private final TreeMap<Double, Double> table = new TreeMap<>(Map.of(12.0,2400.0,14.0,2600.0));//add values later with Map.of()
    private final TreeMap<Double, Double> counterTable = new TreeMap<>();//add values later with Map.of()



    public void add(double input, double output){
        table.put(input,output);
    }

    public void addCounter(double input, double output){
        counterTable.put(input,output);
    }

    public double get(double input) //input should be distance from hive, returns output AKA target
    {
        if(table.containsKey(input)) return table.get(input);
        Map.Entry<Double,Double> lower = table.floorEntry(input);
        Map.Entry<Double,Double> upper = table.ceilingEntry(input);

        //goto minmax if out of range
        if(lower==null) return upper.getValue();
        if(upper == null) return lower.getValue();

        double ratio = (input-lower.getKey()) / (upper.getKey()- lower.getKey());
        return lower.getValue() + ratio * (upper.getValue() - lower.getValue());
    }

    public double getCounter(double input){
        if(counterTable.containsKey(input)) return table.get(input);
        Map.Entry<Double,Double> lower = counterTable.floorEntry(input);
        Map.Entry<Double,Double> upper = table.ceilingEntry(input);

        if(lower == null) return upper.getValue();
        if(upper == null) return lower.getValue();

        double ratio = (input-lower.getKey()) / (upper.getKey() - lower.getKey());
        return lower.getValue() + ratio * (upper.getValue() - lower.getValue());

    }

    public Interpolation(String ALLIANCE) {
        this.ALLIANCE = ALLIANCE;
    }

    public double getDistToHive(double x, double y) {
        if(ALLIANCE.equals("BLUE")) {
            if(y <= 72) {
                return Math.sqrt(Math.pow(Constants.BLUE_HIVE1[0] - x, 2) + Math.pow(Constants.BLUE_HIVE1[1] - y, 2));
            }
            else {
                return Math.sqrt(Math.pow(Constants.BLUE_HIVE2[0] - x, 2) + Math.pow(Constants.BLUE_HIVE2[1] - y, 2));
            }
        }
        else {
            if(y <= 72) {
                return Math.sqrt(Math.pow(Constants.RED_HIVE1[0] - x, 2) + Math.pow(Constants.RED_HIVE1[1] - y, 2));
            }
            else {
                return Math.sqrt(Math.pow(Constants.RED_HIVE2[0] - x, 2) + Math.pow(Constants.RED_HIVE2[1] - y, 2));
            }
        }
    }

    public double getTargetVelocity(double x, double y) {
        //return getDistToHive(x, y); //Find equation for velocity vs distance (to hive) using a data table and testing
        double dist = getDistToHive(x,y);
        return get(dist); // temporary until interpolation equation
    }

    public double getCounterTargetVelocity(double x, double y){
        return getCounter(getDistToHive(x,y));
    }
}