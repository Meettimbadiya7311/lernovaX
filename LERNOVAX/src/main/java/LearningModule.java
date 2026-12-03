class Learning {

    public static void showLearning(User user) {

        System.out.println("\n📚 LEARNING RESOURCES");
        System.out.println("----------------------");
        System.out.println("1. Videos");
        System.out.println("2. Notes");
        System.out.println("3. Mind Map");
        System.out.println("----------------------");


        int choice = InputValidator.getValidatedChoice( 1, 3);

        if (choice == 1) {
            showVideos(user);
        }
        else if (choice == 2) {
            showNotes(user);
        }
        else {
            showMindMap(user);
        }
    }

    // ================= VIDEOS =================
    private static void showVideos(User user) {

        System.out.println("\n📺 Video Content:");

        if (user.getLevel().equals("11")
                && user.getStream().equals("Science")
                && user.getExam().equals("JEE")) {


            System.out.println("▶ Maths: https://youtube.com/jee-maths");
            System.out.println("▶ Physics: https://youtube.com/jee-physics");
            System.out.println("▶ Chemistry: https://youtube.com/jee-chemistry");
        }

        else if (user.getLevel().equals("11")
                && user.getStream().equals("Science")
                && user.getExam().equals("NEET")) {

            System.out.println("▶ Physics: https://youtube.com/neet-physics");
            System.out.println("▶ Chemistry: https://youtube.com/neet-chemistry");
            System.out.println("▶ Biology: https://youtube.com/neet-biology");
        }

        else if (user.getLevel().equals("12")
                && user.getStream().equals("Science")) {

            System.out.println("▶ Physics: https://youtube.com/class12-physics");
            System.out.println("▶ Chemistry: https://youtube.com/class12-chemistry");
            System.out.println("▶ acMaths: https://youtube.com/class12-maths");
        }

        else {
            System.out.println("📌 Video content will be coming soon.");
        }
    }

    // ================= NOTES =================
    private static void showNotes(User user) {

        System.out.println("\n📄 Notes:");

        if (user.getStream().equals("Science")) {
            System.out.println("Notes: https://notes.com/science");
        }
        else if (user.getStream().equals("Commerce")) {
            System.out.println("Notes: https://notes.com/commerce");
        }
        else if (user.getStream().equals("Arts")) {
            System.out.println("Notes: https://notes.com/arts");
        }
        else {
            System.out.println("📌 Notes will be coming soon.");
        }
    }

    // ================= MIND MAP =================
    private static void showMindMap(User user) {

        System.out.println("\n🧠 Mind Maps:");

        if (user.getExam().equals("JEE")) {
            System.out.println("Mind Map: https://mindmap.com/jee");
        }
        else if (user.getExam().equals("NEET")) {
            System.out.println("Mind Map: https://mindmap.com/neet");
        }
        else {
            System.out.println("📌 Mind map will be coming soon.");
        }
    }
}

