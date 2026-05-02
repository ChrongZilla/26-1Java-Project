import java.util.Scanner;

import service.SubscriptionService;

class Main {
    public static void main(String[] args) {
        new Main().j071();
    }

    void j071() {
        int menu, quit = 0;
        Scanner sc = new Scanner(System.in);
        // 기본 생성자를 사용해 객체 생성
        SubscriptionService manager = new SubscriptionService();
        while(true) {
            System.out.println("Menu> 1.Add 2.List 3.Edit 4.Delete 5.Sort 6.Search 7.Save data 8.Load data 0.Exit");
            menu = sc.nextInt();
            switch(menu) {
                case 1: manager.addService(); break;
                case 2: manager.printService(); break;
                case 3: manager.updateService(); break;
                case 4: manager.deleteService(); break;
                case 5: manager.sortService(); break;
                case 6: manager.searchService(); break;
                case 7: manager.saveFile(); break;
                case 8: manager.loadFile(); break;
                default: quit = 1;
            }
            if(quit == 1) break;
        }
    }
}