package model;

public class Subscription {
    // 멤버 변수
    private String serviceName;         // 서비스 이름
    private String category;            // 카테고리
    private int paymentDate;            // 1 ~ 31
    private String paymentMethod;       // 결제 방법
    private int price;                  // 가격

    // 생성자
    // 기본 생성자
    public Subscription() {}

    // 모든 변수가 매개변수에 포함된 생성자
    public Subscription(String serviceName, String category, int paymentDate, String paymentMethod, int price) {
        this.serviceName = serviceName;
        this.category = category;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.price = price;
    }

    // Setter
    public void setServiceName(String foodName) { this.serviceName = foodName; }
    public void setCategory(String foodDescription) { this.category = foodDescription; }
    public void setPaymentDate(int paymentDate) { this.paymentDate = paymentDate; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPrice(int price) { this.price = price; }

    // Getter
    public String getServiceName() { return serviceName; }
    public String getCategory() { return category; }
    public int getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public int getPrice() { return price; }

    // toString() 오버라이딩으로 원하는 출력 포맷 설정
    @Override
    public String toString() {
        // return "[" + menuName + "] : " + menuDescription + " | " + price + "원";
        return String.format("%-15s | %-10s | %-4d | %-9s | %d원", serviceName, category, paymentDate, paymentMethod, price);
    }
}