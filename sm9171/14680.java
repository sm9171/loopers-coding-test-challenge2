import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    static final long MOD = 1_000_000_007;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine().trim());
        long[][] result = null;
        boolean impossible = false;
        for (int i = 0; i < num; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            long[][] matrix = new long[x][y];
            for (int r = 0; r < x; r++) {
                st = new StringTokenizer(br.readLine());
                for (int c = 0; c < y; c++) {
                    matrix[r][c] = Long.parseLong(st.nextToken());
                }
            }
            if (impossible) continue;
            if (i == 0) {
                result = matrix;
            } else {
                if (result[0].length != matrix.length) {
                    impossible = true;
                    continue;
                }
                result = multiply(result, matrix);
            }
        }
        if (impossible) {
            System.out.println(-1);
        } else {
            long sum = 0;
            for (int i = 0; i < result.length; i++) {
                for (int j = 0; j < result[0].length; j++) {
                    sum = (sum + result[i][j]) % MOD;
                }
            }
            System.out.println(sum);
        }
    }
    static long[][] multiply(long[][] A, long[][] B) {
        int aRow = A.length;
        int aCol = A[0].length;
        int bCol = B[0].length;
        long[][] C = new long[aRow][bCol];
        for (int i = 0; i < aRow; i++) {
            for (int j = 0; j < bCol; j++) {
                for (int k = 0; k < aCol; k++) {
                    C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD;
                }
            }
        }
        return C;
    }
}