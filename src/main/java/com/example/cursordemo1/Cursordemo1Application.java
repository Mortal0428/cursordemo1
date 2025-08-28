package com.example.cursordemo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.File;

@SpringBootApplication
public class Cursordemo1Application {

    // 静态初始化块 - 在main方法执行前设置临时目录
    static {
        try {
            // 设置临时目录 - 使用环境变量的TMP路径
            String tempDir = "E:\\TEMP and TMP\\TMP";
            
            // 设置临时目录属性
            System.setProperty("java.io.tmpdir", tempDir);
            System.setProperty("spring.servlet.multipart.location", tempDir);
            
            // 尝试通过反射修改环境变量（不一定成功，但值得尝试）
            try {
                Class<?> processEnvironmentClass = Class.forName("java.lang.ProcessEnvironment");
                java.lang.reflect.Field theEnvironmentField = processEnvironmentClass.getDeclaredField("theEnvironment");
                theEnvironmentField.setAccessible(true);
                java.util.Map<String, String> env = (java.util.Map<String, String>) theEnvironmentField.get(null);
                env.put("TMP", tempDir.replace("\\", "/"));
                env.put("TEMP", tempDir.replace("\\", "/"));
                System.out.println("尝试修改环境变量 TMP 和 TEMP");
            } catch (Exception e) {
                System.out.println("无法修改环境变量: " + e.getMessage());
            }
            
            // 确保目录存在
            File tempDirFile = new File(tempDir);
            if (!tempDirFile.exists()) {
                tempDirFile.mkdirs();
                System.out.println("创建临时目录: " + tempDir);
            }
            
            // 由于路径一致，不需要创建额外的目录
            System.out.println("使用环境变量的TMP路径，与系统设置一致");
            
            System.out.println("主类静态初始化：临时目录设置为: " + System.getProperty("java.io.tmpdir"));
            System.out.println("目录是否存在: " + tempDirFile.exists());
            System.out.println("目录是否可写: " + tempDirFile.canWrite());
        } catch (Exception e) {
            System.err.println("主类设置临时目录失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // 再次确认临时目录设置
        System.out.println("main方法开始：当前临时目录: " + System.getProperty("java.io.tmpdir"));
        
        // 打印所有与临时目录相关的系统属性
        System.out.println("=== 系统属性调试信息 ===");
        System.out.println("java.io.tmpdir: " + System.getProperty("java.io.tmpdir"));

        System.out.println("spring.servlet.multipart.location: " + System.getProperty("spring.servlet.multipart.location"));
        System.out.println("user.home: " + System.getProperty("user.home"));
        System.out.println("user.dir: " + System.getProperty("user.dir"));
        
        // 打印JVM参数
        System.out.println("=== JVM参数 ===");
        for (String arg : java.lang.management.ManagementFactory.getRuntimeMXBean().getInputArguments()) {
            if (arg.contains("tmpdir") || arg.contains("temp") || arg.contains("tmp")) {
                System.out.println("JVM参数: " + arg);
            }
        }
        
        // 打印所有可能相关的系统属性
        System.out.println("=== 所有临时目录相关的系统属性 ===");
        System.getProperties().forEach((key, value) -> {
            String keyStr = key.toString().toLowerCase();
            String valueStr = value.toString();
            if (keyStr.contains("tmp") || keyStr.contains("temp") || 
                valueStr.contains("TEMP") || valueStr.contains("TMP")) {
                System.out.println(key + " = " + value);
            }
        });
        
        // 打印环境变量
        System.out.println("=== 环境变量 ===");
        System.getenv().forEach((key, value) -> {
            String keyStr = key.toLowerCase();
            if (keyStr.contains("tmp") || keyStr.contains("temp")) {
                System.out.println("ENV " + key + " = " + value);
            }
        });
//        hhhhhhh
        // 设置Tomcat的catalina属性
        System.out.println("=== Web服务器配置 ===");
        String tempDir = "E:\\TEMP and TMP\\TMP";
        System.setProperty("catalina.base", tempDir);
        System.setProperty("catalina.home", tempDir);
        System.out.println("设置 catalina.base: " + System.getProperty("catalina.base"));
        System.out.println("设置 catalina.home: " + System.getProperty("catalina.home"));
        
        SpringApplication.run(Cursordemo1Application.class, args);
    }

}
