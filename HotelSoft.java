/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hotelsoft;

/**
 *
 * @author prasa
 */import javax.swing.*;


import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import javax.swing.plaf.basic.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.List;
import java.util.stream.*;

// ============================================================
//  HOTEL AUTOMATION SOFTWARE — Single File
//  Run: javac HotelSoft.java && java HotelSoft
//  Or open in NetBeans as a single-file Java project
// ============================================================

public class HotelSoft {

    // ── THEME COLOURS ────────────────────────────────────────
    static final Color BG_DARK      = new Color(15, 23, 42);
    static final Color BG_CARD      = new Color(30, 41, 59);
    static final Color BG_SIDEBAR   = new Color(20, 30, 50);
    static final Color ACCENT       = new Color(99, 102, 241);
    static final Color ACCENT_HOVER = new Color(129, 140, 248);
    static final Color ACCENT_GREEN = new Color(16, 185, 129);
    static final Color ACCENT_RED   = new Color(239, 68, 68);
    static final Color ACCENT_AMBER = new Color(245, 158, 11);
    static final Color ACCENT_GOLD  = new Color(251, 191, 36);
    static final Color TEXT_PRIMARY = new Color(241, 245, 249);
    static final Color TEXT_MUTED   = new Color(148, 163, 184);
    static final Color BORDER_COLOR = new Color(51, 65, 85);

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            applyGlobalDefaults();
            new LoginFrame().setVisible(true);
        });
    }

    static void applyGlobalDefaults() {
        UIManager.put("Panel.background",           BG_DARK);
        UIManager.put("OptionPane.background",       BG_CARD);
        UIManager.put("OptionPane.messageForeground",TEXT_PRIMARY);
        UIManager.put("Button.background",           ACCENT);
        UIManager.put("Button.foreground",           Color.WHITE);
        UIManager.put("TextField.background",        new Color(51, 65, 85));
        UIManager.put("TextField.foreground",        TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground",   TEXT_PRIMARY);
        UIManager.put("ComboBox.background",         new Color(51, 65, 85));
        UIManager.put("ComboBox.foreground",         TEXT_PRIMARY);
        UIManager.put("Label.foreground",            TEXT_PRIMARY);
        UIManager.put("TabbedPane.background",       BG_DARK);
        UIManager.put("TabbedPane.foreground",       TEXT_PRIMARY);
        UIManager.put("ScrollPane.background",       BG_CARD);
        UIManager.put("Viewport.background",         BG_CARD);
        UIManager.put("Table.background",            BG_CARD);
        UIManager.put("Table.foreground",            TEXT_PRIMARY);
        UIManager.put("Table.gridColor",             BORDER_COLOR);
        UIManager.put("TableHeader.background",      BG_SIDEBAR);
        UIManager.put("TableHeader.foreground",      ACCENT_GOLD);
        UIManager.put("Table.selectionBackground",   ACCENT);
        UIManager.put("Table.selectionForeground",   Color.WHITE);
        UIManager.put("TextArea.background",         new Color(15, 23, 42));
        UIManager.put("TextArea.foreground",         new Color(163, 230, 53));
        UIManager.put("ProgressBar.background",      BORDER_COLOR);
        UIManager.put("ProgressBar.foreground",      ACCENT_GREEN);
        UIManager.put("Spinner.background",          new Color(51, 65, 85));
        UIManager.put("Spinner.foreground",          TEXT_PRIMARY);
    }

    // ── UTILITY ──────────────────────────────────────────────
    static JButton makeBtn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        b.addMouseListener(new MouseAdapter() {
            final Color orig = bg;
            public void mouseEntered(MouseEvent e) { b.setBackground(orig.brighter()); }
            public void mouseExited (MouseEvent e) { b.setBackground(orig); }
        });
        return b;
    }

    static JTextField darkField(int cols) {
        JTextField f = new JTextField(cols);
        f.setBackground(new Color(51, 65, 85));
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(TEXT_PRIMARY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }

    static JPasswordField darkPass(int cols) {
        JPasswordField f = new JPasswordField(cols);
        f.setBackground(new Color(51, 65, 85));
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(TEXT_PRIMARY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }

    static JLabel heading(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        l.setForeground(ACCENT_GOLD);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        return l;
    }

    static JLabel lbl(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT_MUTED);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return l;
    }

    static JPanel card(String title) {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(BG_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        if (!title.isEmpty()) {
            JLabel t = new JLabel(title);
            t.setFont(new Font("SansSerif", Font.BOLD, 13));
            t.setForeground(ACCENT_GOLD);
            t.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
            p.add(t, BorderLayout.NORTH);
        }
        return p;
    }

    static JScrollPane darkScroll(Component c) {
        JScrollPane s = new JScrollPane(c);
        s.setBackground(BG_CARD);
        s.getViewport().setBackground(BG_CARD);
        s.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return s;
    }

    static JTextArea monoArea() {
        JTextArea a = new JTextArea();
        a.setFont(new Font("Monospaced", Font.PLAIN, 12));
        a.setBackground(new Color(10, 15, 30));
        a.setForeground(new Color(163, 230, 53));
        a.setCaretColor(ACCENT_GREEN);
        a.setEditable(false);
        a.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return a;
    }

    static JComboBox<String> darkCombo(String[] items) {
        JComboBox<String> c = new JComboBox<>(items);
        c.setBackground(new Color(51, 65, 85));
        c.setForeground(TEXT_PRIMARY);
        c.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return c;
    }

    // ════════════════════════════════════════════════════════
    //  MODELS
    // ════════════════════════════════════════════════════════

    static class Room {
        String roomID, roomType, category, status;
        double tariff;
        Room(String id, String type, String cat, double tariff) {
            this.roomID = id; this.roomType = type;
            this.category = cat; this.tariff = tariff;
            this.status = "Available";
        }
        boolean isAvailable()        { return "Available".equals(status); }
        void markOccupied()          { status = "Occupied"; }
        void markAvailable()         { status = "Available"; }
        void updateTariff(double t)  { tariff = t; }
    }

    static class Guest {
        static int counter = 1;
        static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMdd");
        String guestID, tokenNumber, name, contact, roomID, freqGuestID;
        double advancePaid;
        LocalDateTime arrivalTime, departureTime;

        Guest(String name, String contact, double advance) {
            this.guestID     = "G" + String.format("%04d", counter);
            this.tokenNumber = "HAS-" + LocalDateTime.now().format(FMT) + "-" + String.format("%04d", counter);
            this.name = name; this.contact = contact;
            this.advancePaid = advance;
            this.arrivalTime = LocalDateTime.now();
            counter++;
        }
        void checkOut() { departureTime = LocalDateTime.now(); }
        int getStayNights() {
            if (departureTime == null) return 1;
            long h = Duration.between(arrivalTime, departureTime).toHours();
            return (int) Math.max(1, Math.ceil(h / 24.0));
        }
    }

    static class CateringOrder {
        static int counter = 1;
        String orderID, tokenNumber, foodItem;
        int quantity;
        double unitPrice;
        LocalDateTime orderTime;
        CateringOrder(String token, String item, int qty, double price) {
            this.orderID = "ORD-" + String.format("%04d", counter++);
            this.tokenNumber = token; this.foodItem = item;
            this.quantity = qty; this.unitPrice = price;
            this.orderTime = LocalDateTime.now();
        }
        double total() { return quantity * unitPrice; }
    }

    static class FrequentGuest {
        static int counter = 1;
        String freqID, guestName, contact, tier;
        double discount;
        FrequentGuest(String name, String contact, String tier) {
            this.freqID = "FG-" + String.format("%04d", counter++);
            this.guestName = name; this.contact = contact;
            setTier(tier);
        }
        void setTier(String t) {
            tier = t;
            discount = "Silver".equals(t) ? 5 : "Gold".equals(t) ? 10 : "Platinum".equals(t) ? 15 : 0;
        }
    }

    static class Bill {
        static int counter = 1;
        String billID, guestID;
        double roomCharges, cateringCharges, discount, advancePaid, balanceDue;
        Bill(String guestID) {
            this.billID = "BILL-" + String.format("%04d", counter++);
            this.guestID = guestID;
        }
        void compute(double rc, double cc, double adv, double pct) {
            roomCharges = rc; cateringCharges = cc; advancePaid = adv;
            discount    = (rc + cc) * pct / 100.0;
            balanceDue  = rc + cc - discount - adv;
        }
        String receipt(Guest g, Room r) {
            return String.format(
                "╔══════════════════════════════════════════╗%n" +
                "║       THE GRAND PALACE HOTEL             ║%n" +
                "║         GUEST BILLING RECEIPT            ║%n" +
                "╠══════════════════════════════════════════╣%n" +
                "  Bill ID      : %-26s%n" +
                "  Token No     : %-26s%n" +
                "  Guest Name   : %-26s%n" +
                "  Room         : %s (%s %s)%n" +
                "  Tariff/Night : INR %-20.2f%n" +
                "  Stay         : %d night(s)%n" +
                "──────────────────────────────────────────%n" +
                "  Room Charges     : INR %,14.2f%n" +
                "  Catering Charges : INR %,14.2f%n" +
                "  Sub Total        : INR %,14.2f%n" +
                "  Loyalty Discount : INR %,14.2f%n" +
                "  Advance Paid     : INR %,14.2f%n" +
                "──────────────────────────────────────────%n" +
                "  BALANCE DUE      : INR %,14.2f%n" +
                "╚══════════════════════════════════════════╝%n" +
                "    Thank you for staying with us!%n",
                billID, g.tokenNumber, g.name,
                r.roomID, r.roomType, r.category,
                r.tariff, g.getStayNights(),
                roomCharges, cateringCharges,
                roomCharges + cateringCharges,
                discount, advancePaid, balanceDue);
        }
    }

    // ════════════════════════════════════════════════════════
    //  DATA STORE  (in-memory singleton)
    // ════════════════════════════════════════════════════════

    static class DataStore {
        private static DataStore instance;
        final List<Room>          rooms      = new ArrayList<>();
        final List<Guest>         guests     = new ArrayList<>();
        final List<CateringOrder> orders     = new ArrayList<>();
        final List<FrequentGuest> freqGuests = new ArrayList<>();
        final List<Bill>          bills      = new ArrayList<>();

        private DataStore() {
            rooms.add(new Room("101","Single","Non-AC",2000));
            rooms.add(new Room("102","Single","Non-AC",2000));
            rooms.add(new Room("103","Single","AC",    3500));
            rooms.add(new Room("104","Single","AC",    3500));
            rooms.add(new Room("201","Double","Non-AC",3500));
            rooms.add(new Room("202","Double","Non-AC",3500));
            rooms.add(new Room("203","Double","AC",    5500));
            rooms.add(new Room("204","Double","AC",    5500));
            rooms.add(new Room("301","Double","AC",    5500));
            rooms.add(new Room("302","Single","AC",    3500));
        }
        static DataStore get() { if (instance==null) instance=new DataStore(); return instance; }

        List<Room> availableRooms(String type, String cat) {
            return rooms.stream()
                .filter(r -> r.isAvailable()
                    && (type.isEmpty() || r.roomType.equalsIgnoreCase(type))
                    && (cat.isEmpty()  || r.category.equalsIgnoreCase(cat)))
                .collect(Collectors.toList());
        }
        Room roomByID(String id) { return rooms.stream().filter(r->r.roomID.equals(id)).findFirst().orElse(null); }
        Guest guestByToken(String t) { return guests.stream().filter(g->g.tokenNumber.equals(t)).findFirst().orElse(null); }
        FrequentGuest freqByContact(String c) { return freqGuests.stream().filter(f->f.contact.equals(c)).findFirst().orElse(null); }
        double cateringTotal(String token) { return orders.stream().filter(o->o.tokenNumber.equals(token)).mapToDouble(CateringOrder::total).sum(); }
        double occupancyRate() { return rooms.isEmpty()?0: rooms.stream().filter(r->"Occupied".equals(r.status)).count()*100.0/rooms.size(); }
        void updateTariff(String type, String cat, double pct) {
            rooms.stream().filter(r->r.roomType.equalsIgnoreCase(type)&&r.category.equalsIgnoreCase(cat))
                 .forEach(r->r.updateTariff(r.tariff*(1+pct/100.0)));
        }
    }

    // ════════════════════════════════════════════════════════
    //  LOGIN FRAME
    // ════════════════════════════════════════════════════════

    static class LoginFrame extends JFrame {
        static final Map<String,String[]> CREDS = new LinkedHashMap<>();
        static {
            CREDS.put("receptionist", new String[]{"rec123",  "Receptionist"});
            CREDS.put("manager",      new String[]{"mgr123",  "Manager"});
            CREDS.put("catering",     new String[]{"cat123",  "Catering Manager"});
            CREDS.put("admin",        new String[]{"adm123",  "System Admin"});
        }
        JComboBox<String> roleBox;
        JTextField        userField;
        JPasswordField    passField;

        LoginFrame() {
            setTitle("HotelSoft — Login");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(460, 540);
            setLocationRelativeTo(null);
            setResizable(false);
            getContentPane().setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            JPanel root = new JPanel(new GridBagLayout());
            root.setBackground(BG_DARK);

            // ── Logo panel ──
            JPanel logo = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    int cx = getWidth()/2, cy = 54;
                    // outer ring
                    g2.setColor(ACCENT);
                    g2.setStroke(new BasicStroke(2));
                    g2.drawOval(cx-38, cy-38, 76, 76);
                    // crown points
                    g2.setColor(ACCENT_GOLD);
                    g2.fillPolygon(new int[]{cx-20,cx,cx+20,cx+32,cx-32},
                                   new int[]{cy-10,cy-30,cy-10,cy+10,cy+10}, 5);
                    g2.setColor(BG_DARK);
                    g2.fillOval(cx-14, cy-6, 28, 28);
                    g2.setColor(ACCENT_GOLD);
                    g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                    g2.drawString("GP", cx-9, cy+12);
                }
            };
            logo.setPreferredSize(new Dimension(100, 110));
            logo.setBackground(BG_DARK);

            JLabel title = new JLabel("THE GRAND PALACE", SwingConstants.CENTER);
            title.setFont(new Font("SansSerif", Font.BOLD, 22));
            title.setForeground(ACCENT_GOLD);

            JLabel sub = new JLabel("Hotel Automation Software", SwingConstants.CENTER);
            sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
            sub.setForeground(TEXT_MUTED);

            // ── Form card ──
            JPanel form = new JPanel(new GridBagLayout());
            form.setBackground(BG_CARD);
            form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(24, 32, 24, 32)));

            GridBagConstraints fc = new GridBagConstraints();
            fc.fill = GridBagConstraints.HORIZONTAL;
            fc.insets = new Insets(6, 0, 6, 0);

            JLabel signIn = new JLabel("Sign In");
            signIn.setFont(new Font("SansSerif", Font.BOLD, 16));
            signIn.setForeground(TEXT_PRIMARY);

            roleBox   = darkCombo(CREDS.keySet().toArray(new String[0]));
            userField = darkField(22);
            passField = darkPass(22);

            JButton loginBtn = makeBtn("  Sign In  ", ACCENT);
            loginBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
            loginBtn.addActionListener(e -> doLogin());
            passField.addActionListener(e -> doLogin());

            fc.gridx=0; fc.gridy=0; fc.gridwidth=2; form.add(signIn, fc);
            fc.gridy=1; form.add(Box.createVerticalStrut(4), fc);
            fc.gridy=2; fc.gridwidth=1; form.add(lbl("Role"), fc);
            fc.gridy=3; form.add(roleBox, fc);
            fc.gridy=4; form.add(lbl("Username"), fc);
            fc.gridy=5; form.add(userField, fc);
            fc.gridy=6; form.add(lbl("Password"), fc);
            fc.gridy=7; form.add(passField, fc);
            fc.gridy=8; fc.insets=new Insets(16,0,0,0); form.add(loginBtn, fc);

            // hint
            JPanel hintBox = new JPanel(new GridLayout(5,1,0,2));
            hintBox.setBackground(new Color(30,40,60));
            hintBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(8,14,8,14)));
            hintBox.add(hintLbl("Default credentials:"));
            hintBox.add(hintLbl("receptionist / rec123"));
            hintBox.add(hintLbl("manager      / mgr123"));
            hintBox.add(hintLbl("catering     / cat123"));
            hintBox.add(hintLbl("admin        / adm123"));

            GridBagConstraints rc = new GridBagConstraints();
            rc.fill = GridBagConstraints.HORIZONTAL;
            rc.insets = new Insets(0,40,0,40);
            rc.gridx=0; rc.gridy=0; root.add(logo, rc);
            rc.gridy=1; root.add(title, rc);
            rc.gridy=2; root.add(sub, rc);
            rc.gridy=3; rc.insets=new Insets(16,40,8,40); root.add(form, rc);
            rc.gridy=4; rc.insets=new Insets(8,40,16,40); root.add(hintBox, rc);

            add(root);
        }

        JLabel hintLbl(String t) {
            JLabel l = new JLabel(t);
            l.setFont(new Font("Monospaced", Font.PLAIN, 11));
            l.setForeground(TEXT_MUTED);
            return l;
        }

        void doLogin() {
            String role = (String) roleBox.getSelectedItem();
            String pass = new String(passField.getPassword());
            String[] c  = CREDS.get(role);
            if (c == null || !c[0].equals(pass)) {
                shake(this);
                JOptionPane.showMessageDialog(this,
                    "Wrong password for \"" + role + "\".\nHint: " + (c!=null?c[0]:"?"),
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
                return;
            }
            dispose();
            new Dashboard(c[1]).setVisible(true);
        }

        static void shake(JFrame f) {
            Point orig = f.getLocation();
            javax.swing.Timer t = new javax.swing.Timer(30, null);
            int[] tick = {0};
            int[] dx   = {10,-10,8,-8,6,-6,3,-3,0};
            t.addActionListener(e -> {
                if (tick[0] < dx.length) {
                    f.setLocation(orig.x + dx[tick[0]++], orig.y);
                } else { t.stop(); f.setLocation(orig); }
            });
            t.start();
        }
    }

    // ════════════════════════════════════════════════════════
    //  MAIN DASHBOARD
    // ════════════════════════════════════════════════════════

    static class Dashboard extends JFrame {
        final String role;
        JPanel contentArea;
        JPanel sidebarPanel;

        Dashboard(String role) {
            this.role = role;
            setTitle("HotelSoft — " + role);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(1100, 700);
            setLocationRelativeTo(null);
            setMinimumSize(new Dimension(900, 600));
            getContentPane().setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            setLayout(new BorderLayout());
            add(buildHeader(),  BorderLayout.NORTH);
            add(buildSidebar(), BorderLayout.WEST);
            contentArea = new JPanel(new BorderLayout());
            contentArea.setBackground(BG_DARK);
            contentArea.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
            add(contentArea, BorderLayout.CENTER);
            showPanel(defaultPanel());
        }

        JPanel buildHeader() {
            JPanel h = new JPanel(new BorderLayout());
            h.setBackground(BG_SIDEBAR);
            h.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0,0,1,0,BORDER_COLOR),
                BorderFactory.createEmptyBorder(10,20,10,20)));
            JLabel brand = new JLabel("  THE GRAND PALACE  ·  HotelSoft");
            brand.setFont(new Font("SansSerif", Font.BOLD, 15));
            brand.setForeground(ACCENT_GOLD);
            JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
            right.setOpaque(false);
            JLabel roleTag = new JLabel("  " + role + "  ");
            roleTag.setFont(new Font("SansSerif", Font.BOLD, 11));
            roleTag.setForeground(ACCENT_GOLD);
            roleTag.setBackground(new Color(50,40,10));
            roleTag.setOpaque(true);
            roleTag.setBorder(BorderFactory.createLineBorder(ACCENT_AMBER));
            JButton logout = makeBtn("Logout", new Color(80,30,30));
            logout.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });
            right.add(roleTag); right.add(logout);
            h.add(brand, BorderLayout.WEST);
            h.add(right, BorderLayout.EAST);
            return h;
        }

        JPanel buildSidebar() {
            JPanel sb = new JPanel();
            sb.setLayout(new BoxLayout(sb, BoxLayout.Y_AXIS));
            sb.setBackground(BG_SIDEBAR);
            sb.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0,0,0,1,BORDER_COLOR),
                BorderFactory.createEmptyBorder(16,0,16,0)));
            sb.setPreferredSize(new Dimension(200, 0));

            List<String[]> items = getMenuItems();
            for (String[] item : items) {
                sb.add(sidebarBtn(item[0], item[1]));
                sb.add(Box.createVerticalStrut(2));
            }
            sb.add(Box.createVerticalGlue());
            return sb;
        }

        JButton sidebarBtn(String icon, String label) {
            JButton b = new JButton(icon + "  " + label);
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setFont(new Font("SansSerif", Font.PLAIN, 13));
            b.setForeground(TEXT_MUTED);
            b.setBackground(BG_SIDEBAR);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            b.setMaximumSize(new Dimension(200, 44));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    b.setBackground(new Color(40,50,80));
                    b.setForeground(TEXT_PRIMARY);
                }
                public void mouseExited(MouseEvent e) {
                    b.setBackground(BG_SIDEBAR);
                    b.setForeground(TEXT_MUTED);
                }
            });
            b.addActionListener(e -> {
                showPanel(panelFor(label));
                b.setForeground(ACCENT_GOLD);
                b.setBackground(new Color(40,50,80));
            });
            return b;
        }

        List<String[]> getMenuItems() {
            List<String[]> m = new ArrayList<>();
            m.add(new String[]{"◉", "Dashboard"});
            if (isRole("Receptionist","System Admin")) m.add(new String[]{"✦","Check-In"});
            if (isRole("Receptionist","System Admin")) m.add(new String[]{"✧","Check-Out"});
            if (isRole("Receptionist","System Admin")) m.add(new String[]{"▦","Room Status"});
            if (isRole("Catering Manager","System Admin")) m.add(new String[]{"♨","Catering Entry"});
            if (isRole("Catering Manager","System Admin")) m.add(new String[]{"≡","Orders View"});
            if (isRole("Manager","System Admin")) m.add(new String[]{"▲","Occupancy Report"});
            if (isRole("Manager","System Admin")) m.add(new String[]{"◈","Tariff Management"});
            if (isRole("System Admin")) m.add(new String[]{"❖","Loyalty Program"});
            if (isRole("System Admin")) m.add(new String[]{"⊞","All Guests"});
            return m;
        }

        boolean isRole(String... allowed) {
            for (String a : allowed) if (a.equals(role)) return true;
            return false;
        }

        JPanel defaultPanel() { return new HomePanel(role); }

        JPanel panelFor(String label) {
            switch(label) {
                case "Check-In":        return new CheckInPanel();
                case "Check-Out":       return new CheckOutPanel();
                case "Room Status":     return new RoomStatusPanel();
                case "Catering Entry":  return new CateringPanel();
                case "Orders View":     return new OrdersViewPanel();
                case "Occupancy Report":return new OccupancyPanel();
                case "Tariff Management":return new TariffPanel();
                case "Loyalty Program": return new LoyaltyPanel();
                case "All Guests":      return new GuestsPanel();
                default:                return new HomePanel(role);
            }
        }

        void showPanel(JPanel p) {
            contentArea.removeAll();
            contentArea.add(p, BorderLayout.CENTER);
            contentArea.revalidate();
            contentArea.repaint();
        }
    }

    // ════════════════════════════════════════════════════════
    //  HOME / DASHBOARD PANEL
    // ════════════════════════════════════════════════════════

    static class HomePanel extends JPanel {
        HomePanel(String role) {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            DataStore ds = DataStore.get();

            JLabel welcome = new JLabel("Welcome back, " + role);
            welcome.setFont(new Font("SansSerif", Font.BOLD, 22));
            welcome.setForeground(TEXT_PRIMARY);
            welcome.setBorder(BorderFactory.createEmptyBorder(0,0,4,0));

            JLabel sub = new JLabel("Hotel Automation Software — Live Dashboard");
            sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
            sub.setForeground(TEXT_MUTED);

            JPanel topText = new JPanel(new BorderLayout());
            topText.setOpaque(false);
            topText.add(welcome, BorderLayout.NORTH);
            topText.add(sub, BorderLayout.SOUTH);

            // Stats cards
            JPanel stats = new JPanel(new GridLayout(1, 4, 16, 0));
            stats.setOpaque(false);

            long total    = ds.rooms.size();
            long occupied = ds.rooms.stream().filter(r->"Occupied".equals(r.status)).count();
            long avail    = total - occupied;
            long guests   = ds.guests.size();

            stats.add(statCard("Total Rooms",   String.valueOf(total),   ACCENT));
            stats.add(statCard("Occupied",      String.valueOf(occupied), ACCENT_RED));
            stats.add(statCard("Available",     String.valueOf(avail),    ACCENT_GREEN));
            stats.add(statCard("Total Guests",  String.valueOf(guests),   ACCENT_AMBER));

            // Occupancy bar
            JPanel occCard = card("Occupancy Rate");
            double rate = ds.occupancyRate();
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue((int) rate);
            bar.setString(String.format("%.1f%%", rate));
            bar.setStringPainted(true);
            bar.setFont(new Font("SansSerif", Font.BOLD, 13));
            bar.setPreferredSize(new Dimension(0, 32));
            bar.setForeground(rate>80?ACCENT_RED : rate>50?ACCENT_AMBER : ACCENT_GREEN);
            bar.setBackground(BORDER_COLOR);
            occCard.add(bar, BorderLayout.CENTER);

            // Room list mini
            JPanel roomCard = card("Room Quick View");
            String[] cols = {"Room","Type","Category","Tariff","Status"};
            DefaultTableModel m = new DefaultTableModel(cols, 0) {
                public boolean isCellEditable(int r, int c){ return false; }
            };
            for (Room r : ds.rooms) {
                m.addRow(new Object[]{r.roomID, r.roomType, r.category,
                    String.format("₹%.0f", r.tariff), r.status});
            }
            JTable tbl = styledTable(m);
            tbl.getColumnModel().getColumn(4).setCellRenderer(statusRenderer());
            roomCard.add(darkScroll(tbl), BorderLayout.CENTER);

            JPanel top2 = new JPanel(new BorderLayout(16,16));
            top2.setOpaque(false);
            top2.add(stats, BorderLayout.NORTH);
            top2.add(occCard, BorderLayout.CENTER);

            add(topText, BorderLayout.NORTH);
            add(top2, BorderLayout.CENTER);
            add(roomCard, BorderLayout.SOUTH);
        }

        JPanel statCard(String title, String value, Color accent) {
            JPanel p = new JPanel(new BorderLayout(4,4));
            p.setBackground(BG_CARD);
            p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accent, 1),
                BorderFactory.createEmptyBorder(16,16,16,16)));
            JLabel val = new JLabel(value);
            val.setFont(new Font("SansSerif", Font.BOLD, 32));
            val.setForeground(accent);
            JLabel ttl = new JLabel(title);
            ttl.setFont(new Font("SansSerif", Font.PLAIN, 12));
            ttl.setForeground(TEXT_MUTED);
            p.add(val, BorderLayout.CENTER);
            p.add(ttl, BorderLayout.SOUTH);
            return p;
        }
    }

    // ════════════════════════════════════════════════════════
    //  CHECK-IN PANEL
    // ════════════════════════════════════════════════════════

    static class CheckInPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JTextField nameF, contactF, advanceF;
        JComboBox<String> typeBox, catBox;
        JTextArea resultArea;

        CheckInPanel() {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            setBorder(BorderFactory.createEmptyBorder(0,0,0,0));
            buildUI();
        }

        void buildUI() {
            add(heading("Guest Check-In & Room Allocation"), BorderLayout.NORTH);

            JPanel form = card("Guest Details");
            JPanel grid = new JPanel(new GridBagLayout());
            grid.setBackground(BG_CARD);
            GridBagConstraints c = new GridBagConstraints();
            c.fill=GridBagConstraints.HORIZONTAL; c.insets=new Insets(6,6,6,6);

            nameF    = darkField(22);
            contactF = darkField(22);
            advanceF = darkField(22); advanceF.setText("0");
            typeBox  = darkCombo(new String[]{"Any","Single","Double"});
            catBox   = darkCombo(new String[]{"Any","AC","Non-AC"});

            row(grid,c,0,"Full Name *",         nameF);
            row(grid,c,1,"Contact Number *",    contactF);
            row(grid,c,2,"Advance Paid (₹)",    advanceF);
            row(grid,c,3,"Preferred Room Type", typeBox);
            row(grid,c,4,"Preferred Category",  catBox);

            JButton btn = makeBtn("  Check In & Allocate Room  ", ACCENT_GREEN);
            btn.addActionListener(e -> doCheckIn());
            c.gridx=0;c.gridy=5;c.gridwidth=2;c.insets=new Insets(16,6,6,6);
            grid.add(btn, c);
            form.add(grid, BorderLayout.CENTER);

            resultArea = monoArea();
            resultArea.setText("Result will appear here after check-in...");
            JPanel resCard = card("Check-In Result / Token");
            resCard.add(darkScroll(resultArea), BorderLayout.CENTER);

            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, resCard);
            split.setDividerLocation(340);
            split.setBackground(BG_DARK);
            split.setBorder(null);
            add(split, BorderLayout.CENTER);
        }

        void row(JPanel p, GridBagConstraints c, int y, String label, JComponent field) {
            c.gridx=0;c.gridy=y;c.gridwidth=1;c.weightx=0.35; p.add(lbl(label),c);
            c.gridx=1;c.weightx=0.65; p.add(field,c);
        }

        void doCheckIn() {
            String name    = nameF.getText().trim();
            String contact = contactF.getText().trim();
            if (name.isEmpty()||contact.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Name and Contact are required.","Error",JOptionPane.ERROR_MESSAGE); return;
            }
            double adv=0;
            try { adv = Double.parseDouble(advanceF.getText().trim()); } catch(Exception ignored){}
            String type = "Any".equals(typeBox.getSelectedItem()) ? "" : (String)typeBox.getSelectedItem();
            String cat  = "Any".equals(catBox.getSelectedItem())  ? "" : (String)catBox.getSelectedItem();

            List<Room> avail = ds.availableRooms(type, cat);
            if (avail.isEmpty()) {
                resultArea.setText(
                    "╔══════════════════════════════════╗\n" +
                    "║         APOLOGY MESSAGE          ║\n" +
                    "╚══════════════════════════════════╝\n\n" +
                    "Dear " + name + ",\n\n" +
                    "We are sorry to inform you that no\n" +
                    "rooms matching your preference are\n" +
                    "currently available.\n\n" +
                    "Preference: " + (type.isEmpty()?"Any":type) + " / " + (cat.isEmpty()?"Any":cat) + "\n\n" +
                    "Please try a different type or\n" +
                    "check back shortly.\n\n" +
                    "We apologize for the inconvenience.\n" +
                    "           — The Grand Palace");
                return;
            }
            Room room   = avail.get(0);
            Guest guest = new Guest(name, contact, adv);
            FrequentGuest fg = ds.freqByContact(contact);
            if (fg!=null) guest.freqGuestID = fg.freqID;
            guest.roomID = room.roomID;
            room.markOccupied();
            ds.guests.add(guest);

            StringBuilder sb = new StringBuilder();
            sb.append("╔══════════════════════════════════╗\n");
            sb.append("║      CHECK-IN SUCCESSFUL         ║\n");
            sb.append("╚══════════════════════════════════╝\n\n");
            sb.append(String.format("  Token Number : %s%n", guest.tokenNumber));
            sb.append(String.format("  Guest Name   : %s%n", guest.name));
            sb.append(String.format("  Room Allotted: %s (%s %s)%n", room.roomID, room.roomType, room.category));
            sb.append(String.format("  Tariff/Night : ₹%.2f%n", room.tariff));
            sb.append(String.format("  Advance Paid : ₹%.2f%n", adv));
            sb.append(String.format("  Check-In Time: %s%n", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm"))));
            if (fg!=null) sb.append(String.format("  Loyalty Tier : %s (%.0f%% discount)%n", fg.tier, fg.discount));
            sb.append("\n  Please keep your token safe.\n");
            resultArea.setText(sb.toString());
            nameF.setText(""); contactF.setText(""); advanceF.setText("0");
        }
    }

    // ════════════════════════════════════════════════════════
    //  CHECK-OUT PANEL
    // ════════════════════════════════════════════════════════

    static class CheckOutPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JTextField tokenF;
        JTextArea  billArea;

        CheckOutPanel() {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            add(heading("Guest Check-Out & Bill Generation"), BorderLayout.NORTH);

            JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT,10,8));
            topBar.setBackground(BG_CARD);
            topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(6,10,6,10)));
            tokenF = darkField(28);
            tokenF.setFont(new Font("Monospaced", Font.PLAIN, 13));
            tokenF.setToolTipText("Enter guest token e.g. HAS-20240101-0001");
            JButton genBtn = makeBtn("  Generate Bill  ", ACCENT_RED);
            genBtn.addActionListener(e -> generateBill());
            tokenF.addActionListener(e -> generateBill());
            topBar.add(lbl("Token Number:"));
            topBar.add(tokenF);
            topBar.add(genBtn);

            billArea = monoArea();
            billArea.setText("Enter a token number above and click Generate Bill...");
            JPanel billCard = card("Bill Receipt");
            billCard.add(darkScroll(billArea), BorderLayout.CENTER);

            add(topBar, BorderLayout.NORTH);
            add(billCard, BorderLayout.CENTER);
        }

        void generateBill() {
            String token = tokenF.getText().trim();
            if (token.isEmpty()) { JOptionPane.showMessageDialog(this,"Enter token.","Error",JOptionPane.ERROR_MESSAGE); return; }
            Guest guest = ds.guestByToken(token);
            if (guest==null||guest.roomID==null) {
                JOptionPane.showMessageDialog(this,"No active guest with token: "+token,"Not Found",JOptionPane.WARNING_MESSAGE); return;
            }
            Room room = ds.roomByID(guest.roomID);
            if (room==null) { JOptionPane.showMessageDialog(this,"Room data missing.","Error",JOptionPane.ERROR_MESSAGE); return; }

            guest.checkOut();
            int nights      = guest.getStayNights();
            double rc       = room.tariff * nights;
            double cc       = ds.cateringTotal(token);
            double discPct  = 0;
            if (guest.freqGuestID!=null) {
                for (FrequentGuest fg: ds.freqGuests)
                    if (fg.freqID.equals(guest.freqGuestID)) { discPct=fg.discount; break; }
            }
            Bill bill = new Bill(guest.guestID);
            bill.compute(rc, cc, guest.advancePaid, discPct);
            ds.bills.add(bill);
            room.markAvailable();
            billArea.setText(bill.receipt(guest, room));
            JOptionPane.showMessageDialog(this,
                "Checkout complete!\nBill: "+bill.billID+"\nBalance Due: ₹"+String.format("%,.2f",bill.balanceDue),
                "Checkout Successful", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ════════════════════════════════════════════════════════
    //  ROOM STATUS PANEL
    // ════════════════════════════════════════════════════════

    static class RoomStatusPanel extends JPanel {
        final DataStore ds = DataStore.get();
        DefaultTableModel model;

        RoomStatusPanel() {
            setLayout(new BorderLayout(12,12));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            JPanel top = new JPanel(new BorderLayout());
            top.setOpaque(false);
            top.add(heading("Real-Time Room Status"), BorderLayout.WEST);
            JButton ref = makeBtn("⟳ Refresh", ACCENT);
            ref.addActionListener(e->load());
            top.add(ref, BorderLayout.EAST);
            add(top, BorderLayout.NORTH);

            String[] cols = {"Room ID","Type","Category","Tariff (₹)","Status"};
            model = new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
            JTable tbl = styledTable(model);
            tbl.getColumnModel().getColumn(4).setCellRenderer(statusRenderer());
            add(darkScroll(tbl), BorderLayout.CENTER);
            load();
        }

        void load() {
            model.setRowCount(0);
            for (Room r : DataStore.get().rooms)
                model.addRow(new Object[]{r.roomID,r.roomType,r.category,String.format("%.2f",r.tariff),r.status});
        }
    }

    // ════════════════════════════════════════════════════════
    //  CATERING PANEL
    // ════════════════════════════════════════════════════════

    static class CateringPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JTextField tokenF, itemF, priceF;
        JSpinner   qtySpinner;
        JTextArea  log;

        CateringPanel() {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            add(heading("Catering Service Entry"), BorderLayout.NORTH);

            JPanel form = card("Food Order");
            JPanel grid = new JPanel(new GridBagLayout());
            grid.setBackground(BG_CARD);
            GridBagConstraints c = new GridBagConstraints();
            c.fill=GridBagConstraints.HORIZONTAL; c.insets=new Insets(6,6,6,6);

            tokenF = darkField(22);
            itemF  = darkField(22);
            priceF = darkField(22); priceF.setText("200");
            qtySpinner = new JSpinner(new SpinnerNumberModel(1,1,50,1));
            qtySpinner.setBackground(new Color(51,65,85));
            qtySpinner.setForeground(TEXT_PRIMARY);

            row(grid,c,0,"Guest Token *",     tokenF);
            row(grid,c,1,"Food Item *",       itemF);
            row(grid,c,2,"Quantity",          qtySpinner);
            row(grid,c,3,"Unit Price (₹) *",  priceF);

            JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
            btns.setOpaque(false);
            JButton valBtn = makeBtn("Validate Token", ACCENT_AMBER);
            JButton addBtn = makeBtn("  Add Order  ", ACCENT_GREEN);
            valBtn.addActionListener(e->validateToken());
            addBtn.addActionListener(e->addOrder());
            btns.add(valBtn); btns.add(addBtn);

            c.gridx=0;c.gridy=4;c.gridwidth=2;c.insets=new Insets(14,6,6,6);
            grid.add(btns, c);
            form.add(grid, BorderLayout.CENTER);

            log = monoArea();
            log.setText("Order log will appear here...\n");
            JPanel logCard = card("Order Log — Running Total");
            logCard.add(darkScroll(log), BorderLayout.CENTER);

            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, logCard);
            split.setDividerLocation(340);
            split.setBackground(BG_DARK); split.setBorder(null);
            add(split, BorderLayout.CENTER);
        }

        void row(JPanel p,GridBagConstraints c,int y,String label,JComponent field) {
            c.gridx=0;c.gridy=y;c.gridwidth=1;c.weightx=0.35; p.add(lbl(label),c);
            c.gridx=1;c.weightx=0.65; p.add(field,c);
        }

        void validateToken() {
            Guest g = ds.guestByToken(tokenF.getText().trim());
            if (g==null) JOptionPane.showMessageDialog(this,"Token not found.","Invalid",JOptionPane.ERROR_MESSAGE);
            else JOptionPane.showMessageDialog(this,"Valid — Guest: "+g.name+" | Room: "+g.roomID,"Token Valid",JOptionPane.INFORMATION_MESSAGE);
        }

        void addOrder() {
            String token=tokenF.getText().trim(), item=itemF.getText().trim();
            if (token.isEmpty()||item.isEmpty()) { JOptionPane.showMessageDialog(this,"Token and item required.","Error",JOptionPane.ERROR_MESSAGE); return; }
            Guest g = ds.guestByToken(token);
            if (g==null) { JOptionPane.showMessageDialog(this,"Invalid token.","Error",JOptionPane.ERROR_MESSAGE); return; }
            int qty=(int)qtySpinner.getValue();
            double price;
            try { price=Double.parseDouble(priceF.getText().trim()); }
            catch(Exception ex) { JOptionPane.showMessageDialog(this,"Invalid price.","Error",JOptionPane.ERROR_MESSAGE); return; }
            CateringOrder o = new CateringOrder(token, item, qty, price);
            ds.orders.add(o);
            double running = ds.cateringTotal(token);
            log.append(String.format("[%s] %-20s x%d @ ₹%.2f = ₹%.2f  | Total so far: ₹%.2f%n",
                o.orderID, item, qty, price, o.total(), running));
            itemF.setText(""); priceF.setText("200"); qtySpinner.setValue(1);
        }
    }

    // ════════════════════════════════════════════════════════
    //  ORDERS VIEW
    // ════════════════════════════════════════════════════════

    static class OrdersViewPanel extends JPanel {
        OrdersViewPanel() {
            setLayout(new BorderLayout(12,12));
            setBackground(BG_DARK);
            JPanel top = new JPanel(new BorderLayout()); top.setOpaque(false);
            top.add(heading("All Catering Orders"), BorderLayout.WEST);
            DefaultTableModel m = new DefaultTableModel(
                new String[]{"Order ID","Token","Food Item","Qty","Unit Price","Total"},0){
                public boolean isCellEditable(int r,int c){return false;}};
            JTable tbl = styledTable(m);
            JButton ref = makeBtn("⟳ Refresh", ACCENT);
            ref.addActionListener(e->{ m.setRowCount(0); fill(m); });
            top.add(ref, BorderLayout.EAST);
            add(top, BorderLayout.NORTH);
            add(darkScroll(tbl), BorderLayout.CENTER);
            fill(m);
        }
        void fill(DefaultTableModel m) {
            for (CateringOrder o : DataStore.get().orders)
                m.addRow(new Object[]{o.orderID,o.tokenNumber,o.foodItem,
                    o.quantity,String.format("%.2f",o.unitPrice),String.format("%.2f",o.total())});
        }
    }

    // ════════════════════════════════════════════════════════
    //  OCCUPANCY REPORT
    // ════════════════════════════════════════════════════════

    static class OccupancyPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JTextArea report;
        JProgressBar bar;
        JLabel pctLbl;

        OccupancyPanel() {
            setLayout(new BorderLayout(12,12));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            JPanel top = new JPanel(new BorderLayout(8,8)); top.setOpaque(false);
            top.add(heading("Monthly Occupancy Report"), BorderLayout.WEST);
            JButton ref = makeBtn("⟳ Refresh", ACCENT); ref.addActionListener(e->load());
            top.add(ref, BorderLayout.EAST);

            JPanel barCard = card("Current Occupancy Rate");
            bar   = new JProgressBar(0,100);
            bar.setStringPainted(true);
            bar.setPreferredSize(new Dimension(0,36));
            bar.setFont(new Font("SansSerif",Font.BOLD,14));
            pctLbl= new JLabel("0%");
            pctLbl.setFont(new Font("SansSerif",Font.BOLD,20));
            pctLbl.setForeground(ACCENT_GREEN);
            pctLbl.setBorder(BorderFactory.createEmptyBorder(0,16,0,0));
            JPanel barRow = new JPanel(new BorderLayout(8,0));
            barRow.setBackground(BG_CARD);
            barRow.add(bar, BorderLayout.CENTER);
            barRow.add(pctLbl, BorderLayout.EAST);
            barCard.add(barRow, BorderLayout.CENTER);

            report = monoArea();
            JPanel repCard = card("Room-by-Room Breakdown");
            repCard.add(darkScroll(report), BorderLayout.CENTER);

            JPanel topSection = new JPanel(new BorderLayout(8,8));
            topSection.setOpaque(false);
            topSection.add(top, BorderLayout.NORTH);
            topSection.add(barCard, BorderLayout.CENTER);

            add(topSection, BorderLayout.NORTH);
            add(repCard, BorderLayout.CENTER);
            load();
        }

        void load() {
            double rate = ds.occupancyRate();
            bar.setValue((int)rate);
            bar.setString(String.format("%.1f%%",rate));
            bar.setForeground(rate>80?ACCENT_RED:rate>50?ACCENT_AMBER:ACCENT_GREEN);
            pctLbl.setText(String.format("%.1f%%",rate));
            pctLbl.setForeground(rate>80?ACCENT_RED:rate>50?ACCENT_AMBER:ACCENT_GREEN);

            long occ   = ds.rooms.stream().filter(r->"Occupied".equals(r.status)).count();
            long total = ds.rooms.size();
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("  Total Rooms    : %d%n",total));
            sb.append(String.format("  Occupied       : %d%n",occ));
            sb.append(String.format("  Available      : %d%n",total-occ));
            sb.append(String.format("  Occupancy Rate : %.2f%%%n%n",rate));
            sb.append(String.format("  %-6s %-8s %-10s %-12s %-12s%n","Room","Type","Category","Tariff(₹)","Status"));
            sb.append("  " + "─".repeat(54) + "\n");
            for (Room r: ds.rooms)
                sb.append(String.format("  %-6s %-8s %-10s %-12.2f %-12s%n",
                    r.roomID,r.roomType,r.category,r.tariff,r.status));
            report.setText(sb.toString());
        }
    }

    // ════════════════════════════════════════════════════════
    //  TARIFF MANAGEMENT
    // ════════════════════════════════════════════════════════

    static class TariffPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JComboBox<String> typeBox, catBox;
        JTextField pctF;
        JTextArea  log;

        TariffPanel() {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            add(heading("Tariff Management"), BorderLayout.NORTH);

            JPanel form = card("Revise Room Tariff");
            JPanel grid = new JPanel(new GridBagLayout());
            grid.setBackground(BG_CARD);
            GridBagConstraints c = new GridBagConstraints();
            c.fill=GridBagConstraints.HORIZONTAL; c.insets=new Insets(8,6,8,6);

            typeBox = darkCombo(new String[]{"Single","Double"});
            catBox  = darkCombo(new String[]{"AC","Non-AC"});
            pctF    = darkField(12); pctF.setText("10");

            c.gridx=0;c.gridy=0;c.weightx=0.4; grid.add(lbl("Room Type"),c);
            c.gridx=1;c.weightx=0.6; grid.add(typeBox,c);
            c.gridx=0;c.gridy=1; grid.add(lbl("Category"),c);
            c.gridx=1; grid.add(catBox,c);
            c.gridx=0;c.gridy=2; grid.add(lbl("Change % (+/-)"),c);
            c.gridx=1; grid.add(pctF,c);

            // info labels
            JPanel info = new JPanel(new GridLayout(4,1,0,2));
            info.setBackground(new Color(20,30,50));
            info.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ACCENT_AMBER),
                BorderFactory.createEmptyBorder(8,12,8,12)));
            info.add(infoLbl("Default Tariffs:"));
            info.add(infoLbl("Single Non-AC = ₹2,000"));
            info.add(infoLbl("Single AC     = ₹3,500"));
            info.add(infoLbl("Double AC     = ₹5,500"));

            JButton applyBtn = makeBtn("  Apply Tariff Revision  ", ACCENT_AMBER);
            applyBtn.setForeground(Color.BLACK);
            applyBtn.addActionListener(e->apply());

            c.gridx=0;c.gridy=3;c.gridwidth=2;c.insets=new Insets(6,6,6,6); grid.add(info,c);
            c.gridy=4;c.insets=new Insets(16,6,6,6); grid.add(applyBtn,c);
            form.add(grid, BorderLayout.CENTER);

            log = monoArea();
            JPanel logCard = card("Tariff Revision Log");
            logCard.add(darkScroll(log), BorderLayout.CENTER);

            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, logCard);
            split.setDividerLocation(320);
            split.setBackground(BG_DARK); split.setBorder(null);
            add(split, BorderLayout.CENTER);
        }

        JLabel infoLbl(String t) {
            JLabel l = new JLabel(t);
            l.setForeground(ACCENT_AMBER);
            l.setFont(new Font("Monospaced",Font.PLAIN,11));
            return l;
        }

        void apply() {
            String type=(String)typeBox.getSelectedItem(), cat=(String)catBox.getSelectedItem();
            double pct;
            try { pct=Double.parseDouble(pctF.getText().trim()); }
            catch(Exception ex){ JOptionPane.showMessageDialog(this,"Enter valid %.","Error",JOptionPane.ERROR_MESSAGE); return; }
            ds.updateTariff(type, cat, pct);
            String entry = String.format("[%s] %s %s → %s by %.1f%%%n",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM HH:mm")),
                type, cat, pct>=0?"increased":"decreased", Math.abs(pct));
            log.append(entry);
            JOptionPane.showMessageDialog(this,"Tariffs updated for all "+type+" "+cat+" rooms by "+pct+"%.",
                "Tariff Revised", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ════════════════════════════════════════════════════════
    //  LOYALTY PROGRAM
    // ════════════════════════════════════════════════════════

    static class LoyaltyPanel extends JPanel {
        final DataStore ds = DataStore.get();
        JTextField nameF, contactF;
        JComboBox<String> tierBox;
        DefaultTableModel model;

        LoyaltyPanel() {
            setLayout(new BorderLayout(16,16));
            setBackground(BG_DARK);
            buildUI();
        }

        void buildUI() {
            add(heading("Frequent Guest Loyalty Program"), BorderLayout.NORTH);

            JPanel form = card("Register Loyalty Member");
            JPanel grid = new JPanel(new GridBagLayout());
            grid.setBackground(BG_CARD);
            GridBagConstraints c = new GridBagConstraints();
            c.fill=GridBagConstraints.HORIZONTAL; c.insets=new Insets(7,6,7,6);

            nameF    = darkField(20);
            contactF = darkField(20);
            tierBox  = darkCombo(new String[]{"Silver","Gold","Platinum"});

            c.gridx=0;c.gridy=0;c.weightx=0.35; grid.add(lbl("Guest Name"),c);
            c.gridx=1;c.weightx=0.65; grid.add(nameF,c);
            c.gridx=0;c.gridy=1; grid.add(lbl("Contact"),c);
            c.gridx=1; grid.add(contactF,c);
            c.gridx=0;c.gridy=2; grid.add(lbl("Loyalty Tier"),c);
            c.gridx=1; grid.add(tierBox,c);

            JPanel tiers = new JPanel(new GridLayout(3,1,0,4));
            tiers.setBackground(new Color(20,30,50));
            tiers.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(8,12,8,12)));
            tiers.add(tierLbl("Silver",  "5%  discount", new Color(192,192,192)));
            tiers.add(tierLbl("Gold",    "10% discount", ACCENT_GOLD));
            tiers.add(tierLbl("Platinum","15% discount", new Color(229,228,226)));

            JButton reg = makeBtn("  Register Member  ", ACCENT);
            reg.addActionListener(e->register());

            c.gridx=0;c.gridy=3;c.gridwidth=2;c.insets=new Insets(8,6,8,6); grid.add(tiers,c);
            c.gridy=4;c.insets=new Insets(14,6,6,6); grid.add(reg,c);
            form.add(grid, BorderLayout.CENTER);

            String[] cols={"ID","Name","Contact","Tier","Discount"};
            model = new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
            JTable tbl = styledTable(model);
            JPanel tblCard = card("Registered Members");
            JButton ref = makeBtn("⟳ Refresh",ACCENT);
            ref.addActionListener(e->loadTable());
            JPanel tblTop = new JPanel(new BorderLayout()); tblTop.setOpaque(false);
            tblTop.add(new JLabel(), BorderLayout.WEST);
            tblTop.add(ref, BorderLayout.EAST);
            tblCard.add(tblTop, BorderLayout.NORTH);
            tblCard.add(darkScroll(tbl), BorderLayout.CENTER);

            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, tblCard);
            split.setDividerLocation(320);
            split.setBackground(BG_DARK); split.setBorder(null);
            add(split, BorderLayout.CENTER);
            loadTable();
        }

        JPanel tierLbl(String tier, String disc, Color col) {
            JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));
            p.setOpaque(false);
            JLabel icon = new JLabel("★");
            icon.setFont(new Font("SansSerif",Font.BOLD,14));
            icon.setForeground(col);
            JLabel t = new JLabel(tier + " — " + disc);
            t.setForeground(col);
            t.setFont(new Font("SansSerif",Font.PLAIN,12));
            p.add(icon); p.add(t);
            return p;
        }

        void register() {
            String name=nameF.getText().trim(), contact=contactF.getText().trim();
            if (name.isEmpty()||contact.isEmpty()) { JOptionPane.showMessageDialog(this,"Name & Contact required.","Error",JOptionPane.ERROR_MESSAGE); return; }
            FrequentGuest fg = new FrequentGuest(name, contact, (String)tierBox.getSelectedItem());
            ds.freqGuests.add(fg);
            loadTable();
            JOptionPane.showMessageDialog(this,
                "Loyalty ID: "+fg.freqID+"\nTier: "+fg.tier+"\nDiscount: "+fg.discount+"%",
                "Member Registered",JOptionPane.INFORMATION_MESSAGE);
            nameF.setText(""); contactF.setText("");
        }

        void loadTable() {
            model.setRowCount(0);
            for (FrequentGuest fg: ds.freqGuests)
                model.addRow(new Object[]{fg.freqID,fg.guestName,fg.contact,fg.tier,fg.discount+"%"});
        }
    }

    // ════════════════════════════════════════════════════════
    //  ALL GUESTS VIEW
    // ════════════════════════════════════════════════════════

    static class GuestsPanel extends JPanel {
        GuestsPanel() {
            setLayout(new BorderLayout(12,12));
            setBackground(BG_DARK);
            JPanel top = new JPanel(new BorderLayout()); top.setOpaque(false);
            top.add(heading("All Registered Guests"), BorderLayout.WEST);
            DefaultTableModel m = new DefaultTableModel(
                new String[]{"Guest ID","Token","Name","Contact","Room","Advance Paid","Loyalty ID"},0){
                public boolean isCellEditable(int r,int c){return false;}};
            JTable tbl = styledTable(m);
            JButton ref = makeBtn("⟳ Refresh", ACCENT);
            ref.addActionListener(e->{ m.setRowCount(0); fill(m); });
            top.add(ref, BorderLayout.EAST);
            add(top, BorderLayout.NORTH);
            add(darkScroll(tbl), BorderLayout.CENTER);
            fill(m);
        }
        void fill(DefaultTableModel m) {
            for (Guest g: DataStore.get().guests)
                m.addRow(new Object[]{g.guestID,g.tokenNumber,g.name,g.contact,
                    g.roomID==null?"—":g.roomID,
                    String.format("%.2f",g.advancePaid),
                    g.freqGuestID==null?"—":g.freqGuestID});
        }
    }

    // ════════════════════════════════════════════════════════
    //  TABLE / RENDERER HELPERS
    // ════════════════════════════════════════════════════════

    static JTable styledTable(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setRowHeight(28);
        t.setFont(new Font("SansSerif", Font.PLAIN, 12));
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        t.getTableHeader().setBackground(BG_SIDEBAR);
        t.getTableHeader().setForeground(ACCENT_GOLD);
        t.setBackground(BG_CARD);
        t.setForeground(TEXT_PRIMARY);
        t.setGridColor(BORDER_COLOR);
        t.setSelectionBackground(ACCENT);
        t.setSelectionForeground(Color.WHITE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);
        t.setIntercellSpacing(new Dimension(0,1));
        // alternating row colour
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, val, sel, foc, row, col);
                if (!sel) c.setBackground(row%2==0 ? BG_CARD : new Color(36,50,70));
                c.setForeground(TEXT_PRIMARY);
                setBorder(BorderFactory.createEmptyBorder(0,8,0,8));
                return c;
            }
        });
        return t;
    }

    static DefaultTableCellRenderer statusRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t,v,sel,foc,row,col);
                if ("Available".equals(v)) { c.setForeground(ACCENT_GREEN); }
                else if ("Occupied".equals(v)) { c.setForeground(ACCENT_RED); }
                else { c.setForeground(ACCENT_AMBER); }
                setBorder(BorderFactory.createEmptyBorder(0,8,0,8));
                return c;
            }
        };
    }
}
