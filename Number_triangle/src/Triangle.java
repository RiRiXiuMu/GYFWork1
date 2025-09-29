import java.io.*;
import java.util.*;

public class Triangle {
    // 动态规划解法
    private static void dynamicProgrammingSolution(int[][] triangle, int n, String outputPath) throws FileNotFoundException {
        int[][] dp = new int[n][n];
        int[][] path = new int[n][n]; // 0表示向下，1表示向右下
        
        // 初始化最后一行
        for (int j = 0; j < n; j++) {
            dp[n-1][j] = triangle[n-1][j];
        }

        // 自底向上计算
        for (int i = n-2; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                if (dp[i+1][j] > dp[i+1][j+1]) {
                    dp[i][j] = triangle[i][j] + dp[i+1][j];
                    path[i][j] = 0;
                } else {
                    dp[i][j] = triangle[i][j] + dp[i+1][j+1];
                    path[i][j] = 1;
                }
            }
        }

        // 回溯路径
        List<Integer> resultPath = new ArrayList<>();
        int col = 0;
        for (int row = 0; row < n; row++) {
            resultPath.add(triangle[row][col]);
            if (row < n-1 && path[row][col] == 1) {
                col++;
            }
        }

        // 写入输出文件
        writeOutput(outputPath, dp[0][0], resultPath);
    }

    // 贪心算法解法
    private static void greedySolution(int[][] triangle, int n, String outputPath) throws FileNotFoundException {
        int sum = triangle[0][0];
        List<Integer> path = new ArrayList<>();
        path.add(triangle[0][0]);
        
        int col = 0;
        for (int row = 1; row < n; row++) {
            // 选择当前行中较大的数字
            if (triangle[row][col] > triangle[row][col+1]) {
                sum += triangle[row][col];
                path.add(triangle[row][col]);
            } else {
                sum += triangle[row][col+1];
                path.add(triangle[row][col+1]);
                col++;
            }
        }
        
        writeOutput(outputPath, sum, path);
    }

    // 递归+记忆化搜索解法
    private static void recursiveMemoSolution(int[][] triangle, int n, String outputPath) throws FileNotFoundException {
        int[][] memo = new int[n][n];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        int sum = recursiveMemoHelper(triangle, 0, 0, memo);
        List<Integer> path = getPath(triangle, memo);
        
        writeOutput(outputPath, sum, path);
    }

    private static int recursiveMemoHelper(int[][] triangle, int row, int col, int[][] memo) {
        if (row == triangle.length - 1) {
            return triangle[row][col];
        }
        
        if (memo[row][col] != -1) {
            return memo[row][col];
        }
        
        int down = recursiveMemoHelper(triangle, row + 1, col, memo);
        int downRight = recursiveMemoHelper(triangle, row + 1, col + 1, memo);
        
        memo[row][col] = triangle[row][col] + Math.max(down, downRight);
        return memo[row][col];
    }

    private static List<Integer> getPath(int[][] triangle, int[][] memo) {
        List<Integer> path = new ArrayList<>();
        int col = 0;
        for (int row = 0; row < triangle.length; row++) {
            path.add(triangle[row][col]);
            if (row < triangle.length - 1) {
                if (memo[row+1][col] > memo[row+1][col+1]) {
                    // 向下
                } else {
                    // 向右下
                    col++;
                }
            }
        }
        return path;
    }

    private static void writeOutput(String outputPath, int sum, List<Integer> path) throws FileNotFoundException {
        PrintWriter writer = new PrintWriter(outputPath);
        writer.println(sum);
        for (int i = 0; i < path.size(); i++) {
            writer.print(path.get(i));
            if (i < path.size() - 1) {
                writer.print(" ");
            }
        }
        writer.close();
    }

    public static void main(String[] args) {
        try {
            // 读取输入文件
            // 使用绝对路径确保文件位置正确
            String inputPath = new File("").getAbsolutePath() + File.separator + "input.txt";
            System.out.println("尝试从路径读取输入文件: " + inputPath);
            Scanner scanner = new Scanner(new File(inputPath));
            int n = scanner.nextInt();
            int[][] triangle = new int[n][n];
            
            // 读取三角形数据
            for (int i = 0; i < n; i++) {
                for (int j = 0; j <= i; j++) {
                    triangle[i][j] = scanner.nextInt();
                }
            }
            scanner.close();

            // 动态规划解法 - 输出到output1.txt
            dynamicProgrammingSolution(triangle, n, 
                new File("").getAbsolutePath() + File.separator + "output1.txt");
            
            // 贪心算法解法 - 输出到output2.txt
            greedySolution(triangle, n, 
                new File("").getAbsolutePath() + File.separator + "output2.txt");
            
            // 递归+记忆化搜索解法 - 输出到output3.txt
            recursiveMemoSolution(triangle, n, 
                new File("").getAbsolutePath() + File.separator + "output3.txt");

        } catch (Exception e) {
            System.err.println("发生错误: ");
            e.printStackTrace();
        }
    }
}
