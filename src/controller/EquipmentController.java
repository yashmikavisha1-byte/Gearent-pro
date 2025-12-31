package controller;

import dao.EquipmentDAO;
import entity.Equipment;

import java.util.List;

public class EquipmentController {

    private final EquipmentDAO equipmentDAO = new EquipmentDAO();

    public List<Equipment> getAllEquipment() {
        return equipmentDAO.getAllEquipment();
    }

    public void addEquipment(Equipment equipment) {
        if (equipment == null) {
            return;
        }
        equipmentDAO.addEquipment(equipment);
    }

    public void updateEquipment(Equipment equipment) {
        if (equipment == null) {
            return;
        }
        equipmentDAO.updateEquipment(equipment);
    }

    public void deleteEquipment(int equipmentId) {
        equipmentDAO.deleteEquipment(equipmentId);
    }
}
