import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HN_KS24_CNTT3_NguyenDuyManh {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int choice;
        String[] array= new String[100];
        int current=0;
        do {
            System.out.println("======MENU======");
            System.out.println("1. Display");
            System.out.println("2. Add New");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Find");
            System.out.println("6. Exit");
            System.out.print("Lựa chọn của bạn là: ");
            choice=Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    displayArray(array, current);
                    break;
                case 2:
                    System.out.print("Nhập vào số lượng mã sinh viên muốn thêm: ");
                    int quantity = Integer.parseInt(sc.nextLine());
                    Pattern pattern= Pattern.compile("B[0-9]{7}");

                    for (int i = 0; i < quantity; i++) {
                        System.out.print("Nhập vào mã sinh viên mới: ");
                        String newID=sc.nextLine();
                        Matcher matches= pattern.matcher(newID);
                        if(matches.matches()){
                            array[current]=newID;
                            current++;
                            System.out.println("Thêm mã sinh viên thành công");
                        } else{
                            System.out.printf("Mã sinh viên %s không hợp lệ ",newID);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập vào vị trí index cần sửa: ");
                    int index=Integer.parseInt(sc.nextLine());
                    pattern= Pattern.compile("B[0-9]{7}");
                    if(index>=current){
                        System.out.println("Vị trí không hợp lệ");
                    } else {
                        for (int i = 0; i < current; i++) {
                            if (index==i){
                                System.out.print("Nhập vào mã sinh viên mới: ");
                                String newID=sc.nextLine();
                                Matcher matches= pattern.matcher(newID);
                                if (matches.matches()){
                                    array[i]=newID;
                                    System.out.println("Cập nhật mã sinh viên thành công");
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("Nhập mã sinh viên mà bạn muốn xóa: ");
                    String deleteId= sc.nextLine();
                    pattern= Pattern.compile("B[0-9]{7}");
                    Matcher matches= pattern.matcher(deleteId);
                    int deleteIndex =-1;
                    if (matches.matches()){
                        for (int i = 0; i < current; i++) {
                            if (array[i].equalsIgnoreCase(deleteId)){
                                deleteIndex=i;
                                break;
                            }
                        }
                        if (deleteIndex>=-1){
                            for (int i=deleteIndex; i<current;i++){
                                array[i]=array[i+1];
                            }
                            current--;
                            System.out.println("Xóa mã sinh viên thành công");
                        }
                    } else {
                        System.out.println("Mã nhập không đúng định dạng");
                    }
                    break;
                case 5:
                    System.out.println("Nhập vào chuỗi ký tự cần tìm: ");
                    String target= sc.nextLine();
                    for (int i=0;i<current;i++){
                        if (array[i].toLowerCase().contains(target.toLowerCase())){
                            System.out.printf("Chuỗi tìm thấy: %s \n ", array[i]);
                        }
                    }
                    break;
                case 6:
                    System.out.println("THOÁT CHƯƠNG TRÌNH !!!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ vui lòng chọn lại");
            }
        } while(choice!=6);
    }
    public static void displayArray(String[] arr, int current){
        if(current==0){
            System.out.println("Danh sách mảng rỗng");
            return;
        } else{
            System.out.println("Danh sách mảng: ");
            for (int i = 0; i < current; i++) {
                System.out.println(arr[i]);
            }
        }
    }

}
