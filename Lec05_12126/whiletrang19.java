package Lec05_12126;

public class whiletrang19 {

    public static void main(String[] args) {
        int num = 1; // buocứ 1: 1 là giá rị bđ b2: kiểm tra điều kiện 1 < 200 Đ
                     // num = num * 2 => 1 * 2=2; kiểm tra lại 2 <= 200 Đ
                     // num = num * 2 => 2*2 = 4; kiểm tra lai 4 <=200 Đ
                     // (tiếp tục)
        while (num <= 200) {
            System.out.print(num + " " );
            num = num * 2;
        }
    }
}
