public abstract class AccommodationArea {
    protected String areaName;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // lights 1-3

    public AccommodationArea(String name) {
        this.areaName = name;
        this.occupants = 0;
        for (int i = 0; i < 3; i++) {
            lights[i] = false;
        }
    }

    public String getAreaName() {
        return areaName;
    }

    public int getOccupants() {
        return occupants;
    }

    public void addOccupants(int n) {
        if (n > 0) {
            occupants += n;
        }
    }

    public void removeOccupants(int n) {
        if (n > 0) {
            occupants -= n;
            if (occupants < 0) occupants = 0;
        }
    }

    public boolean switchLightOn(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = true;
            return true;
        }
        return false;
    }

    public boolean switchLightOff(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) {
            lights[lightNum - 1] = false;
            return true;
        }
        return false;
    }

    public String getLightsStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lights.length; i++) {
            sb.append("Light ").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF");
            if (i < lights.length - 1) sb.append(", ");
        }
        return sb.toString();
    }

    public String reportStatus() {
        return "Area: " + areaName + "\nOccupants: " + occupants + "\n" + getLightsStatus();
    }
}