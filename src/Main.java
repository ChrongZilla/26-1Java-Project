import java.util.Scanner;

import service.SubscriptionService;

class Main {
    public static void main(String[] args) {
        new Main().j071();
    }

    void displayHelp() {
        System.out.println("Usasge of commands");
        System.out.println("1. Add a new item ( add )\n" +
                "2. Delete an existing item ( del )\n" +
                "3. Update an item ( edit )\n" +
                "4. List all items ( ls )\n" +
                "5. sort the list by name ( ls name )\n" +
                "6. sort the list by name descending ( ls name desc )\n" +
                "7. sort the list by date ( ls date )\n" +
                "8. sort the list by date descending ( ls date desc )\n" +
                "9. show commands guidelines ( ? )\n" +
                "10. quit program ( exit )");
    }

    void j071() {
        int menu, quit = 0;
        Scanner sc = new Scanner(System.in);
        // 객체 생성 및 초기화
        SubscriptionService manager = new SubscriptionService();
        // boolean quit = false;
        /*
        do {
            System.out.print("> ");
            // 한 줄을 통째로 입력받아 첫 번째 명령어만 추출해서 사용
            String line = sc.nextLine();
            String choice = line.split(" ")[0];

            // choice에 젖아된 명령어에 따라 TodoCRUD의 기능 호출
            switch (choice) {
                case "add":
                    manager.addMenu();
                    break;

                case "del":
                    manager.deleteMenu();
                    break;

                case "edit":
                    manager.updateMenu();
                    break;


                case "ls":
                    // ls의 경우 뒤에 name, date, desc 명령어가 들어갈 수 있음 => 한 줄을 통째로 입력받은 line에서 해당 명령어가 들어가면 그에 따른 기능 호출해 정리하고 출력
                    if (line.contains("name"))
                        manager.sortByName();
                    if(line.contains("date"))
                        manager.sortByDate();
                    if(line.contains("desc"))
                        manager.reverseList();
                    manager.printItem();
                    break;


                case "?":
                    displayHelp();
                    break;

                case "exit":
                    quit = true;
                    break;

                default:
                    System.out.println("? for help.");
                    break;
            }
        } while (!quit);
        */
        while(true) {
            System.out.println("Menu> 1 Add 2 Edit 3 List 4 Delete 5 Sort By Name 6 Search 7 Save 0 Exit");
            menu = sc.nextInt();
            // sc.nextLine();
            switch(menu) {
                case 1: manager.addService(); break;
                case 2: manager.updateService(); break;
                case 3: manager.printService(); break;
                case 4: manager.deleteService(); break;
                case 5: manager.sortByName(); break;
                case 6: manager.searchService(); break;
                case 7: manager.saveFile(); break;
                default: quit = 1;
            }
            if(quit == 1) break;

        }

    }
}