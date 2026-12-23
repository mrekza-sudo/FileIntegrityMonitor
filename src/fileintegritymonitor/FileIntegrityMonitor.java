/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fileintegritymonitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;

/**
 *
 * @author rabbi
 */
public class FileIntegrityMonitor {
    static String hash(Path file) throws Exception{
      byte[] content = Files.readAllBytes(file);
      byte[] digest = MessageDigest.getInstance("SHA-256").digest(content);
      
      String result = "";
      for(byte b : digest){
        result += String.format("%02x", b);
      }
      return result;
    
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws Exception {
        // TODO code application logic here
        Path file = Path.of("test.txt");
        Path baseline = Path.of("baseline.txt");
        
        if(!Files.exists(file)){
          System.out.println("Missing: " + file);
          return;
        }
        
        String currentHash = hash(file);
        
        if(!Files.exists(baseline)){
           Files.writeString(baseline, currentHash);
           System.out.println("Baseline saved. Run again to check the file.");
        } else{
          String savedHash = Files.readString(baseline);
          
          if(savedHash.equals(currentHash)){
            System.out.println("OK: file has not changed.");
          }else{
            System.out.println("WARNING: file has changed!");
          }
        
        }
          
        
    }
    
}
