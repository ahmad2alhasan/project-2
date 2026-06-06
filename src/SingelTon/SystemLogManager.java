package SingelTon;

public class SystemLogManager {

    private static SystemLogManager instance;
    
    private int logCount = 0;

    private SystemLogManager() {
        System.out.println("[SystemLogManager] Central Log Manager successfully initialized in memory for the first time!");
    }
   
    public static SystemLogManager getInstance() {
       
        if (instance == null) {
            instance = new SystemLogManager();
        }
       
        return instance;
    }

    public void logActivity(int userId, String action) {
        logCount++;
        System.out.println("[LOG] - Action No. (" + logCount + ") | User ID: " + userId + " performed: [" + action + "]");
    }

    public int getLogCount() {
        return this.logCount;
    }
    
}
