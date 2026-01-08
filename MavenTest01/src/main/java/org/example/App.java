package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        // 确保传入了文件路径
        if (args.length != 1) {
            System.out.println("Usage: java App <log-file-path>");
            System.exit(1);
        }

        String filePath = args[0];
        int lineCount = 0;

        // 处理文件读取异常
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // 忽略空行
                if (line.trim().isEmpty()) {
                    continue;
                }
                lineCount++;
            }
        } catch (IOException e) {
            // 输出错误信息并建议用户检查文件路径
            System.err.println("Error reading the file: " + e.getMessage());
            System.exit(1);
        }

        // 打印有效行数
        System.out.println("Total valid lines in the log file: " + lineCount);
    }
}

