import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Arrays;
// import java.io.FileNotFoundException;
// import java.io.PrintStream;
// import java.io.FileInputStream;

public class MainClass {
    public static void main(String[] args) {
        // //调试输入输出检测
        // int x = 1;//手动修改测试数据点，从1到10
        // FileInputStream in = null;
        // PrintStream ps = null;
        // try {
        //     in = new FileInputStream(
        //         ".\\localJudge\\oopre_homework5_stdin\\data"
        //         + x + ".txt"); //制定输入位置，注意文件路径，可以把localJudge文件夹放在项目根目录下
        //     ps = new PrintStream(
        //         ".\\localJudge\\oopre_homework5_stdout\\output" 
        //         + x + ".txt"); // 指定输出位置
        // } catch (FileNotFoundException e) {
        //     throw new RuntimeException(e);
        // }
        // System.setIn(in);
        // System.setOut(ps);
        // //调试输入输出检测结束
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