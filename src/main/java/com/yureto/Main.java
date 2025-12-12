package com.yureto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();

        boolean running = true;

        while (running) {
            System.out.println("1. 学生を追加");
            System.out.println("2. 学生を削除");
            System.out.println("3. 点数を更新");
            System.out.println("4. 平均点を計算");
            System.out.println("5. 全学生の情報を表示");
            System.out.println("6. 終了");
            System.out.print("選択してください: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("学生の名前を入力してください: ");
                    String name = scanner.nextLine();
                    System.out.println(name + "の点数を入力してください: ");
                    int score = scanner.nextInt();
                    service.addStudent(name, score);
                    break;

                case 2:
                    System.out.println("削除する学生の名前を入力してください: ");
                    String nameToDelete = scanner.nextLine();
                    if (service.removeStudent(nameToDelete)) {
                        System.out.println(nameToDelete + "を削除しました。");
                    } else {
                        System.out.println("学生が見つかりません。");
                    }
                    break;

                case 3:
                    System.out.println("点数を更新する学生の名前を入力してください: ");
                    String nameToUpdate = scanner.nextLine();
                    System.out.println("新しい点数を入力してください: ");
                    int newScore = scanner.nextInt();
                    if (service.updateScore(nameToUpdate, newScore)) {
                        System.out.println(nameToUpdate + "の点数を更新しました。");
                    } else {
                        System.out.println("学生が見つかりません。");
                    }
                    break;

                case 4:
                    if (service.hasStudents()) {
                        double avg = service.calculateAverage();
                        System.out.println("平均点: " + avg + "点");
                    } else {
                        System.out.println("学生が登録されていません。");
                    }
                    break;

                case 5:
                    System.out.println("学生一覧:");
                    service.hasStudents();
                    break;

                case 6:
                    System.out.println("プログラムを終了します。");
                    running = false;
                    break;

                default:
                    System.out.println("1~6の番号を入力してください。");
                    break;
            }
        }

        scanner.close();
    }
}
