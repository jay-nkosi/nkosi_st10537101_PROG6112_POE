package medicare.hospital.patient.admission.system;

public class Ward {
    private final boolean[] wardBeds;
    private final int totalCapacity;

    public Ward(int capacity) {
        this.totalCapacity = capacity;
        this.wardBeds = new boolean[capacity + 1]; // 1-indexed bed management
    }

    public boolean allocateBed(int bedNumber) {
        if (isValidBed(bedNumber) && !wardBeds[bedNumber]) {
            wardBeds[bedNumber] = true;
            return true;
        }
        return false;
    }

    public boolean releaseBed(int bedNumber) {
        if (isValidBed(bedNumber) && wardBeds[bedNumber]) {
            wardBeds[bedNumber] = false;
            return true;
        }
        return false;
    }

    public boolean isBedOccupied(int bedNumber) {
        return isValidBed(bedNumber) && wardBeds[bedNumber];
    }

    public int getOccupiedCount() {
        int count = 0;
        for (int i = 1; i <= totalCapacity; i++) {
            if (wardBeds[i]) count++;
        }
        return count;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    private boolean isValidBed(int bedNumber) {
        return bedNumber >= 1 && bedNumber <= totalCapacity;
    }
}