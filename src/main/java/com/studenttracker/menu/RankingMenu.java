package com.studenttracker.menu;

import com.studenttracker.model.PerformanceReport;
import com.studenttracker.service.PerformanceService;
import com.studenttracker.util.InputValidator;

import java.util.List;

/**
 * Console Menu for Student Academic Ranking.
 * Demonstrates:
 * 1. Comparable natural ranking
 * 2. Comparator custom ranking
 * 3. Stream API top-k performers
 */
public class RankingMenu {

    private final PerformanceService performanceService;

    public RankingMenu(PerformanceService performanceService) {
        this.performanceService = performanceService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n------------------------------------------");
            System.out.println("           STUDENT RANKING MENU           ");
            System.out.println("------------------------------------------");
            System.out.println(" 1. View Complete Class Leaderboard");
            System.out.println(" 2. View Top 10 Performers");
            System.out.println(" 3. View Top 5 Performers (Stream API Pipeline)");
            System.out.println(" 0. Back to Main Menu");
            System.out.println("------------------------------------------");

            int choice = InputValidator.readIntRange("Enter your choice", 0, 3);
            switch (choice) {
                case 1:
                    handleCompleteLeaderboard();
                    break;
                case 2:
                    handleTopPerformers(10);
                    break;
                case 3:
                    handleTopPerformers(5);
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    private void handleCompleteLeaderboard() {
        System.out.println("\n--- Complete Class Academic Leaderboard ---");
        try {
            List<PerformanceReport> reports = performanceService.generateAllReports();
            PerformanceMenu.displayReportsTable(reports);
        } catch (Exception e) {
            System.out.println("[Error] Failed to generate rankings: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }

    private void handleTopPerformers(int limit) {
        System.out.printf("\n--- Top %d Performers ---%n", limit);
        try {
            List<PerformanceReport> top = performanceService.getTopPerformers(limit);
            PerformanceMenu.displayReportsTable(top);
        } catch (Exception e) {
            System.out.println("[Error] Failed to get top performers: " + e.getMessage());
        }
        InputValidator.pressEnterToContinue();
    }
}
