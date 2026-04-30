package model;

public class Menu {
    private String menuName;
    private String menuDescription;
    private int price;

    // 생성자
    public Menu() {}

    public Menu(String menuName, String menuDescription, int price) {
        this.menuName = menuName;
        this.menuDescription = menuDescription;
        this.price = price;
    }

    // Setter
    public void setMenuName(String foodName) { this.menuName = foodName; }
    public void setMenuDescription(String foodDescription) { this.menuDescription = foodDescription; }
    public void setPrice(int price) { this.price = price; }

    // Getter
    public String getMenuName() { return menuName; }
    public String getMenuDescription() { return menuDescription; }
    public int getPrice() { return price; }

    // toString() 오버라이딩으로 원하는 출력 포맷 설정
    @Override
    public String toString() {
        // return "[" + menuName + "] : " + menuDescription + " | " + price + "원";
        return String.format("%-10s | %-35s | %d원", menuName, menuDescription, price);
    }
}