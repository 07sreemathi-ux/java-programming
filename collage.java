class collage {
    String name;
    static void displayCollage(){
        System.out.println("NGP Collage");
    }
    void displayname(){
        System.out.println("Student name : " + name);
    }
    public static void main(String[] args) {
        collage.displayCollage();

        collage s1 = new collage();
        s1.name = "Anu";
        s1.displayname();

        collage s2 = new collage();
        s2.name = "Bahnu";
        s2.displayname();
    }
}

