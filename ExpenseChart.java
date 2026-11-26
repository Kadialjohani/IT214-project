import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class ExpenseChart extends JPanel {

    private static final String[] LABELS = {"Food", "Shopping", "Transport"};
    private static final Color[] COLORS = {
        new Color(255, 59, 48),
        new Color(0, 122, 255),
        new Color(76, 217, 100)
    };

    private final double[] values;

    public ExpenseChart(double food, double shopping, double transport) {
        this.values = new double[] {food, shopping, transport};
        setBackground(Color.WHITE);
    }

    public static void showChart(double food, double shopping, double transport) {
        JFrame frame = new JFrame("Expense Chart");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.add(new ExpenseChart(food, shopping, transport));
        frame.setSize(400, 300);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        String title = "Expenses by Category";
        g.drawString(title, (width - g.getFontMetrics().stringWidth(title)) / 2, 40);

        int marginX = 20;
        int baselineY = height - 40;
        int maxBarHeight = baselineY - 85;
        int slotWidth = (width - 2 * marginX) / values.length;
        int barWidth = 55;

        double max = 0;
        for (double v : values) {
            if (v > max) {
                max = v;
            }
        }
        if (max <= 0) {
            max = 1;
        }

        g.setColor(Color.BLACK);
        g.drawLine(marginX, baselineY, width - marginX, baselineY);

        for (int i = 0; i < values.length; i++) {
            int barHeight = (int) Math.round(values[i] / max * maxBarHeight);
            int centerX = marginX + slotWidth * i + slotWidth / 2;
            int x = centerX - barWidth / 2;
            int y = baselineY - barHeight;

            g.setColor(COLORS[i]);
            g.fillRect(x, y, barWidth, barHeight);

            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.BOLD, 12));
            String valueText = String.valueOf(values[i]);
            g.drawString(valueText, centerX - g.getFontMetrics().stringWidth(valueText) / 2, y - 6);

            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString(LABELS[i], centerX - g.getFontMetrics().stringWidth(LABELS[i]) / 2, baselineY + 22);
        }
    }
}