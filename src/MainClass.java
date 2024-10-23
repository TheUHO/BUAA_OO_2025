import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Arrays;

public class MainClass {
    public static void main(String[] args) {
        HashMap<Integer, Adventurer> adventurers = new HashMap<>(); // 存放冒险者
        ArrayList<ArrayList<String>> inputInfo = new ArrayList<>(); // 解析后的输入将会存进该容器中, 类似于c语言的二维数组
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine().trim()); // 读取行数
        for (int i = 0; i < n; ++i) {
            String nextLine = scanner.nextLine(); // 读取本行指令
            String[] strings = nextLine.trim().split(" +"); // 按空格对行进行分割
            inputInfo.add(new ArrayList<>(Arrays.asList(strings))); // 将指令分割后的各个部分存进容器中
        }
        for (int i = 0; i < n; ++i) { // 遍历解析后的输入
            InputManage inputManage = new InputManage(); // 创建一个输入管理器
            inputManage.oprationManage(inputInfo.get(i), adventurers); // 对输入进行处理
            inputManage = null; // 释放资源
        }
        scanner.close();
    }
}