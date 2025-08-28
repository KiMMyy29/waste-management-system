package service;
import model2.houseHold;
import java.util.List;

import exception.InvalidWasteException;

import java.util.ArrayList;

public class HouseholdService {
    private final List<houseHold> households = new ArrayList<>();
    private int nextId = 1;

    public houseHold register(String pAddress, String headName, String contactNumber) throws InvalidWasteException{
        houseHold h = new houseHold(nextId++, pAddress, headName, contactNumber);
        households.add(h);
        return h;
    }

    public houseHold findById(int id) {
        for (houseHold h : households) {
            if (h.getHouseID() == id) return h;
        }
        return null;
    }

    public List<houseHold> getAll() {
        return households;
    }
    public List<houseHold> getHouseHolds(){
        return households;
    }
}
