import java.io.*; // 加载包
public class EX8_3 {
    public static void main(String[] args) {
        File path = new File("/Users/Zhuanz/Desktop");
        path.mkdirs();
        File file1, file2;
        file1 = new File(path, "a.txt");
        file2 = new File(path, "b.txt");
        try {
            file1.createNewFile();
            file2.createNewFile();
        } catch (IOException e) {
            System.out.println("注意:创建文件出错!");
        }
        System.out.println("文件创建成功");
        showFileMessage(file1, file2);
        showDirectoryMessage(file1, file2, path);
    }

    public static void showFileMessage(File file1, File file2) {
        System.out.println("文件" + file1.getName() + "可读么?" + file1.canRead());
        System.out.println("文件" + file1.getName() + "可写么?" + file1.canWrite());
        System.out.println("文件" + file1.getName() + "存在么?" + file1.exists());
        System.out.println("文件" + file1.getName() + "是文件么?" + file1.isFile());
        System.out.println("文件" + file1.getName() + "的绝对路径是:" + file1.getAbsolutePath());
        System.out.println("文件" + file1.getName() + "的父目录是:" + file1.getParent());
        System.out.println("文件" + file1.getName() + "是目录吗?" + file1.isDirectory());
        System.out.println("文件" + file2.getName() + "是文件么?" + file2.isFile());
        System.out.println("文件" + file1.getName() + "最后被修改的时间是:" + file1.lastModified());
        System.out.println("文件" + file1.getName() + "的长度是:" + file1.length());
        System.out.println("文件" + file2.getName() + "的长度是:" + file2.length());
    }

    public static void showDirectoryMessage(File file1, File file2, File path) {
        System.out.println("文件 path 的名字是:" + path.getName());
        System.out.println("文件 path 的路径名是:" + path.getPath());

        String[] t = new String[10];
        int i = 0;
        String[] lt = path.list();
        while (i < lt.length) {
            System.out.println("第" + (i + 1) + "个文件是:" + lt[i]);
            i++;
        }
    }
}