import java.util.Scanner;

public class SurviveDKU2 {

    static int academics = 5;
    static int energy = 5;
    static int happiness = 5;
    static int money = 10;
    static int health = 5;
    static int mood = 5;
    static int social = 5;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        morning(sc);
        sc.close();
    }

    // Morning
    public static void morning(Scanner sc) {
        showStats();
        System.out.println(" It's 8:15 AM. You wake up in your dorm at DKU.🌄");
        System.out.println("1. Go to cafeteria for some nice breakfast 🍞 ");
        System.out.println("2. Order delivery 🥡 ");
        System.out.println("3. Sleep for 5 more minutes 😴");
        System.out.println("4. Go to class and do some preview");
        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();
        if (choice.equals("1")) {
            cafeteriaEvent(sc);
        } else if (choice.equals("2")) {
            deliveryEvent(sc);
        } else if (choice.equals("3")) {
            energy += 1; academics -= 2; mood -= 1;
            oversleepEvent(sc);
        } else if (choice.equals("4")) {
            energy -= 1; academics -= 2;
            morningClass(sc);
        }else {
            morning(sc);
        }
    }

    // Cafeteria event
    public static void cafeteriaEvent(Scanner sc) {
        System.out.println("\n You went to the cafeteria.");
        System.out.println("While waiting in line, something happens...");
        if (Math.random() < 0.3) { // 40% possibility of meeting your professor
            System.out.println("You meet your professor in the queue and chat about your major!");
            academics += 2; mood += 2; social +=2;
        } else if (Math.random()<0.8){ // 40% possibility of meeting your classmate
            System.out.println("You meet your classmate for CS201 in the queue. You chatted with him and found out that he also stayed up late yesterday to write codes! ");
            mood +=2; social +=2;
        } else{ // 20% possibility of being late for class
            System.out.println("The line was super long, you are almost late for class.⏰");
            academics -= 1; mood -= 1;
        }
        money -= 1; energy += 2; 
        morningClass(sc);
    }

    // Food Delivery
    public static void deliveryEvent(Scanner sc) {
        System.out.println("\n You ordered delivery.");
        if (Math.random() < 0.95) { // 80%possibility of successfully getting your delivery 
            System.out.println("✅ Your food arrived safely!");
            energy += 2; money -= 2;
        } else {
            System.out.println("❌ Oh no! Someone stole your delivery!");
            money -= 3; mood -= 2;
        }
        morningClass(sc);
    }

    // Class
    public static void morningClass(Scanner sc) {
        showStats();
        System.out.println("\n You are in class. There's a surprise quiz!📖");
        System.out.println("1. Try your best (+Academics, -Energy)");
        System.out.println("2. Cheat (50% chance succeed)");
        System.out.println("3. Just scribble something on the quiz and ... sleep!(+Energy, -Academics)");
        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();
        if (choice.equals("1")) {
            academics += 2; energy -= 1;
        } else if (choice.equals("2")) {
            if (Math.random() < 0.5) {
                System.out.println("You got caught cheating! Big penalty!🚨");
                academics -= 3; mood -= 2;
            } else {
                System.out.println(" You cheated successfully... but guilt lingers.😭");
                academics += 1; mood -= 1;
            }
        } else if (choice.equals("3")) {
            energy += 2; academics -= 1;
        }
        noon(sc);
    }

    // Late for class
    public static void oversleepEvent(Scanner sc) {
        System.out.println("\n You overslept and missed class material.😴");
        academics -= 2; happiness -= 1;
        noon(sc);
    }

    // Noon
    public static void noon(Scanner sc) {
        showStats();
        System.out.println("\n Noon. What do you want to do?");
        System.out.println("1. Lunch with friends (+Happiness, -Money)");
        System.out.println("2. Study in library (+Academics, -Energy)");
        System.out.println("3. Explore campus (random event!)");
        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();
        if (choice.equals("1")) {
            happiness += 2; mood += 1; money -= 3;
        } else if (choice.equals("2")) {
            academics += 2; energy -= 1;
        } else if (choice.equals("3")) {
            campusExploreEvent(sc);
        }
        afternoon(sc);
    }

    // Explore
    public static void campusExploreEvent(Scanner sc) {
        double r = Math.random();
        if (r < 0.33) {
            System.out.println(" You meet a stray cat. It makes you happy!🐱");
            mood += 2; happiness += 1;
        } else if (r < 0.66) {
            System.out.println(" The cat bites you! You need to visit the clinic.🐱");
            health -= 2; money -= 5; mood -= 2;
        } else {
            System.out.println("🏞️ You discover a quiet spot and feel relaxed.");
            mood += 2; energy += 1;
        }
    }

    // Afternoon
    public static void afternoon(Scanner sc) {
        showStats();
        System.out.println("\n Afternoon free time. What do you want to do?");
        System.out.println("1. Sports (+Health, +Mood, -Energy)");
        System.out.println("2. Online shopping (-Money, +Mood)");
        System.out.println("3. Gaming with friends (+Happiness, -Academics)");
        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();
        if (choice.equals("1")) {
            health += 2; mood += 2; energy -= 1;
        } else if (choice.equals("2")) {
            money -= 5; mood += 2;
        } else if (choice.equals("3")) {
            happiness += 2; academics -= 1;
        }
        evening(sc);
    }

    // Night
    public static void evening(Scanner sc) {
        showStats();
        System.out.println("\n Evening time. What do you want to do?🌃");
        System.out.println("1. Study for tomorrow (+Academics, -Energy)");
        System.out.println("2. Watch a movie (+Happiness, -Energy)");
        System.out.println("3. Sleep early (+Energy, +Health)");
        System.out.print("Enter your choice: ");

        String choice = sc.nextLine();
        if (choice.equals("1")) {
            academics += 2; energy -= 1;
        } else if (choice.equals("2")) {
            happiness += 2; energy -= 1; money -= 2;
        } else if (choice.equals("3")) {
            energy += 2; health += 1;
        }
        endDay();
    }

    // End of the day
    public static void endDay() {
        showStats();
        System.out.println("\n✅ End of the day! Final evaluation:");
        if (academics <= 0) System.out.println("📉 You failed academically...");
        else if (energy <= 0) System.out.println("🥱 You collapsed from exhaustion...");
        else if (health <= 0) System.out.println("💀 You got too sick...");
        else if (money <= 0) System.out.println("💸 You are broke and can't survive at DKU...");
        else if (happiness <= 0 || mood <= 0) System.out.println("😔 You are too stressed to continue...");
        else System.out.println("🎉 You survived the day at DKU successfully!");
    }

    // Value
    public static void showStats() {
        System.out.println("\n[Stats] 🎓Academics=" + academics + " ⚡Energy=" + energy + " 😀Happiness=" + happiness +
                " 💰Money=" + money + " ❤️Health=" + health + " 😎Mood=" + mood + " 🧑‍🤝‍🧑Social=" +social);
    }
}
