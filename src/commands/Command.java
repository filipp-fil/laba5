package commands;

import java.util.Scanner;

public interface Command {
    void execute(Scanner scanner, String[] args);
    String getDescription();
    String getName();
}