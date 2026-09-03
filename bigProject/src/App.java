
import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        int money = 1000;
        int strength = 100;
        int resources = 100;
        System.out.println("WELCOME TO SPACE JOURNEY! THE GAME ABOUT SURVIVING IN SPACE!");
        Scanner key = new Scanner(System.in);
        System.out.println("\nChoose Your Character Names: ");
        //medic
        System.out.print("Medic: ");
        String tempName = key.nextLine();
        Person medic = new Person(tempName, 1);
        //tech
        System.out.print("Technician: ");
        tempName = key.nextLine();
        Person tech = new Person(tempName, 2);
        //explorer
        System.out.print("Explorer: ");
        tempName = key.nextLine();
        Person explorer = new Person(tempName, 3);
        //researcher
        System.out.print("Researcher: ");
        tempName = key.nextLine();
        Person researcher = new Person(tempName, 4);
        System.out.println("Press enter to start a new day, if a text prompt comes up answer accordingly");
        System.out.println("If a crew member has enough health they can perform a beneficial task");
        System.out.println(" --------- Your Journey Starts Now! ---------");
        int day = 1;
        int peopleAlive = 4;
        ArrayList<Event> items = new ArrayList<Event>();
        //events ------------------------
        Event[] list = new Event[30];
        list[0] = new Event(-10, 5, 0, "Your crew encounters a meteor shower");
        //health adjustment
        list[1] = new Event(0, 0, 0, "One person on your crew experiences Space-sickness");
        //health adjustment
        list[2] = new Event(0, 0, 0, "An alien warclan breaches your spaceship and wounds a crew-member");
        list[3] = new Event(0, 0, 100, "The government gives you 100 dollars for your journey");
        list[4] = new Event(-5, 0, 0, "The tech on your ship malfunctions");
        //kill member
        list[5] = new Event(0, 0, 0, "An alien warlord attacks your ship and demands a sacrifice for his royal feast");
        list[6] = new Event(-20, 0, 0, "One rocket booster on your ship breaks");
        list[7] = new Event(20, 0, 0, "Your crew works together to make your ship stonger");
        list[8] = new Event(0, 10, 200, "Your crew mines a comet for its resources and get some government money for their actions");
        list[9] = new Event(0, 0, 300, "Your crew discovers a new planet and thus gets government money for its discovery");
        list[10] = new Event(0, -20, 0, "The plants growing on your ship get a disease, and thus your crew disposes of it");
        //item
        list[11] = new Event("Your crew receives an emergency repair kit from the government", true, "Emergency Repair Kit - Increase Strength by 20");
        list[12] = new Event(-20, 0, 0, "Your ship's cooling system breaks");
        //item
        list[13] = new Event("Your crew discovers a first aid kit", true, "First Aid Kit - heal a crewmember");
        list[14] = new Event(0, 0, -200, "Government funding decreases because of a recession");
        //money multiplier
        list[15] = new Event(0, 0, 0, "The economy enters an expansion and thus your funding increases based on your current amount");
        //money multiplier
        list[16] = new Event(0, 0, 0, "The economy enters a recession and thus your funding decreases based on your current amount");
        list[17] = new Event(0, 0, -100, "One of your crew members forgets their wallet in space");
        list[18] = new Event(0, 0, 100, "Your crew starts a GoFundMe that raises $100");
        list[19] = new Event(0, 0, 0, "Nothing happens! Yaaay!");
        list[20] = new Event(0, -20, 0, "A space container stored on the outside of your ship breaks open due to an asteroid");
        list[21] = new Event(0, 20, 0, "It's harvest day! Your ship's crops yeild a good amount of food");
        list[22] = new Event(0, 100, 0, "Your resources are restocked by the government");
        //halve resources
        list[23] = new Event(0, 0, 0, "A space trade mogul steals half of your resources and runs away");
        //item
        list[24] = new Event("Your crew gains a set of emergency rations", true, "Emergency Rations - Increase Resources by 20");
        //item
        list[25] = new Event("Your crew gains an explorer robot", true, "Explorer Robot - increase resources by 10 and cash by 100");
        //spaceship reload
        list[26] = new Event(0, 0, 0, "Your spaceship is swapped out for a new one");
        //item (key)
        list[27] = new Event("Your crew gains a mysterious key", true, "Mysterious key - XVAE312OK_%678@!");
        //door
        list[28] = new Event(0, 0, 0, "Your crew encounters a mysterious door");
        list[29] = new Event(0, -20, 0, "It's harvest day! Your ship's crops fail and you lose some of your food");
        boolean tempCheck = false;
        //loop-----------------
        while ((peopleAlive != 0) && (strength > 0) && (resources > 0)) {
            System.out.println("Day: " + day + "-------------------------------------------------------------");
            System.out.println("\nBefore Stats:");
            System.out.println("Money: " + money + "   Strength: " + strength + "   Resources: " + resources);
            Event temp = list[(int) (Math.random() * 30)];
            if (temp.isItem == true && items.size() < 11) {
                items.add(temp);
            }
            System.out.println();
            System.out.println(temp.description);
            money = money + temp.mChange;
            strength = strength + temp.sChange;
            resources = resources + temp.rChange;
            //special events -----------
            //hurt guy
            if (temp == list[1]) {
                tempCheck = false;
                while (tempCheck == false) {
                    int random = (int) (Math.random() * peopleAlive);
                    if (random == 0) {
                        medic.health = medic.health - 5;
                        System.out.println(medic.name + " the medic lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 1) {
                        tech.health = tech.health - 5;
                        System.out.println(tech.name + " the technician lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 2) {
                        explorer.health = explorer.health - 5;
                        System.out.println(explorer.name + " the explorer lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 3) {
                        researcher.health = researcher.health - 5;
                        System.out.println(researcher.name + " the researcher lost 5 health");
                        tempCheck = true;
                    }
                }
            }
            //hurt guy
            if (temp == list[2]) {
                tempCheck = false;
                while (tempCheck == false) {
                    int random = (int) (Math.random() * peopleAlive);
                    if (random == 0) {
                        medic.health = medic.health - 5;
                        System.out.println(medic.name + " the medic lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 1) {
                        tech.health = tech.health - 5;
                        System.out.println(tech.name + " the technician lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 2) {
                        explorer.health = explorer.health - 5;
                        System.out.println(explorer.name + " the explorer lost 5 health");
                        tempCheck = true;
                    }
                    if (random == 3) {
                        researcher.health = researcher.health - 5;
                        System.out.println(researcher.name + " the researcher lost 5 health");
                        tempCheck = true;
                    }
                }
            }
            //kill guy
            if (temp == list[5]) {
                System.out.println("Select who you will sacrifice: ");
                int input;
                if (medic.isDead == false) {
                    System.out.println("   1 = " + medic.name + " the medic");
                }
                if (tech.isDead == false) {
                    System.out.println("   2 = " + tech.name + " the technician");
                }
                if (explorer.isDead == false) {
                    System.out.println("   3 = " + explorer.name + " the explorer");
                }
                if (researcher.isDead == false) {
                    System.out.println("   4 = " + researcher.name + " the researcher");
                }
                System.out.print("Type the number of the person you want to select: ");
                input = key.nextInt();
                if (input == 1) {
                    medic.isDead = true;
                    medic.health = 0;
                }
                if (input == 2) {
                    tech.isDead = true;
                    tech.health = 0;
                }
                if (input == 3) {
                    explorer.isDead = true;
                    explorer.health = 0;
                }
                if (input == 4) {
                    researcher.isDead = true;
                    researcher.health = 0;
                }
                System.out.println("The crew member was successfully offered as a sacrifice");
            }
            //multiplier pos
            if (temp == list[15]) {
                money = (int) (money * 1.5);
            }
            //multiplier neg
            if (temp == list[16]) {
                money = (int) (money * 0.5);
            }
            //halve resources
            if (temp == list[23]) {
                resources = (int) (resources * 0.5);
            }
            //ship restock and reheal
            if (temp == list[26]) {
                money = 1000;
                resources = 100;
                strength = 100;
                medic.health = 10;
                tech.health = 10;
                explorer.health = 10;
                researcher.health = 10;
            }
            //mysterious door
            if (temp == list[28]) {
                tempCheck = false;
                for (int i = 0; i < items.size(); i++) {
                    Event tempEvent = items.get(i);
                    if (tempEvent.description == "Your crew gains a mysterious key") {
                        items.remove(i);
                        tempCheck = true;
                    }
                }
                if (tempCheck == true) {
                    System.out.println("You used the key that you have to unlock the door.\nInside, there was a lot of space gold!");
                    money = money + 1000;
                } else {
                    System.out.println("Keep looking for a mysterious key");
                }
            }
            if (medic.health > 5 && medic.isDead == false) {
                if (tech.health != 10 && tech.isDead == false) {
                    tech.health = tech.health + 1;
                    System.out.println();
                    System.out.println(medic.name + " the Medic healed " + tech.name + " the technician");
                } else if (explorer.health != 10 && explorer.isDead == false) {
                    explorer.health = explorer.health + 1;
                    System.out.println();
                    System.out.println(medic.name + " the Medic healed " + explorer.name + " the technician");
                } else if (researcher.health != 10 && researcher.isDead == false) {
                    researcher.health = researcher.health + 1;
                    System.out.println();
                    System.out.println(medic.name + " the Medic healed " + researcher.name + " the technician");
                } 
            }
            if (tech.health > 5 && tech.isDead == false) {
                strength = strength + 5;
                System.out.println();
                System.out.println(tech.name + " the Technician improved your ship");
            }
            if (explorer.health > 5 && explorer.isDead == false) {
                resources = resources + 5;
                System.out.println();
                System.out.println(explorer.name + " the Explorer discovered some new resources");
            }
            if (researcher.health > 5 && researcher.isDead == false) {
                money = money + 20;
                System.out.println();
                System.out.println(researcher.name + " the Researcher researched something new and got government money for it");
            }
            System.out.println("\nAfter Stats:");
            System.out.println("Money: " + money + "   Strength: " + strength + "   Resources: " + resources);
            System.out.println("\nCrewmembers:");
            peopleAlive = 0;
            if (medic.health <= 0) {
                medic.isDead = true;
            }
            if (medic.isDead == false) {
                System.out.println(medic.name + " the medic, Health:  " + medic.health);
                peopleAlive++;
            }
            if (tech.health <= 0) {
                tech.isDead = true;
            }
            if (tech.isDead == false) {
                System.out.println(tech.name + " the technician, Health: " + tech.health);
                peopleAlive++;
            }
            if (explorer.health <= 0) {
                explorer.isDead = true;
            }
            if (explorer.isDead == false) {
                System.out.println(explorer.name + " the explorer, Health: " + explorer.health);
                peopleAlive++;
            }
            if (researcher.health <= 0) {
                researcher.isDead = true;
            }
            if (researcher.isDead == false) {
                System.out.println(researcher.name + " the researcher, Health: " + researcher.health);
                peopleAlive++;
            }
            System.out.println("\nItems Obtained:");
            if (items.size() == 0) {
                System.out.println("None");
            } else {
                for (int i = 0; i < items.size(); i++) {
                    System.out.println("   " + (i + 1) + "." + items.get(i).name);
                }
                if (items.size() > 10) {
                    System.out.println("   Ship Storage Full");
                }
                System.out.print("\nType the number of the item you would like to use (if you don't want to use an item, type 0): ");
                int itemSelect = key.nextInt();
                itemSelect = itemSelect - 1;
                if(itemSelect > -1){
                if (items.get(itemSelect).name == "Emergency Repair Kit - Increase Strength by 20") {
                    strength = strength + 20;
                    System.out.println("You used the Emergency Repair Kit");
                    items.remove(itemSelect);
                } else if (items.get(itemSelect).name == "First Aid Kit - heal a crewmember") {
                    System.out.println("Select who you will heal by 5 health: ");
                    int input;
                    if (medic.isDead == false) {
                        System.out.println("   1 = " + medic.name + " the medic");
                    }
                    if (tech.isDead == false) {
                        System.out.println("   2 = " + tech.name + " the technician");
                    }
                    if (explorer.isDead == false) {
                        System.out.println("   3 = " + explorer.name + " the explorer");
                    }
                    if (researcher.isDead == false) {
                        System.out.println("   4 = " + researcher.name + " the researcher");
                    }
                    System.out.print("Type the number of the person you want to select: ");
                    input = key.nextInt();
                    if (input == 1) {
                        medic.health += 5;
                        System.out.println(medic.name + " the Medic was healed by 5 health");
                    }
                    if (input == 2) {
                        tech.health += 5;
                        System.out.println(tech.name + " the Technician was healed by 5 health");
                    }
                    if (input == 3) {
                        explorer.health += 5;
                        System.out.println(explorer.name + " the Explorer was healed by 5 health");
                    }
                    if (input == 4) {
                        researcher.health += 5;
                        System.out.println(researcher.name + " the Researcher was healed by 5 health");
                    }
                    items.remove(itemSelect);
                } else if(items.get(itemSelect).name == "Emergency Rations - Increase Resources by 20"){
                    resources = resources + 20;
                    System.out.println("You used the Emergency Rations");
                    items.remove(itemSelect);
                } else if(items.get(itemSelect).name == "Explorer Robot - increase resources by 10 and cash by 100"){
                    resources = resources + 10;
                    money = money + 100;
                    System.out.println("You used the Explorer Robot");
                    items.remove(itemSelect);
                } else if (items.get(itemSelect).name == "Mysterious key - XVAE312OK_%678@!") {
                    System.out.println("You don't need to use this yet, its time will come");
                }
            }
                if(itemSelect == 98){
                    System.out.println("Game Made By Srikar B. Thanks For Playing!");
                }
            }
            System.out.println("Press enter to start the next day");
            String next = key.nextLine();
            day = day + 1;
        }
        System.out.println("Your Journey Failed at " + (day - 1) + " days");
    }
}

