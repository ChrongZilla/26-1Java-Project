package model;

public class Subscription {
    private String serviceName;         // 서비스 이름
    private String category;            // 카테고리
    private int price;                  // 가격
    private int paymentDate;            // 1 ~ 31
    private String paymentMethod;       // 결제 방법
    // 생성자
    public Subscription() {}

    public Subscription(String serviceName, String category, int price, int paymentDate, String paymentMethod) {
        this.serviceName = serviceName;
        this.category = category;
        this.price = price;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    // Setter
    public void setServiceName(String foodName) { this.serviceName = foodName; }
    public void setCategory(String foodDescription) { this.category = foodDescription; }
    public void setPrice(int price) { this.price = price; }
    public void setPaymentDate(int paymentDate) { this.paymentDate = paymentDate; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    // Getter
    public String getServiceName() { return serviceName; }
    public String getCategory() { return category; }
    public int getPrice() { return price; }
    public int getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }

    // toString() 오버라이딩으로 원하는 출력 포맷 설정
    @Override
    public String toString() {
        // return "[" + menuName + "] : " + menuDescription + " | " + price + "원";
        return String.format("%-20s | %-10s | %-8d원 | %-4d | %s", serviceName, category, price, paymentDate, paymentMethod);
    }
}