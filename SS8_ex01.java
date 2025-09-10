package SS8_ex01;

public class SS8_ex01 {
    public static void main(String[] args) {
        Animals[] animalList = new Animals[2];
        animalList[0] = new Dog("Buddy", 3, "Golden Retriever");
        animalList[1] = new Cat("Whiskers", 2, "Ghi");
        for (int i = 0; i < animalList.length; i++) {
            animalList[i].displayInfo();
            animalList[i].makeSound();
            System.out.println("--------------------------------------");
        }
    }
}
