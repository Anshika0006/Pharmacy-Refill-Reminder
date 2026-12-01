package pharmacyrefill;

import java.util.ArrayList;

public class Patient {
    private String name;
    private ArrayList<Medicine> medicines;

    public Patient(String name) {
        this.name = name;
        medicines = new ArrayList<Medicine>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Medicine> getMedicines() {
        return medicines;
    }

    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
    }
}
