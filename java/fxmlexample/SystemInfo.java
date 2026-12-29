package fxmlexample;

import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;



@SuppressWarnings("restriction")
public class SystemInfo {
	
	
	
    public static void main(String[] args) throws Exception {
    	systemInfo() ;
    	//systemInfo2();
    	
    	
    }
    
    
    
        public static Map<String, String> systemInfo()      {
        	Map<String, String> OS_Users =new HashMap<>();
        	OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
        	File root = new File("C:/");
         	Timeline ticker = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
        	OS_Users.put("CPU_Load", String.format("%.2f",osBean.getProcessCpuLoad() * 100)); 
        	OS_Users.put("Free_RAM" , String.format("%.2f",  ((osBean.getFreePhysicalMemorySize() / (1024.0 * 1024 * 1024))/(osBean.getTotalPhysicalMemorySize() / (1024.0 * 1024 * 1024))) *100 ));
        	OS_Users.put("  Free_Space",String.format("%.2f", ((root.getFreeSpace() / (1024.0 * 1024 * 1024))/ (root.getTotalSpace() / (1024.0 * 1024 * 1024)) )*100 )); 
         	 }));
         	 ticker.setCycleCount(Animation.INDEFINITE);
         	 ticker.play();
        	// Loop through key-value pairs
        	for (Map.Entry<String, String> entry : OS_Users.entrySet()) {
        	    System.out.println(entry.getKey() + " :  " + entry.getValue());
        	}
        	
        	return OS_Users;
        }

      private static  void systemInfo2() throws UnknownHostException {
    	   // 1. OS & User Info
      	Map<String, String> OS_Users = new HashMap<>();
      	OS_Users.put("OS_Name", System.getProperty("os.name"));
      	OS_Users.put("OS_Version",  System.getProperty("os.version"));
      	OS_Users.put("OS_ Arch", System.getProperty("os.arch"));
      	OS_Users.put("User_Name", System.getProperty("user.name"));
      
      	// Loop through key-value pairs
      	for (Map.Entry<String, String> entry : OS_Users.entrySet()) {
      	    System.out.println(entry.getKey() + ": " + entry.getValue());
      	}

          // 2. CPU & Physical RAM (Requires com.sun.management.OperatingSystemMXBean)
          OperatingSystemMXBean osBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
          System.out.println("Available Cores: " + Runtime.getRuntime().availableProcessors());
          System.out.println("CPU Load: " + (osBean.getProcessCpuLoad() * 100) + "%");
          System.out.println("Total RAM (GB): " + (osBean.getTotalPhysicalMemorySize() / (1024.0 * 1024 * 1024)));
          System.out.println("Free RAM (GB): " + (osBean.getFreePhysicalMemorySize() / (1024.0 * 1024 * 1024)));
       

          // 3. Disk Space
        for (File root : File.listRoots()) {
          
              System.out.println("Drive: " + root.getAbsolutePath());
              System.out.println("  Total Space (GB): " + (root.getTotalSpace() / (1024.0 * 1024 * 1024)));
              System.out.println("  Free Space (GB): " + (root.getFreeSpace() / (1024.0 * 1024 * 1024)));
              
       //   }

          // 4. Network Info
          InetAddress ip = InetAddress.getLocalHost();
          System.out.println("Host Name: " + ip.getHostName());
          System.out.println("IP Address: " + ip.getHostAddress());
       } 
      }




}
