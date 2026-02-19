/**
 * ClassName:${NAME}
 * Package Name:${PACKAGE_NAME}
 * Description:
 * Date:2026/2/1
 * 冒泡排序实现
 * @param arr 待排序的整型数组
 */
public class bubble
{

    /**
 * 冒泡排序算法实现
 * 功能：对整型数组进行升序排序
 * 参数：
 *   arr - 需要排序的整型数组
 * 返回值：无（原地排序，直接修改输入数组）
 */
public static void bubbleSort(int[] arr) {
    int n = arr.length;
    // 外层循环控制排序轮数，每轮确定一个最大元素的位置
    for (int i = 0; i < n - 1; i++) {
        // 内层循环进行相邻元素比较和交换
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                // 交换元素
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

    public static void main(String[] args) {
    int[] arr = {64, 34, 25, 12, 22, 11, 90};
    System.out.println("排序前的数组:");
    printArray(arr);

    bubbleSort(arr);

    System.out.println("排序后的数组:");
    printArray(arr);
}

/**
 * 辅助方法：打印数组
 * 功能：遍历并打印整型数组的所有元素，元素之间以空格分隔，最后换行。
 * 参数：
 *   arr - 需要打印的整型数组
 * 返回值：无
 */
public static void printArray(int[] arr) {
    // 遍历数组并逐个打印元素
    for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
    }
    // 打印完成后换行
    System.out.println();
}


}

