import java.util.Scanner;

import service.SubscriptionService;

class Main {
    public static void main(String[] args) {
        new Main().j071();
    }

    void j071() {
        int menu, quit = 0;
        Scanner sc = new Scanner(System.in);
        SubscriptionService manager = new SubscriptionService();
        while(true) {
            System.out.println("Menu> 1.Add 2.Edit 3.List 4.Delete 5.Sort By Name 6.Search 7.Save data 8.Load data 0.Exit");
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
                case 8: manager.loadFile(); break;
                default: quit = 1;
            }
            if(quit == 1) break;
        }
    }
}