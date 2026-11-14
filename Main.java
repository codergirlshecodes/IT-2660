class Main {
  public static void main(String[] args) {
    // Use the instructions in Blackboard or instructions.md to complete Lab 6
    MyMap<String, Integer> creditHours = new MyHashMap<>();

    // Step 4: put() the required courses and credits
    creditHours.put("IT-1025", 3);
    creditHours.put("IT-1050", 3);
    creditHours.put("IT-1150", 3);
    creditHours.put("IT-2310", 3);
    creditHours.put("IT-2320", 4);
    creditHours.put("IT-2351", 4);
    creditHours.put("IT-2650", 4);
    creditHours.put("IT-2660", 4);
    creditHours.put("IT-2030", 4);

    // Step 5: Check for keys and display true or false
    System.out.println(creditHours.containsKey("IT-1025"));
    System.out.println(creditHours.containsKey("IT-2110"));

    // Step 6: Print all of the content (key and value) of the map
    System.out.println(creditHours);

    // Step 7: Remove IT-2030 and IT-1150
    creditHours.remove("IT-2030");
    creditHours.remove("IT-1150");

    // Step 8: Print all of the values (only value) in the map
    for (Integer value : creditHours.values()) {
      System.out.println(value);
    }
  }
}