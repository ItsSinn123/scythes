import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Generates 32x32 pixel art textures for all 8 custom scythes.
 * Run this to create the PNG files for your resource pack.
 */
public class TextureGenerator {

    private static final int SIZE = 32;

    public static void main(String[] args) throws IOException {
        File outputDir = new File("output");
        outputDir.mkdirs();

        System.out.println("§aGenerating Scythe Textures...");
        System.out.println();

        generateHarvester(outputDir);
        generateBone(outputDir);
        generateIron(outputDir);
        generateSun(outputDir);
        generateFrost(outputDir);
        generateInfernal(outputDir);
        generateVoid(outputDir);
        generateSoul(outputDir);

        System.out.println();
        System.out.println("§aAll textures generated in: " + outputDir.getAbsolutePath());
    }

    // ========== HELPER METHODS ==========

    private static BufferedImage createImage() {
        BufferedImage img = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        return img;
    }

    private static void fill(BufferedImage img, int x1, int y1, int x2, int y2, Color c) {
        Graphics2D g = img.createGraphics();
        g.setColor(c);
        g.fillRect(x1, y1, x2 - x1 + 1, y2 - y1 + 1);
        g.dispose();
    }

    private static void setPixel(BufferedImage img, int x, int y, Color c) {
        if (x >= 0 && x < SIZE && y >= 0 && y < SIZE) {
            img.setRGB(x, y, c.getRGB());
        }
    }

    private static void drawLine(BufferedImage img, int x1, int y1, int x2, int y2, Color c) {
        Graphics2D g = img.createGraphics();
        g.setColor(c);
        g.setStroke(new BasicStroke(1));
        g.drawLine(x1, y1, x2, y2);
        g.dispose();
    }

