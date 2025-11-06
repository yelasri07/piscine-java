// package StarMass; 

import java.util.*;

public class Galaxy {
    private List<CelestialObject> celestialObjects;

    public Galaxy() {
        this.celestialObjects = new ArrayList<>();
    }

    public List<CelestialObject> getCelestialObjects() {
        return this.celestialObjects;
    }

    public void addCelestialObject(CelestialObject celestialObjects) {
        this.celestialObjects.add(celestialObjects);
    }

    public Map<String, Integer> computeMassRepartition() {
        Map<String, Integer> result = new HashMap<>();
        result.put("Star", 0);
        result.put("Planet", 0);
        result.put("Other", 0);

        for (CelestialObject c:this.celestialObjects) {
            String key = "Other";
            if (c instanceof Star) {
                key = "Star";
            } else if (c instanceof Planet) {
                key = "Planet";
            }   

            result.put(key, result.get(key) + c.getMass());
        }
        
        return result;
    }
}