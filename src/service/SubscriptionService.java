package service;

import java.io.*;
import java.util.*;
import model.Subscription;

public class SubscriptionService implements ICRUD {
    // 멤버 변수
    Scanner sc = new Scanner(System.in);
    ArrayList<Subscription> list;

    // 생성자에서 객체 생성 (기본 생성자 사용)
    public SubscriptionService() {
        this.list = new ArrayList<Subscription>();
    }

    // 아이템 추가 메소드 ICRUD 인터페이스 메소드 오버라이딩
    @Override
    public void addService() {
        // 변수 선언
        String serviceName, category, paymentMethod;
        int price, paymentDate;

        System.out.println("\n*** Add a New Service ***");
        // 서비스 이름 입력
        System.out.print("Service name : ");
        serviceName = sc.nextLine();

        // isDuplicated() 메소드를 통해 입력받은 메뉴 이름의 중복 여부 판별
        if(isDuplicated(serviceName)) {
            System.out.println("This is an existing service.");
            return;
        }

        // 카테고리 입력
        System.out.print("Category : ");
        category = sc.nextLine();

        // 가격 입력
        System.out.print("Price : ");
        price = sc.nextInt();

        // 결제일 입력
        System.out.print("Payment date (1 ~ 30) : ");
        paymentDate = sc.nextInt();

        sc.nextLine(); // 입력 버퍼 제거

        // 결제 방법 입력 -> 사용자의 편의를 위해 숫자로 입력받은 후 자동으로 해당 내용을 문자열로 변환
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
                // 예외 처리
                System.out.println("[Warning] Wrong number. Please update your payment method.");
                paymentMethod = "Retype";
                break;
        }

        // 객체 생성
        Subscription newSubscription = new Subscription(serviceName, category, paymentDate, paymentMethod, price);

