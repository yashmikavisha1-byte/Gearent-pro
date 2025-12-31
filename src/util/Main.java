package util;

import entity.*;

public class Main {
    public static void main(String[] args) {

        Branch branch = new Branch(
                1,
                "BR-001",
                "Panadura Branch",
                "Panadura",
                "0771234567"
        );

        Category category = new Category(
                1,
                "Camera",
                "DSLR Cameras",
                1.5,
                1.2,
                500.0
        );

        Equipment eq1 = new Equipment(
                1,
                "Canon",
                "EOS 90D",
                2022,
                10000.0,
                20000.0,
                EquipmentStatus.AVAILABLE,
                category,
                branch
        );

        Customer customer = new Customer(
                1,
                "yashmi",
                "200012345678",
                "0712345678",
                "yashmi@gmail.com",
                "Colombo",
                MembershipType.GOLD
        );

        System.out.println("Project structure OK");
        System.out.println("Branch: " + branch.getName());
        System.out.println("Category: " + category.getName());
        System.out.println("Equipment: " + eq1.getBrand() + " " + eq1.getModel());
        System.out.println("Customer: " + customer.getName());
    }
}