    private static void drawBlade(BufferedImage img, int baseX, int baseY, boolean curveRight, Color bladeColor, Color edgeColor) {
        // Draw a curved scythe blade
        int dir = curveRight ? 1 : -1;

        // Main blade curve (like a crescent moon shape)
        for (int i = 0; i < 12; i++) {
            int y = baseY + i;
            int xOff = (int)(8 * Math.sin(i * Math.PI / 14));
            int x = baseX + xOff * dir;

            // Blade thickness
            for (int w = -2; w <= 1; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            // Sharp edge
            setPixel(img, x + dir, y, edgeColor);
        }

        // Blade tip
        int tipX = baseX + (int)(8 * Math.sin(11 * Math.PI / 14)) * dir;
        int tipY = baseY + 11;
        for (int w = -1; w <= 0; w++) {
            setPixel(img, tipX + w * dir, tipY, edgeColor);
        }
    }

    private static void drawHandle(BufferedImage img, int x, int yStart, int yEnd, Color handleColor) {
        for (int y = yStart; y <= yEnd; y++) {
            setPixel(img, x - 1, y, handleColor);
            setPixel(img, x, y, handleColor);
            setPixel(img, x + 1, y, handleColor);
        }
    }

    private static void save(BufferedImage img, File dir, String name) throws IOException {
        File file = new File(dir, name + ".png");
        ImageIO.write(img, "PNG", file);
        System.out.println("  ✓ Created: " + file.getName());
    }

    // ========== SCYTHE GENERATORS ==========

    private static void generateHarvester(File dir) throws IOException {
        BufferedImage img = createImage();

        // Wooden handle (brown)
        Color wood = new Color(0x8B6914);
        Color woodDark = new Color(0x5C4411);
        Color bladeColor = new Color(0x2E7D32); // Forest green
        Color bladeEdge = new Color(0x1B5E20);
        Color leafColor = new Color(0x66BB6A);

        // Handle from bottom-left angling up
        drawHandle(img, 8, 0, 28, wood);
        // Handle highlights
        for (int y = 2; y < 28; y += 4) {
            setPixel(img, 9, y, woodDark);
        }

        // Blade curving from handle right side
        drawBlade(img, 12, 5, true, bladeColor, bladeEdge);

        // Leaf decorations
        setPixel(img, 14, 2, leafColor);
        setPixel(img, 15, 1, leafColor);
        setPixel(img, 16, 2, leafColor);
        setPixel(img, 17, 3, leafColor);

        // Small wheat sheaf at bottom
        fill(img, 6, 24, 10, 24, new Color(0xFDD835));
        fill(img, 7, 25, 9, 25, new Color(0xF9A825));

        save(img, dir, "harvester_scythe");
    }

    private static void generateBone(File dir) throws IOException {
        BufferedImage img = createImage();

        Color bone = new Color(0xE8DCC6);
        Color boneDark = new Color(0xC4B89A);
        Color bladeColor = new Color(0xD4C5A9);
        Color bladeEdge = new Color(0xA0927A);
        Color accent = new Color(0x6D4C2A);

        // Bone-styled handle (knobby)
        drawHandle(img, 10, 0, 27, bone);
        for (int y = 4; y < 26; y += 6) {
            fill(img, 8, y, 12, y + 2, boneDark);
        }

        // Skull motif near top
        fill(img, 11, 1, 13, 4, boneDark);
        setPixel(img, 11, 2, new Color(0x2D2D2D));
        setPixel(img, 13, 2, new Color(0x2D2D2D));
        setPixel(img, 12, 3, new Color(0x2D2D2D));

        // Blade - bone/white color
        drawBlade(img, 14, 6, true, bladeColor, bladeEdge);

        // Bone texture marks
        for (int i = 0; i < 5; i++) {
            setPixel(img, 10 + (i % 3), 15 + i * 2, accent);
        }

        save(img, dir, "bone_scythe");
    }

    private static void generateIron(File dir) throws IOException {
        BufferedImage img = createImage();

        Color steel = new Color(0x8C9EAB);
        Color steelDark = new Color(0x5D6D7E);
        Color bladeColor = new Color(0xB0BEC5);
        Color bladeEdge = new Color(0x78909C);
        Color highlight = new Color(0xCFD8DC);

        // Metal handle
        drawHandle(img, 9, 0, 27, steelDark);
        for (int y = 1; y < 27; y += 3) {
            setPixel(img, 10, y, highlight);
        }

        // Guard at handle base
        fill(img, 6, 4, 14, 6, steel);
        setPixel(img, 5, 5, steelDark);
        setPixel(img, 15, 5, steelDark);

        // Blade - iron color, sharper
        for (int i = 0; i < 14; i++) {
            int y = 7 + i;
            int xOff = (int)(10 * Math.sin(i * Math.PI / 16));
            int x = 14 + xOff;
            for (int w = -2; w <= 1; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            setPixel(img, x + 1, y, bladeEdge);
        }

        // Blade shine
        for (int i = 2; i < 10; i += 3) {
            int y = 7 + i;
            int xOff = (int)(10 * Math.sin(i * Math.PI / 16));
            setPixel(img, 14 + xOff - 1, y, highlight);
        }

        save(img, dir, "iron_scythe");
    }

    private static void generateSun(File dir) throws IOException {
        BufferedImage img = createImage();

        Color gold = new Color(0xFFD700);
        Color goldDark = new Color(0xB8860B);
        Color bladeColor = new Color(0xFF8F00); // Orange-gold
        Color bladeEdge = new Color(0xFF4500);
        Color rayColor = new Color(0xFFEB3B);

        // Golden handle
        drawHandle(img, 9, 0, 26, gold);
        for (int y = 1; y < 26; y += 3) {
            setPixel(img, 10, y, goldDark);
        }

        // Sun emblem at top
        fill(img, 7, 1, 13, 5, gold);
        fill(img, 8, 0, 12, 6, gold);
        setPixel(img, 10, 2, new Color(0xFF6600));

        // Sun rays
        setPixel(img, 6, 2, rayColor);
        setPixel(img, 14, 2, rayColor);
        setPixel(img, 8, 0, rayColor);
        setPixel(img, 12, 0, rayColor);
        setPixel(img, 10, -1, rayColor);

        // Blade - fiery orange
        drawBlade(img, 13, 7, true, bladeColor, bladeEdge);

        // Flame particles
        setPixel(img, 16, 3, rayColor);
        setPixel(img, 18, 2, rayColor);
        setPixel(img, 15, 1, gold);

        // Ember dots
        setPixel(img, 20, 5, new Color(0xFF6600));
        setPixel(img, 22, 3, new Color(0xFF4500));

        save(img, dir, "sun_scythe");
    }

    private static void generateFrost(File dir) throws IOException {
        BufferedImage img = createImage();

        Color ice = new Color(0xB3E5FC);
        Color iceDark = new Color(0x4FC3F7);
        Color bladeColor = new Color(0x81D4FA);
        Color bladeEdge = new Color(0x29B6F6);
        Color crystal = new Color(0xE1F5FE);

        // Icy handle
        drawHandle(img, 9, 0, 27, iceDark);
        for (int y = 1; y < 27; y += 2) {
            setPixel(img, 10, y, crystal);
        }

        // Ice crystal at top
        fill(img, 10, 0, 12, 4, crystal);
        fill(img, 11, -1, 11, 5, crystal);
        setPixel(img, 9, 1, crystal);
        setPixel(img, 13, 1, crystal);

        // Blade - ice blue
        for (int i = 0; i < 13; i++) {
            int y = 6 + i;
            int xOff = (int)(9 * Math.sin(i * Math.PI / 15));
            int x = 13 + xOff;
            for (int w = -2; w <= 1; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            setPixel(img, x + 1, y, bladeEdge);
        }

        // Frost sparkles
        setPixel(img, 16, 2, crystal);
        setPixel(img, 19, 4, crystal);
        setPixel(img, 14, 1, crystal);
        setPixel(img, 21, 5, crystal);
        setPixel(img, 17, 8, new Color(0xE1F5FE));

        // Snowflake
        fill(img, 23, 2, 23, 6, crystal);
        fill(img, 21, 4, 25, 4, crystal);

        save(img, dir, "frost_scythe");
    }

    private static void generateInfernal(File dir) throws IOException {
        BufferedImage img = createImage();

        Color darkMetal = new Color(0x2C2C2C);
        Color bloodRed = new Color(0x8B0000);
        Color bladeColor = new Color(0xB71C1C);
        Color bladeEdge = new Color(0xFF1744);
        Color flameColor = new Color(0xFF6D00);
        Color flameBright = new Color(0xFFAB00);

        // Dark handle
        drawHandle(img, 9, 0, 27, darkMetal);
        for (int y = 1; y < 27; y += 3) {
            setPixel(img, 10, y, bloodRed);
        }

        // Fiery blade
        for (int i = 0; i < 14; i++) {
            int y = 6 + i;
            int xOff = (int)(11 * Math.sin(i * Math.PI / 16));
            int x = 14 + xOff;
            for (int w = -3; w <= 1; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            setPixel(img, x + 1, y, bladeEdge);
        }

        // Flames on blade
        setPixel(img, 17, 4, flameColor);
        setPixel(img, 19, 3, flameBright);
        setPixel(img, 21, 5, flameColor);
        setPixel(img, 16, 1, flameBright);
        setPixel(img, 22, 2, new Color(0xFF3D00));

        // Fire particles
        setPixel(img, 24, 4, flameBright);
        setPixel(img, 26, 2, flameColor);
        setPixel(img, 20, 0, flameBright);
        setPixel(img, 18, -1, new Color(0xFF6D00));

        // Handle band
        fill(img, 7, 22, 11, 24, bloodRed);
        setPixel(img, 6, 23, new Color(0x4A0000));

        save(img, dir, "infernal_scythe");
    }

    private static void generateVoid(File dir) throws IOException {
        BufferedImage img = createImage();

        Color voidBlack = new Color(0x0D0D1A);
        Color purple = new Color(0x6A1B9A);
        Color bladeColor = new Color(0x4A148C);
        Color bladeEdge = new Color(0x7B1FA2);
        Color glow = new Color(0xCE93D8);
        Color swirlColor = new Color(0xE040FB);

        // Dark void handle
        drawHandle(img, 9, 0, 27, voidBlack);
        for (int y = 1; y < 27; y += 2) {
            setPixel(img, 10, y, purple);
        }

        // Purple glow at top
        fill(img, 8, 0, 12, 4, new Color(0x7B1FA2));
        setPixel(img, 10, -1, glow);

        // Void blade (curved, dark with purple edge)
        for (int i = 0; i < 14; i++) {
            int y = 6 + i;
            int xOff = (int)(12 * Math.sin(i * Math.PI / 16));
            int x = 14 + xOff;
            for (int w = -2; w <= 2; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            setPixel(img, x + 2, y, bladeEdge);
        }

        // Void swirl particles
        setPixel(img, 18, 3, swirlColor);
        setPixel(img, 22, 5, glow);
        setPixel(img, 16, 1, swirlColor);
        setPixel(img, 24, 3, glow);
        setPixel(img, 20, 7, new Color(0x7C4DFF));

        // Portal swirls
        for (int i = 0; i < 8; i++) {
            int angle = i * 45;
            double rad = Math.toRadians(angle);
            int px = 10 + (int)(4 * Math.cos(rad));
            int py = 14 + (int)(3 * Math.sin(rad));
            setPixel(img, px, py, new Color(0x9C27B0));
        }

        // Eye of void
        setPixel(img, 10, 15, new Color(0xE040FB));
        setPixel(img, 10, 16, new Color(0xF3E5F5));

        save(img, dir, "void_scythe");
    }

    private static void generateSoul(File dir) throws IOException {
        BufferedImage img = createImage();

        Color darkPink = new Color(0x4A0024);
        Color magenta = new Color(0xAD1457);
        Color bladeColor = new Color(0x880E4F);
        Color bladeEdge = new Color(0xD81B60);
        Color soulColor = new Color(0xF48FB1);
        Color soulBright = new Color(0xFCE4EC);

        // Dark pink handle
        drawHandle(img, 9, 0, 27, darkPink);
        for (int y = 1; y < 27; y += 3) {
            setPixel(img, 10, y, magenta);
        }

        // Soul orb at top
        fill(img, 8, 0, 12, 5, soulColor);
        fill(img, 9, -1, 11, 5, soulBright);
        setPixel(img, 10, 2, new Color(0xFF80AB));

        // Blade - deep magenta
        for (int i = 0; i < 13; i++) {
            int y = 7 + i;
            int xOff = (int)(10 * Math.sin(i * Math.PI / 15));
            int x = 13 + xOff;
            for (int w = -2; w <= 1; w++) {
                setPixel(img, x + w, y, bladeColor);
            }
            setPixel(img, x + 1, y, bladeEdge);
        }

        // Soul particles floating up
        setPixel(img, 16, 3, soulBright);
        setPixel(img, 19, 2, soulColor);
        setPixel(img, 22, 4, soulBright);
        setPixel(img, 25, 1, soulColor);
        setPixel(img, 14, 0, soulBright);
        setPixel(img, 27, 3, new Color(0xF8BBD0));

        // Soul wisps
        setPixel(img, 18, 8, soulColor);
        setPixel(img, 20, 11, soulBright);
        setPixel(img, 22, 9, soulColor);

        // Ghostly trail
        for (int i = 0; i < 4; i++) {
            setPixel(img, 15 + i * 3, 18 + i, new Color(soulColor.getRed(), soulColor.getGreen(), soulColor.getBlue(), 100));
        }

        save(img, dir, "soul_scythe");
    }
}
