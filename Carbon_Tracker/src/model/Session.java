package model;

public class Session {
    private static String user;

    public static void setUser(String u){ user=u; }
    public static String getUser(){ return user; }
    public static void clear(){ user=null; }
    public static boolean isLoggedIn(){ return user!=null; }
}