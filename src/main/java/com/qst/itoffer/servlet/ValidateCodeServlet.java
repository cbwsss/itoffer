package com.qst.itoffer.servlet;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.SecureRandom;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ValidateCodeServlet")
public class ValidateCodeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Charset GBK = Charset.forName("GBK");

    static {
        System.setProperty("java.awt.headless", "true");
    }

    public ValidateCodeServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("image/jpeg");
        ServletOutputStream out = response.getOutputStream();
        HttpSession session = request.getSession();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            code.append(getRandomChineseChar());
        }
        String path = getServletContext().getRealPath("/") + "images/backGround" + RANDOM.nextInt(4) + ".jpg";
        createImage(out, new File(path), code.toString(), session);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    public Color getRandColor(int fc, int bc) {
        if (fc < 0) {
            fc = 0;
        }
        if (fc > 255) {
            fc = 255;
        }
        if (bc < 0) {
            bc = 0;
        }
        if (bc > 255) {
            bc = 255;
        }
        int r = fc + RANDOM.nextInt(bc - fc);
        int g = fc + RANDOM.nextInt(bc - fc);
        int b = fc + RANDOM.nextInt(bc - fc);
        return new Color(r, g, b);
    }

    protected void createImage(OutputStream out, File file, String code, HttpSession session)
            throws IOException {
        int width = 600;
        int height = 250;
        int index = RANDOM.nextInt(code.length());

        BufferedImage imgbuf = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics2D = imgbuf.createGraphics();
        try {
            graphics2D.drawImage(ImageIO.read(file), 0, 0, 600, 200, null);
            graphics2D.setColor(new Color(255, 255, 255));
            graphics2D.fillRect(0, 200, 600, 100);
            int[][] points = new int[code.length()][2];
            Font font = getFont();
            for (int i = 0; i < code.length(); i++) {
                font = font.deriveFont(Font.BOLD, 24 + RANDOM.nextInt(16));
                graphics2D.setFont(font);
                int x = RANDOM.nextInt(width - 40);
                if (x < 36) {
                    x += 36;
                }
                int y = RANDOM.nextInt(height - 140);
                if (y < 36) {
                    y += 36;
                }
                graphics2D.setColor(getRandColor(50, 150));
                graphics2D.drawString(String.valueOf(code.charAt(i)), x, y);
                points[i][0] = x;
                points[i][1] = y;
            }
            font = font.deriveFont(Font.BOLD, 30);
            graphics2D.setFont(font);
            graphics2D.setColor(new Color(0, 0, 0));
            graphics2D.drawString("请点击图中的", 150, 240);
            graphics2D.setColor(new Color(255, 0, 0));
            graphics2D.drawString(String.valueOf(code.charAt(index)), 340, 240);
            session.setAttribute("Character", code.charAt(index));
            session.setAttribute("xy", points[index]);

            ImageIO.write(imgbuf, "JPEG", out);
        } finally {
            graphics2D.dispose();
        }
    }

    public String getRandomChineseChar() {
        int highByte = 176 + Math.abs(RANDOM.nextInt(39));
        int lowByte = 161 + Math.abs(RANDOM.nextInt(93));
        byte[] bytes = new byte[] {(byte) highByte, (byte) lowByte};
        return new String(bytes, GBK);
    }

    private Font getFont() {
        String path = getServletContext().getRealPath("/") + "fonts/MSYH.TTC";
        try (BufferedInputStream input = new BufferedInputStream(new FileInputStream(path))) {
            return Font.createFont(Font.TRUETYPE_FONT, input);
        } catch (FontFormatException e) {
            throw new IllegalStateException("Invalid font file", e);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load font", e);
        }
    }
}
