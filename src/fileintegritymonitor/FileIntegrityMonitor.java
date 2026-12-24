/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fileintegritymonitor;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 *
 * @author rabbi
 */
public class FileIntegrityMonitor {
    
    static final Path BASELINE = Path.of("baseline.txt");
    
    
    static String hash(Path file) throws Exception{
      byte[] content = Files.readAllBytes(file);
      byte[] digest = MessageDigest.getInstance("SHA-256").digest(content);
      
      String result = "";
      for(byte b : digest){
        result += String.format("%02x", b);
      }
      return result;
    
    }
    
    static Map<String, String> scan(Path folder) throws Exception{
        Map<String, String> result = new TreeMap<>();
        
        try(Stream<Path> paths = Files.walk(folder)){
           List<Path> files = paths.filter(Files::isRegularFile).collect(Collectors.toList());
           
           for(Path f : files){
              result.put(folder.relativize(f).toString(), hash(f));
           
           }
        
        }
        return result;
    }

    static void saveBaseline(Map<String, String> data) throws Exception{
       List<String> lines = new ArrayList<>();
       for(Map.Entry<String, String> e : data.entrySet()){
          lines.add(e.getKey() + "\t" + e.getValue());
       }
       Files.write(BASELINE, lines);
    }
    
    static Map<String, String> loadedBaseline() throws Exception{
       Map<String, String> data = new TreeMap<>();
       for(String line : Files.readAllLines(BASELINE)){
          String[] parts = line.split("\t");
          if(parts.length == 2){
             data.put(parts[0], parts[1]);
          }
       }
       return data;
       
    }
    
    static void check(Path folder) throws Exception{
        Map<String, String> old = loadedBaseline();
        Map<String, String> current = scan(folder);
        int problems = 0;
        
        for(Map.Entry<String, String> e : old.entrySet()){
           String name = e.getKey();
           if(!current.containsKey(name)){
             System.out.println("DELETED: " + name);
             problems++;
           }else if(!current.get(name).equals(e.getValue())){
              System.out.println("MODIFIED: " + name);
              problems++;
           }
        }
        
        for(String name : current.keySet()){
          if(!old.containsKey(name)){
            System.out.println("NEW:        " + name);
            problems++;
          }
        }
        
        if(problems == 0){
           System.out.print("OK: no changes found.");
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws Exception {
        // TODO code application logic here
        Path folder = Path.of("watched");
        
        if(!Files.isDirectory(folder)){
            System.out.println("Create a folder called 'watched' first.");
            return;
        }
        
        Scanner kb = new Scanner(System.in);
        System.out.println("1 = Create baseline");
        System.out.println("2 = Check for changes");
        System.out.println("Choose: ");
        String choice = kb.nextLine();
        
        if(choice.equals("1")){
           saveBaseline(scan(folder));
           System.out.println("Basline saved");
        }else if(choice.equals("2")){
             if(!Files.exists(BASELINE)){
                System.out.println("No baseline yet. Choose 1 first.");
             } else{
               check(folder);
             }
        }else{
           System.out.println("Invalid choice.");
        
        }
        
    }
    
}
