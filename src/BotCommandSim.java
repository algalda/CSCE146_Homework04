//Written by Robert Albetel
import java.io.*;
import java.util.Scanner;
public class BotCommandSim {
    public static void main(String[] args) {
        System.out.println("welcome to the bot command simulator!");
        System.out.println("Would you like to run a simulation? (y/n)");
        Scanner input = new Scanner(System.in);
        String response = input.nextLine();
        while (!response.equals("n")) {
                    System.out.println("Please select the board you would like to use: (1 or 2)");
        char[][] board;
        if (input.nextLine().equals("1")) {
            board = readBoardFile("board.txt");
        }
        else {
            board = readBoardFile("board2.txt");
        }
        System.out.println("please enter the filename of the command file:");
        String[] commands = readFile(input.nextLine());
        board[0][0] = 'O';
        MyQueue<String> commandQueue = new MyQueue<>(commands.length);
        for (String c: commands) {
            commandQueue.enqueue(c);
        }
        System.out.println("Moving robot:");
        applyCommands(commandQueue, board);
        System.out.println("Would you like to run another simulation? (y/n)");
        response = input.nextLine();
        }
        System.out.println("Thank you for using the bot command simulator. Goodbye!");
    }
    public static String[] readFile(String filename) {
        try {
        Scanner fileReader = new Scanner(new File(filename));
        int count = 0;
        while (fileReader.hasNextLine()) {
            count++;
            fileReader.nextLine();  // Move to the next line
        }
        String[] commands = new String[count];
        fileReader.close();
        Scanner fileReader2 = new Scanner(new File(filename));
        for (int i = 0; i < count; i++) {
            commands[i] = fileReader2.nextLine();
        }
        fileReader2.close();
        return commands;
    }
    catch (FileNotFoundException e) {
        System.out.println("file not found");
        return null;
    }
}
public static char[][] readBoardFile(String filename) {
    try {
        Scanner fileReader = new Scanner(new File(filename));
        String[] rows = new String[10];
        for(int i = 0; i < rows.length; i++) {
            rows[i] = fileReader.nextLine();
        }
        char[][] board = new char[10][10];
        for (int i = 0; i < rows.length; i++) {
            board[i] = rows[i].toCharArray();
        }
        fileReader.close();
        return board;
    }
    catch (FileNotFoundException e) {
        System.out.println("file not found");
        return null;
    }
}
public static void applyCommands(MyQueue<String> commandQueue, char[][] board) {
    int botRow = 0;
    int botCol = 0;
    while (!commandQueue.isEmpty()) {
        String command = commandQueue.dequeue();
        System.out.println(command);
        if (command == null) break;
        if (!command.equals("Move Right") && !command.equals("Move Left") &&
            !command.equals("Move Up") && !command.equals("Move Down")) {
            break;
        }

        // Compute destination first (do NOT modify botRow/botCol yet)
        int newRow = botRow;
        int newCol = botCol;
        switch (command) {
            case "Move Right": newCol = botCol + 1; break;
            case "Move Left":  newCol = botCol - 1; break;
            case "Move Up":    newRow = botRow - 1; break;
            case "Move Down":  newRow = botRow + 1; break;
            default: break;
        }

        // Check bounds BEFORE accessing board[newRow][newCol]
        if (newRow < 0 || newRow >= board.length || newCol < 0 || newCol >= board[0].length) {
            System.out.println("CRASH!");
            break;
        }

        // Check obstacle at destination
        if (board[newRow][newCol] == 'X') {
            System.out.println("CRASH!");
            break;
        }

        // Move bot
        board[botRow][botCol] = '_';
        board[newRow][newCol] = 'O';
        botRow = newRow;
        botCol = newCol;

        // Print board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }
}
}