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

        sc.nextLine();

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
            System.out.println("\nThe menu is empty. Add a menu first.");
            return;
        }

        // 수정 및 삭제가 편리하도록 인덱스 번호와 내용 함께 출력
        if(list.size() == 1) System.out.println("Only " + list.size() + " item");
        else System.out.println("Total " + list.size() + " items");
        for(int i = 0; i < list.size(); i++)
            System.out.printf("%d. %s\n", i+1, list.get(i).toString());
        System.out.println();
    }

    @Override
    public void updateMenu() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("The menu is empty, so there is nothing to update.");
            return;
        }

        System.out.println("Edit a Menu\n");

        System.out.println("==============================================================");
        printMenu();
        System.out.println("==============================================================");

        // 수정할 항목의 번호 (1 이상 리스트 사이즈 이하) 오입력 방지
        int menuIndex;
        while(true) {
            System.out.print("Menu number to update (quit : 0) : ");
            menuIndex = sc.nextInt();
            sc.nextLine(); // 입력 버퍼 제거

            if(menuIndex == 0) return;
            else if(menuIndex > 0 && menuIndex <= list.size())
                break;
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }

        // 수정하고자 하는 항목의 새로운 내용 입력
        System.out.printf("%s\n", list.get(menuIndex-1).toString());
        System.out.print("New menu name : ");
        String newFoodName = sc.nextLine();
        System.out.print("New menu description : ");
        String newDescription = sc.nextLine();

        // list 내용을 보여주고 수정할 번호 입력 후 setter를 사용해 해당 인덱스 내용 덮어쓰기
        list.get(menuIndex - 1).setMenuDescription(newDescription);
        System.out.println("Menu updated.");
    }

    @Override
    public void deleteMenu() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("The menu is empty, so there is nothing to delete.");
            return;
        }

        System.out.println("Delete a menu\n");

        System.out.println("==============================================================");
        printMenu();
        System.out.println("==============================================================");

        // 삭제할 항목의 번호 (1 이상 리스트 사이즈 이하) 오입력 방지
        int menuIndex;
        while(true) {
            System.out.print("Menu number to delete (quit : 0) : ");
            menuIndex = sc.nextInt();
            sc.nextLine();

            if(menuIndex == 0) return;
            else if(menuIndex > 0 && menuIndex <= list.size()) {
                break;
            }
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }

        // list 내용을 보여주고 삭제할 항목 번호를 입력받아 리스트에서 제거
        System.out.printf("%s\n", list.get(menuIndex-1).toString());
        list.remove(menuIndex - 1);
        System.out.println("Menu deleted.");
    }

    public void sortByName() {
        list.sort(Comparator.comparing(Menu::getMenuName));
        System.out.println("Sorted by name!\n");
        printMenu();
    }
}