package org.example;

// 导入所需的库
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // 创建主窗口
        JFrame frame = new JFrame("QR Code Generator");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // 设置关闭操作
        frame.setSize(1000, 1000); // 设置窗口大小

        // 创建输入区
        JTextArea textArea = new JTextArea(18, 40); // 创建一个文本区域
        JScrollPane scrollPane = new JScrollPane(textArea); // 添加滚动条
        Font font = new Font("微软雅黑", Font.PLAIN, 16); // 设置字体
        textArea.setFont(font);

        // 创建生成按钮
        JButton button = new JButton("Generate");

        // 创建二维码展示标签
        JLabel qrLabel = new JLabel();
        qrLabel.setHorizontalAlignment(JLabel.CENTER); // 设置标签内容居中

        // 为按钮添加点击事件
        button.addActionListener(e -> {
            String text = textArea.getText().replaceAll("\\s", ""); // 获取输入文本并去除空格
            int textLength = calculateByteSize(text,StandardCharsets.UTF_8);
            System.out.println(textLength);
            BufferedImage qrImage;
            try {
                qrImage = generateQRCode(text); // 生成二维码图片
            } catch (WriterException | IOException ex) {
                throw new RuntimeException(ex); // 捕获异常并抛出运行时异常
            }
            qrLabel.setIcon(new ImageIcon(qrImage)); // 将二维码图片设置为标签的图标
            // JOptionPane.showMessageDialog(frame, "generate success"); // 可选：显示生成成功的提示
        });

        // 设置主窗口布局
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.NORTH); // 将输入区放在窗口顶部
        frame.add(button, BorderLayout.CENTER); // 将按钮放在窗口中部
        frame.add(qrLabel, BorderLayout.SOUTH); // 将二维码标签放在窗口底部
        frame.setVisible(true); // 显示窗口
        frame.setLocationRelativeTo(null); // 将窗口居中显示
    }

    /**
     * 生成二维码图片
     *
     * @param text 需要编码为二维码的文本
     * @return 生成的二维码图片（BufferedImage）
     * @throws WriterException 如果二维码生成失败
     * @throws IOException 如果文件写入失败
     */
    public static BufferedImage generateQRCode(String text) throws WriterException, IOException {
        int width = 500; // 二维码宽度
        int height = 500; // 二维码高度
        String filePath = "qr_code.png"; // 二维码保存路径
        String fileType = "png"; // 二维码图片格式
        File qrFile = new File(filePath); // 创建文件对象

        // 设置二维码编码参数
        HashMap<EncodeHintType, Object> hintMap = new HashMap<>();
        hintMap.put(EncodeHintType.CHARACTER_SET, StandardCharsets.UTF_8); // 使用UTF-8编码

        // 生成二维码矩阵
        BitMatrix matrix = new MultiFormatWriter().encode(
                new String(text.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8),
                BarcodeFormat.QR_CODE, width, height, hintMap
        );

        // 将二维码矩阵转换为图片
        BufferedImage image = MatrixToImageWriter.toBufferedImage(matrix);
        ImageIO.write(image, fileType, qrFile); // 将图片写入文件
        return image; // 返回生成的二维码图片
    }

    /**
     * 计算字符串的字节数
     *
     * @param input  输入字符串
     * @param charset 字符编码
     * @return 字节数
     */
    public static int calculateByteSize(String input, Charset charset) {
        return input.getBytes(charset).length;
    }
}