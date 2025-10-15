/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package status;

/**
 *
 * @author adria
 */
public class StatusShow {
    public static void showStatus() {
        StatusUser.Statuses[] statuses = StatusUser.Statuses.values();
        StatusUser.statCode[] statCode= StatusUser.statCode.values();
        
        for (int i = 0; i < statuses.length; i++) {
            System.out.println(statuses[i] + " (" + statCode[i] + ")");
        }
        
    }
}
