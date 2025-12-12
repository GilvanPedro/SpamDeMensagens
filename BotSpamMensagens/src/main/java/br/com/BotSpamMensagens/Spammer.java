package br.com.BotSpanMensagens;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.Scanner;

public class Spammer {
    public static void main(String[] args) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        Scanner sc = new Scanner(System.in);

        int x = 1;

        System.out.print("Coloque o seu texto: ");
        String texto = sc.nextLine();

        StringSelection selection = new StringSelection(texto);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(selection, null);

        System.out.println("5 segundos para o spam começar");
        Thread.sleep(5000);

        while(x<=10){
            Thread.sleep(500);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyRelease(KeyEvent.VK_V);

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

            x++;
        }

    }
}
