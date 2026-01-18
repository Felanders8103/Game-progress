import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void main(String[] args) {
        GameProgress save1 = new GameProgress(1000, 500, 1, 103.23);
        GameProgress save2 = new GameProgress(832, 320, 4, 761.45);
        GameProgress save3 = new GameProgress(443, 101, 10, 1371.11);

        List<String> progressList = new ArrayList<>();
        String path1 = "D:\\Games\\savegames\\save1.dat";
        saveGame(path1, save1);
        progressList.add(path1);

        String path2 = "D:\\Games\\savegames\\save2.dat";
        saveGame(path2, save2);
        progressList.add(path2);

        String path3 = "D:\\Games\\savegames\\save3.dat";
        saveGame(path3, save3);
        progressList.add(path3);
        zipFiles("D:\\Games\\savegames\\zip.zip", progressList);

        for (String path : progressList) {
            File file = new File(path);
            if (file.delete()) {
                System.out.println("Файл " + file.getName() + " удален успешно!");
            }
            else {
                System.out.println("Не удалось удалить файл " + file.getName());
            }
        }
    }
    public static void saveGame (String path, GameProgress save) {
        try (FileOutputStream fos = new FileOutputStream(path);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
             oos.writeObject(save);
        }
        catch (Exception e) {
            System.out.println("Ошибка при записи сохранения: " + e.getMessage());
        }
    }
    public static void zipFiles (String path, List<String> progress) {
        try (ZipOutputStream zout = new ZipOutputStream(new FileOutputStream(path))) {
             for (String save : progress) {
                 File fileToZip = new File(save);
                 try (FileInputStream fis = new FileInputStream(fileToZip)) {
                     ZipEntry entry = new ZipEntry(fileToZip.getName());
                     zout.putNextEntry(entry);
                     byte[] buffer = new byte[1024];
                     int length;
                     while ((length = fis.read(buffer)) >= 0) {
                         zout.write(buffer, 0, length);
                     }
                     zout.closeEntry();
                 }
                 catch (Exception e) {
                     System.out.println("Ошибка: " + e.getMessage());
                 }
             }
        }
        catch (Exception e) {
            System.out.println("Ошибка при записи ZIP - архива: " + e.getMessage());
        }
    }
}

