package service;

import java.util.*;
import model.Menu;

public class MenuCRUD implements ICRUD {
    Scanner sc = new Scanner(System.in);
    ArrayList<Menu> list;

    // 생성자에서 객체 생성
    public MenuCRUD() {
        this.list = new ArrayList<Menu>();
    }

    // 아이템 추가 메소드 ICRUD 인터페이스 메소드 오버라이딩
    @Override
    public void addMenu() {
        String menuName, menuDescription;
        int price;

        System.out.println("Add a New Menu");
        System.out.print("Menu name : ");
        menuName = sc.nextLine();

        // isDuplicated() 메소드를 통해 입력받은 메뉴 이름의 중복 여부 판별
        if(isDuplicated(menuName)) {
            System.out.println("This is an existing menu.");
            return;
        }

        System.out.print("Menu description : ");
        menuDescription = sc.nextLine();

        System.out.print("Menu price : ");
        price = sc.nextInt();

        // 객체 생성
        Menu newMenu = new Menu(menuName, menuDescription, price);

        // list에 추가
        list.add(newMenu);
        System.out.println("Menu added.");
    }

    public boolean isDuplicated(String foodName) {
        // list의 시작부터 끝까지 반복문을 통해 입력받은 menu 이름이 list에 저장된 메뉴 이름과 중복 시 true 반환.
        for(Menu food : this.list) {
            if(foodName.equals(food.getMenuName())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void printMenu() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("The menu is empty. Add a menu first.");
            return;
        }

        // 수정 및 삭제가 편리하도록 인덱스 번호와 내용 함께 출력
        if(list.size() == 1) System.out.println("Only " + list.size() + " item");
        else System.out.println("Total " + list.size() + " items");
        for(int i = 0; i < list.size(); i++)
            System.out.printf("%d. %s\n", i+1, list.get(i).toString());
    }

}