import javax.sound.sampled.*;
import java.io.*;
import java.time.LocalTime;
import java.util.Scanner;
import java.time.LocalDate;
public class Main{
    private static final Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "C:\\Users\\treso\\IdeaProjects\\Alarm\\src\\store.txt";
    public static void main(String[] args){
        System.out.println("== Digital watch ==");
    while(true){
        System.out.println("==================================");
        System.out.println("Choose one of the following:");
        System.out.println("1.Show clock");
        System.out.println("2.Stopwatch");
        System.out.println("3.Countdown Timer");
        System.out.println("4.Alarm");
        System.out.println("5.Show history");
        System.out.println("6.Exit");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        switch (option){
            case 1: showClock();
            break;
            case 2: stopwatch();
            break;
            case 3: countdown();
            break;
            case 4: alarm();
            break;
            case 5: showHistory();
            break;
            case 6:{
                System.out.println("Goodbye");
                System.exit(0);
            }
            break;
            default: System.out.println("Enter a valid choice");
        }
    }
   }
    static void showClock() {
        System.out.println("== Clock ==");
        System.out.println("Press Enter to return to menu...");
        Thread clockThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.print("\rTime: " + LocalTime.now().withNano(0));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        clockThread.start();
        scanner.nextLine();
        clockThread.interrupt();
        System.out.println("\nReturning to menu...");
    }

    static void stopwatch() {
        System.out.println("== Stopwatch ==");
        System.out.println("Press Enter to start. Then press Enter again to stop.");
        System.out.println("Type 'exit' and Enter to quit to menu without starting.");

        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("exit")) {
            return;
        }

        long start = System.currentTimeMillis();
        System.out.println("Stopwatch started... (press Enter to stop)");

        while (true) {
            long now = System.currentTimeMillis();
            long diff = (now - start) / 1000;

            System.out.print("\rElapsed: " + diff + " seconds");

            try {
                if (System.in.available() > 0) {
                    scanner.nextLine();
                    break;
                }
                Thread.sleep(1000);
            } catch (Exception ignored) {}
        }
        long elapsed = (System.currentTimeMillis() - start) / 1000;
        System.out.println("\nStopped at: " + elapsed + " seconds");
        saveToFile("Stopwatch record: " + elapsed + " seconds");

        System.out.println("\nPress Enter to return to menu...");
        scanner.nextLine();
    }


    static void countdown() {
        System.out.print("Enter seconds: ");
        int seconds = scanner.nextInt();
        scanner.nextLine();

        for (int i = seconds; i >= 0; i--) {
            System.out.print("\rCountdown: " + i + " s ");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("\nSomething went wrong! 😂😂");
            }
        }

        playSound("C:\\Users\\treso\\IdeaProjects\\Alarm\\src\\y2mate--Alarm-sound-effect.wav");
        System.out.println("\n⏳ Time's up!");
        saveToFile("Countdown finished: " + seconds + " seconds");
    }
    static void alarm() {
        System.out.println("== Alarm ==");
        System.out.print("Set alarm time (HH:mm) = ");

        LocalTime alarmTime = null;
        try {
            String input = scanner.nextLine();
            alarmTime = LocalTime.parse(input); // HH:mm format
            System.out.println("Alarm set to " + alarmTime);
            saveToFile("Alarm set to " + alarmTime);
        } catch (Exception e) {
            System.out.println("Write the time in the given format (HH:mm)");
            return;
        }

        while (true) {
            LocalTime now = LocalTime.now().withSecond(0).withNano(0);

            if (now.equals(alarmTime)) {
                System.out.println("\n⏰ Time is up!");
                playSound("C:\\Users\\treso\\IdeaProjects\\Alarm\\src\\y2mate--Alarm-sound-effect.wav");
                break;
            }

            try {
                Thread.sleep(1000); // check every second
            } catch (InterruptedException e) {
                System.out.println("Something went wrong! 😂😂");
            }
        }

        System.out.println("\nPress Enter to return to menu...");
        scanner.nextLine();
    }
    static void showHistory(){
        System.out.println("\n ==== Saved History ===");
        try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while ((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.out.println("File was not found! 😂😂");
        }catch (IOException e){
            System.out.println("Something went wrong!");
        }
    }

    static void saveToFile(String record){
        try (FileWriter fw = new FileWriter(FILE_NAME, true)){
            fw.write(record + "\n");
        }catch (IOException e){
            System.out.println("Something went wrong! 😂😂");
        }
   }
   static void playSound(String filename){
        try{
            File file = new File(filename);
            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
            Thread.sleep(1000);
            clip.close();
        }catch(Exception e){
            System.out.println("Something went wrong! 😂😂");
        }
   }
}