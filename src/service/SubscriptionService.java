package service;

import java.util.*;
import model.Subscription;

public class SubscriptionService implements ICRUD {
    Scanner sc = new Scanner(System.in);
    ArrayList<Subscription> list;

    // 생성자에서 객체 생성
    public SubscriptionService() {
        this.list = new ArrayList<Subscription>();
    }

    // 아이템 추가 메소드 ICRUD 인터페이스 메소드 오버라이딩
    @Override
    public void addService() {
        String serviceName, category, paymentMethod;
        int price, paymentDate;

        System.out.println("Add a New Service");
        System.out.print("Service name : ");
        serviceName = sc.nextLine();

        // isDuplicated() 메소드를 통해 입력받은 메뉴 이름의 중복 여부 판별
        if(isDuplicated(serviceName)) {
            System.out.println("This is an existing service.");
            return;
        }

        System.out.print("Category : ");
        category = sc.nextLine();

        System.out.print("Price : ");
        price = sc.nextInt();

        System.out.print("Payment date (1 ~ 31) : ");
        paymentDate = sc.nextInt();

        sc.nextLine();

        System.out.print("Payment method (1. Kakao Pay  2. Naver Pay  3. Credit/Check Card  4. Apple/Google Payment) : ");
        int pay = sc.nextInt();
        sc.nextLine(); // 입력 버퍼 제거
        switch (pay) {
            case 1:
                paymentMethod = "Kakao";
                break;
            case 2:
                paymentMethod = "Naver";
                break;
            case 3:
                paymentMethod = "Card";
                break;
            case 4:
                paymentMethod = "AppStore";
                break;
            default:
                System.out.println("[Warning] Wrong number. Please update your payment method.");
                paymentMethod = "Retype";
                break;
        }

        // 객체 생성
        Subscription newSubscription = new Subscription(serviceName, category, price, paymentDate, paymentMethod);

        // list에 추가
        list.add(newSubscription);
        System.out.println("Service added.");
    }

    public boolean isDuplicated(String foodName) {
        // list의 시작부터 끝까지 반복문을 통해 입력받은 menu 이름이 list에 저장된 메뉴 이름과 중복 시 true 반환.
        for(Subscription food : this.list) {
            if(foodName.equals(food.getServiceName())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void printService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("There is no service subscribed to yet.");
            return;
        }

        // 수정 및 삭제가 편리하도록 인덱스 번호와 내용 함께 출력
        if(list.size() == 1) System.out.println("Only " + list.size() + " service");
        else System.out.println("Total " + list.size() + " services");
        for(int i = 0; i < list.size(); i++)
            System.out.printf("%d. %s\n", i+1, list.get(i).toString());
        System.out.println();
    }

    @Override
    public void updateService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("\nThere is no service subscribed to yet.");
            return;
        }

        System.out.println("Edit a Menu\n");

        System.out.println("==============================================================");
        printService();
        System.out.println("==============================================================");

        // 수정할 항목의 번호 (1 이상 리스트 사이즈 이하) 오입력 방지
        int serviceIndex;
        while(true) {
            System.out.print("Service number to update (quit : 0) : ");
            serviceIndex = sc.nextInt();

            sc.nextLine(); // 입력 버퍼 제거

            if(serviceIndex == 0) return;
            else if(serviceIndex > 0 && serviceIndex <= list.size())
                break;
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }

        // 업데이트 할 내용 선택.


        // 수정하고자 하는 항목의 새로운 내용 입력
        System.out.printf("%s\n", list.get(serviceIndex-1).toString());
        System.out.print("New service name : ");
        String newFoodName = sc.nextLine();
        System.out.print("New menu description : ");
        String newDescription = sc.nextLine();

        // list 내용을 보여주고 수정할 번호 입력 후 setter를 사용해 해당 인덱스 내용 덮어쓰기
        list.get(serviceIndex - 1).setCategory(newDescription);
        System.out.println("Service updated.");
    }

    @Override
    public void deleteService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("\nThere is no service subscribed to yet.");
            return;
        }

        System.out.println("Delete a service\n");

        System.out.println("==============================================================");
        printService();
        System.out.println("==============================================================");

        // 삭제할 항목의 번호 (1 이상 리스트 사이즈 이하) 오입력 방지
        int serviceIndex;
        while(true) {
            System.out.print("Service number to delete (quit : 0) : ");
            serviceIndex = sc.nextInt();
            sc.nextLine();

            if(serviceIndex == 0) return;
            else if(serviceIndex > 0 && serviceIndex <= list.size()) {
                break;
            }
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }

        // list 내용을 보여주고 삭제할 항목 번호를 입력받아 리스트에서 제거
        System.out.printf("%s\n", list.get(serviceIndex-1).toString());
        list.remove(serviceIndex - 1);
        System.out.println("Service deleted.");
    }

    public void sortByName() {
        list.sort(Comparator.comparing(Subscription::getServiceName));
        System.out.println("Sorted by name!\n");
        printService();
    }
}