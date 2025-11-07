// package StarMass;

import java.lang.*;
import java.util.*;

public class CelestialObject {
    protected double x, y, z;
    protected String name;
    private int mass;
    public static final double KM_IN_ONE_AU = 150000000;

    public CelestialObject() {
        this.name = "Soleil";
    }

    public CelestialObject(String name, double x, double y, double z, int mass) {
        System.out.println("=>>>>");
        System.out.println("hello");
        this.x = x;
        this.y = y;
        // this.z = z;
        // this.mass = mass;
        // this.name = name;
    }

    public double getX() {
        return this.x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return this.y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getZ() {
        return this.z;
    }

    public void setZ(double z) {
        this.z = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMass() {
        return this.mass;
    }

    public void setMass(int mass) {
        this.mass = mass;
    }

    public static double getDistanceBetween(CelestialObject c1, CelestialObject c2) {
        return Math.sqrt(Math.pow((c2.x - c1.x), 2) + Math.pow((c2.y - c1.y), 2) + Math.pow((c2.z - c1.z), 2));
    }

    public static double getDistanceBetweenInKm(CelestialObject c1, CelestialObject c2) {
        return getDistanceBetween(c1, c2) * KM_IN_ONE_AU;
    }

    @Override
    public String toString() {
        return String.format("%s is positioned at (%.3f, %.3f, %.3f)", this.name, this.x, this.y, this.z);
    }

    @Override
    public boolean equals(Object obj) {
        CelestialObject convObj = CelestialObject.class.cast(obj);

        return convObj!= null && this.hashCode() == convObj.hashCode();
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.x, this.y, this.z);
    }
}