        // 새로운 객체를 list에 추가
        list.add(newSubscription);
        System.out.println("Service added.\n");
    }

    // 중복 검사를 위한 메소드
    public boolean isDuplicated(String foodName) {
        // list의 시작부터 끝까지 반복문을 통해 입력받은 menu 이름이 list에 저장된 메뉴 이름과 중복 시 true 반환
        for(Subscription food : this.list) {
            if(foodName.equals(food.getServiceName())) {
                return true;
            }
        }
        // 중복되지 않으면 false 반환
        return false;
    }

    @Override
    public void printService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("There is no service subscribed to yet.\n");
            return;
        }

        // 현재까지 list에 저장된 항목의 개수를 출력하고
        // 수정 및 삭제가 편리하도록 인덱스 번호와 미리 맞춰둔 형식대로 모든 내용 출력
        if(list.size() == 1) System.out.println("\nOnly " + list.size() + " service");
        else System.out.println("\nTotal " + list.size() + " services");
        System.out.println("------------------------------------------------------------");
        System.out.println("Service Name         Category    P_Date  P_Method     Price");
        System.out.println("------------------------------------------------------------");
        for(int i = 0; i < list.size(); i++)
            System.out.printf("%d. %s\n", i+1, list.get(i).toString());
        System.out.println();
    }

    @Override
    public void updateService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("There is no service subscribed to yet.\n");
            return;
        }

        System.out.println("\n*** Edit a Menu ***");
        printService(); // 편의를 위해 현재 list에 저장된 모든 정보 출력

        // 수정할 항목의 번호 입력받기
        int serviceIndex;
        while(true) {
            System.out.print("Service number to update (quit : 0) : ");
            serviceIndex = sc.nextInt();

            sc.nextLine(); // 입력 버퍼 제거

            // 오입력 방지
            if(serviceIndex == 0) return;
            else if(serviceIndex > 0 && serviceIndex <= list.size())
                break;
                // 예외 처리
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }
        // 선택된 인덱스의 정보 출력
        System.out.printf("%s\n", list.get(serviceIndex-1).toString());

        // 업데이트 할 내용 선택 및 해당 항목의 새로운 내용 입력 후 setter를 사용해 해당 인덱스 내용 덮어쓰기
        System.out.print("Which information would you like to change? (1.Service name  2.Category  3.Payment Date  4.Payment method  5.Price) : ");
        int whichUpdate = sc.nextInt();

        sc.nextLine(); // 입력 버퍼 제거

        if(whichUpdate == 1) {
            // 새로운 서비스 이름 입력받아 수정
            System.out.print("New service name : ");
            String updateServiceName = sc.nextLine();
            list.get(serviceIndex - 1).setServiceName(updateServiceName);
        } else if(whichUpdate == 2) {
            // 새로운 카테고리 입력받아 수정
            System.out.print("New category : ");
            String updateCategory = sc.nextLine();
            list.get(serviceIndex - 1).setCategory(updateCategory);
        } else if(whichUpdate == 3) {
            // 새로운 결제일 입력받아 수정
            System.out.print("New payment date : ");
            int updatePaymentDate = sc.nextInt();
            list.get(serviceIndex - 1).setPaymentDate(updatePaymentDate);
        } else if(whichUpdate == 4) {
            // 새로운 결제 방법 입력받아 수정
            StringBuilder updatePaymentMethod = new StringBuilder();
            System.out.print("Payment method (1. Kakao Pay  2. Naver Pay  3. Credit/Check Card  4. Apple/Google Payment) : ");
            int updatePay = sc.nextInt();
            sc.nextLine(); // 입력 버퍼 제거
            // 사용자의 실수를 방지하기 위해 직접 타이핑이 아닌 숫자를 입력받아 해당 숫자에 따른 정보를 list에 저장한다.
            switch (updatePay) {
                case 1:
                    updatePaymentMethod.append("Kakao");
                    break;
                case 2:
                    updatePaymentMethod.append("Naver");
                    break;
                case 3:
                    updatePaymentMethod.append("Card");
                    break;
                case 4:
                    updatePaymentMethod.append("AppStore");
                    break;
                default:
                    // 예외 처리
                    System.out.println("[Warning] Wrong number. Please update your payment method.");
                    updatePaymentMethod.append("Retype");
                    break;
            }
            list.get(serviceIndex - 1).setPaymentMethod(updatePaymentMethod.toString());
        } else if(whichUpdate == 5) {
            // 새로운 가격 입력받아 수정
            System.out.print("New price : ");
            int updatePrice = sc.nextInt();
            list.get(serviceIndex - 1).setPrice(updatePrice);
        }

        System.out.println("Service updated.\n");
    }

    @Override
    public void deleteService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("There is no service subscribed to yet.\n");
            return;
        }

        System.out.println("\n*** Delete a service ***");
        printService(); // 편의를 위해 현재 list에 저장된 모든 정보 출력

        // 삭제할 항목의 번호 (1 이상 리스트 사이즈 이하) 오입력 방지
        int serviceIndex;
        while(true) {
            // 삭제할 항목의 번호 입력
            System.out.print("Service number to delete (quit : 0) : ");
            serviceIndex = sc.nextInt();
            sc.nextLine();

            // 오입력 방지
            if(serviceIndex == 0) return;
            else if(serviceIndex > 0 && serviceIndex <= list.size()) {
                break;
            }
            // 예외처리
            else System.out.println("Wrong number. Enter a number between 1 and " + list.size() + ".");
        }

        // list 내용을 보여주고 삭제할 항목 번호를 입력받아 리스트에서 제거
        System.out.printf("%s\n", list.get(serviceIndex-1).toString());
        list.remove(serviceIndex - 1);
        System.out.println("Service deleted.\n");
    }

    public void sortService() {
        // 어떤 기준으로 정렬할지 입력
        System.out.print("By what criteria would you like to sort? (1.Service name  2.Category  3.Payment Date  4.Payment Method  5.Price) : ");
        int sortNum = sc.nextInt();
        sc.nextLine(); // 입력 버퍼 제거
        switch(sortNum) {
            case 1:
                // 서비스 이름을 기준으로 정렬
                list.sort(Comparator.comparing(Subscription::getServiceName));
                System.out.println("Sorted by service name!");
                break;
            case 2:
                // 카테고리를 기준으로 정렬
                list.sort(Comparator.comparing(Subscription::getCategory));
                System.out.println("Sorted by category!");
                break;
            case 3:
                // 결제일을 기준으로 정렬 -> comparing이 아닌 comparingInt를 사용
                list.sort(Comparator.comparingInt(Subscription::getPaymentDate));
                System.out.println("Sorted by payment date!");
                break;
            case 4:
                // 결제 방법을 기준으로 정렬
                list.sort(Comparator.comparing(Subscription::getPaymentMethod));
                System.out.println("Sorted by payment method!");
                break;
            case 5:
                // 가격을 기준으로 정렬 -> comparing이 아닌 comparingInt를 사용
                list.sort(Comparator.comparingInt(Subscription::getPrice));
                System.out.println("Sorted by price!");
                break;
            default:
                // 예외 처리
                System.out.println("Wrong number. Please input between 1 to 5.");
                break;
        }
        printService();
    }

    public void searchService() {
        // 리스트 확인
        if(list.isEmpty()) {
            System.out.println("There is no service subscribed to yet.\n");
            return;
        }

        System.out.println("\n*** Search service ***\n");
        // 검색할 정보 종류 입력받기
        System.out.print("What information would you like to search for? (1.Service name  2.Category  3.Payment Date  4.Payment method  5.Price) : ");
        int search = sc.nextInt();

        sc.nextLine(); // 입력 버퍼 제거

        if(search == 1) {
            // 서비스 이름을 기준으로 내용 검색
            System.out.print("Service name to search : ");
            String searchServiceName = sc.nextLine();
            System.out.println("---------------------------------------------------------");
            System.out.println("Service Name      Category    P_Date  P_Method     Price");
            System.out.println("---------------------------------------------------------");
            boolean isFound = false;

            // 리스트를 돌며 찾고자하는 서비스 이름이 범위 내에 있는지 확인
            for (Subscription subscription : list) {
                if (subscription.getServiceName().equals(searchServiceName)) {
                    System.out.println(subscription);
                    isFound = true; // 일치하면 true
                }
            }

            // 찾은 결과가 하나도 없는 경우
            if (!isFound) {
                System.out.println("No matching search results found.");
            }

            System.out.println();
        } else if(search == 2) {
            System.out.print("Category to search : ");
            String searchCategory = sc.nextLine();

            System.out.println("---------------------------------------------------------");
            System.out.println("Service Name      Category    P_Date  P_Method     Price");
            System.out.println("---------------------------------------------------------");

            boolean isFound = false;

            // 리스트를 돌며 범위 내에 있는지 확인
            for (Subscription subscription : list) {
                if (subscription.getCategory().equals(searchCategory)) {
                    System.out.println(subscription);
                    isFound = true; // 일치하면 true
                }
            }

            // 찾은 결과가 하나도 없는 경우
            if (!isFound) {
                System.out.println("No matching search results found.");
            }

            System.out.println();
        } else if(search == 3) {
            // 결제일 기간에 따른 검색
            System.out.print("Payment peroid to search (ex. 1 -> 1 ~ 9 / 10 -> 10 ~ 19...) : ");
            int searchPaymentDate = sc.nextInt();
            sc.nextLine();

            // 결제일 범위 설정 및 범위 출력
            int start = searchPaymentDate;
            int end;
            if (start == 1) {
                end = 9;
                System.out.println("Search for days 1 to 9\n");
            } else if(start == 10) {
                end = 19;
                System.out.println("Search for days 10 to 19\n");
            } else if(start == 20) {
                end = 29;
                System.out.println("Search for days 20 to 29\n");
            }
            else {
                end = 30;
                System.out.println("Search for day 30\n");
            }

            System.out.println("---------------------------------------------------------");
            System.out.println("Service Name      Category    P_Date  P_Method     Price");
            System.out.println("---------------------------------------------------------");

            boolean isFound = false;

            // 리스트를 돌며 범위 내에 있는지 확인
            for (Subscription subscription : list) {
                int pDate = subscription.getPaymentDate();

                // 결제일이 start와 end 사이인지 검사
                if (pDate >= start && pDate <= end) {
                    System.out.println(subscription);
                    isFound = true; // 일치하면 true
                }
            }

            // 찾은 결과가 하나도 없는 경우
            if (!isFound) {
                System.out.println("No matching search results found.");
            }

            System.out.println();
        } else if(search == 4) {
            System.out.print("Payment method (1.Kakao  2.Naver  3.Card  4.AppStore) : ");
            int searchPaymentMethod = sc.nextInt();

            sc.nextLine(); // 입력 버퍼 제거

            System.out.println("---------------------------------------------------------");
            System.out.println("Service Name      Category    P_Date  P_Method     Price");
            System.out.println("---------------------------------------------------------");

            boolean isFound = false;

            // 리스트를 돌며 찾고자하는 결제 방법이 범위 내에 있는지 확인
            for (Subscription subscription : list) {
                switch(searchPaymentMethod) {
                    case 1:
                        if (subscription.getPaymentMethod().equals("Kakao")) {
                            System.out.println(subscription);
                            isFound = true; // 일치하면 true
                        }
                        break;
                    case 2:
                        if (subscription.getPaymentMethod().equals("Naver")) {
                            System.out.println(subscription);
                            isFound = true; // 일치하면 true
                        }
                        break;
                    case 3:
                        if (subscription.getPaymentMethod().equals("Card")) {
                            System.out.println(subscription);
                            isFound = true; // 일치하면 true
                        }
                        break;
                    case 4:
                        if (subscription.getPaymentMethod().equals("AppStore")) {
                            System.out.println(subscription);
                            isFound = true; // 일치하면 true
                        }
                        break;
                }
            }

            // 찾은 결과가 하나도 없는 경우
            if (!isFound) {
                System.out.println("No matching search results found.");
            }

            System.out.println();
        } else if(search == 5) {
            // 가격 범위를 설정해 해당 범위 내의 항목들 출력
            System.out.print("Price arrange to search (ex. 0 -> 0 ~ 9,999원 / 1 -> 10,000 ~ 19,999원...) : ");
            int searchPrice = sc.nextInt();
            sc.nextLine();

            int start = searchPrice * 10000;
            int end = start + 9999;

            // 범위 출력
            System.out.println("Search for " + start + " ~ " + end + "원\n");

            System.out.println("---------------------------------------------------------");
            System.out.println("Service Name      Category    P_Date  P_Method     Price");
            System.out.println("---------------------------------------------------------");

            boolean isFound = false;

            // 리스트를 돌며 범위 내에 있는지 확인
            for (Subscription subscription : list) {
                int pPrice = subscription.getPrice();

                // 가격이 start와 end 사이인지 검사
                if (pPrice >= start && pPrice <= end) {
                    System.out.println(subscription);
                    isFound = true; // 일치하면 true
                }
            }

            // 찾은 결과가 하나도 없는 경우
            if (!isFound) {
                System.out.println("No matching search results found.");
            }

            System.out.println();
        }
    }

    // 데이터 저장 -> 파일 입력
    public void saveFile() {
        try {
            // Service.txt 라는 이름의 파일에 데이터를 쓰기 위해 PrintWriter 객체 생성
            PrintWriter pw = new PrintWriter("Service.txt");

            // 현재 list에 들어있는 Subscription 객체들을 하나씩 꺼내와 정보들을 쉼표로 구분해 한 줄로 저장
            for(Subscription sub : list) {
                StringBuilder data = new StringBuilder();
                data.append(sub.getServiceName()).append(",")
                        .append(sub.getCategory()).append(",")
                        .append(sub.getPaymentDate()).append(",")
                        .append(sub.getPaymentMethod()).append(",")
                        .append(sub.getPrice());

                // 한 줄의 문자열을 파일에 기록하고 다음 데이터를 위해 줄바꿈
                pw.println(data.toString());
            }

            System.out.println("\nData saving complete!\n");

            // 파일 쓰기가 끝났으면 반드시 닫아줘야 파일에 저장됨 -> 안하면 비어있는 파일.
            pw.close();
        } catch (IOException e) {
            // 파일을 생성하거나 쓰는 과정에서 권한 부족, 디스크 용량 부족 등의 에러가 발생하면 에러 메세지를 포함해 프로그램 중단
            throw new RuntimeException(e);
        }
    }

    // 데이터 로딩 -> 파일 출력
    public void loadFile() {
        // 기존 리스트에 남아있던 모든 데이터 삭제 -> 데이터 중복 방지
        list.clear();

        try {
            // Service.txt 파일을 읽어오기 위한 Scanner 객체 생성
            Scanner scf = new Scanner(new File("Service.txt"));

            // 파일에 읽어올 다음 줄이 남아있는 동안 계속 반복
            while(scf.hasNextLine()) {
                // 한 줄을 통째로 문자열로 받아와 쉼표를 기준으로 쪼개서 배열에 저장
                String line = scf.nextLine();
                String[] info = line.split(",");

                // 쪼개진 데이터를 알맞은 데이터 타입으로 변환하여 변수에 저장
                // if문을 사용해 쪼개진 데이터가 변수의 개수와 동일한지 확인
                if(info.length == 5) {
                    String name = info[0];
                    String category = info[1];
                    int date = Integer.parseInt(info[2]);
                    String method = info[3];
                    int price = Integer.parseInt(info[4]);

                    // 변환한 데이터를 새로운 Subscription 객체를 생성해 리스트에 추가
                    list.add(new Subscription(name, category, date, method, price));
                }
            }

            System.out.println("\nData loading complete!\n");

            scf.close(); // 다 사용한 scanner 닫기
        } catch (FileNotFoundException e) {
            // Service.txt 파일이 존재하지 않는 경우 에러 메세지를 포함해 프로그램 중단
            throw new RuntimeException(e);
        }
    }
}