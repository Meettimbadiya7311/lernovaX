        class User {
    private String username;
    private String password;
    private String level;        // 11, 12, University
    private String stream;       // Science, Commerce, Arts
    private String exam;         // JEE, NEET, Boards
    private String institute;
    private String city;
    private int xp;

    public User() {
        xp = 0;
    }

    // Setters
    public void setUsername(String u) { username = u; }
    public void setPassword(String p) { password = p; }
    public void setLevel(String l) { level = l; }
    public void setStream(String s) { stream = s; }
    public void setExam(String e) { exam = e; }
    public void setInstitute(String i) { institute = i; }
    public void setCity(String c) { city = c; }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getLevel() { return level; }
    public String getStream() { return stream; }
    public String getExam() { return exam; }
    public String getInstitute() { return institute; }
    public String getCity() { return city; }
    public int getXp() { return xp; }

    public void addXp(int value) {
        xp += value;
    }
}
