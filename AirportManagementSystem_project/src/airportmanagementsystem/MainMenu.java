package airportmanagementsystem;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class MainMenu extends JFrame {
    private final FlightManager flightManager = new FlightManager();
    private final PassengerManager passengerManager = new PassengerManager();
    private final TicketManager ticketManager = new TicketManager();

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel pageTitle, pageSubtitle, dateLabel, timeLabel;
    private JLabel flightCountLabel = new JLabel("0"), passengerCountLabel = new JLabel("0"), ticketCountLabel = new JLabel("0"), cancelledCountLabel = new JLabel("0");
    private DefaultTableModel recentBookingModel, flightModel, passengerModel, ticketModel;

    private JTextField fId = new JTextField(), fAirline = new JTextField(), fDeparture = new JTextField(), fArrival = new JTextField(), fTime = new JTextField(), fSeats = new JTextField(), fFare = new JTextField(), fSearch = new JTextField();
    private JComboBox<String> fStatus = new JComboBox<String>(new String[]{"Scheduled", "Delayed", "Cancelled", "Boarding"});
    private JTextField pId = new JTextField(), pName = new JTextField(), pPhone = new JTextField(), pPassport = new JTextField(), pSearch = new JTextField();
    private JComboBox<String> pGender = new JComboBox<String>(new String[]{"Female", "Male", "Other"});
    private JTextField tFlightId = new JTextField(), tPassengerId = new JTextField(), tSeatNo = new JTextField(), tCancelId = new JTextField();

    private final Color SIDEBAR_TOP = new Color(9, 31, 62);
    private final Color SIDEBAR_BOTTOM = new Color(14, 43, 82);
    private final Color BG = new Color(247, 250, 255);
    private final Color CARD = Color.WHITE;
    private final Color TEXT = new Color(17, 28, 52);
    private final Color MUTED = new Color(88, 105, 130);
    private final Color BLUE = new Color(63, 115, 235);
    private final Color GREEN = new Color(30, 172, 105);
    private final Color ORANGE = new Color(243, 150, 24);
    private final Color RED = new Color(235, 75, 75);
    private final Color PURPLE = new Color(139, 83, 210);
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 29);
    private final Font UI_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private final Font BOLD = new Font("Segoe UI", Font.BOLD, 14);

    public MainMenu() {
        setTitle("Airport Management System | Dashboard");
        setSize(1366, 768);
        setMinimumSize(new Dimension(1180, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);
        add(createSidebar(), BorderLayout.WEST);
        add(createMainArea(), BorderLayout.CENTER);
        startClock();
        refreshAll();
        showPage("dashboard", "Dashboard", "Welcome back, Admin! Here is what is happening at your airport today.");
        setVisible(true);
    }

    private JPanel createSidebar() {
        GradientPanel side = new GradientPanel(SIDEBAR_TOP, SIDEBAR_BOTTOM);
        side.setPreferredSize(new Dimension(235, 0));
        side.setLayout(new BorderLayout());
        side.setBorder(new EmptyBorder(24, 16, 22, 16));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JPanel logoPanel = new JPanel(new BorderLayout(12, 0));
        logoPanel.setOpaque(false);
        logoPanel.setMaximumSize(new Dimension(210, 75));
        JLabel plane = iconLabel(IconType.PLANE, Color.WHITE, 38, 50, 50);
        logoPanel.add(plane, BorderLayout.WEST);
        JPanel logoText = new JPanel(new GridLayout(3, 1));
        logoText.setOpaque(false);
        JLabel ams = new JLabel("AMS"); ams.setForeground(Color.WHITE); ams.setFont(new Font("Segoe UI", Font.BOLD, 31));
        JLabel airport = new JLabel("AIRPORT"); airport.setForeground(Color.WHITE); airport.setFont(new Font("Segoe UI", Font.BOLD, 14));
        JLabel ms = new JLabel("MANAGEMENT SYSTEM"); ms.setForeground(new Color(222, 234, 255)); ms.setFont(new Font("Segoe UI", Font.BOLD, 11));
        logoText.add(ams); logoText.add(airport); logoText.add(ms);
        logoPanel.add(logoText, BorderLayout.CENTER);
        top.add(logoPanel);
        top.add(Box.createVerticalStrut(24));

        top.add(navButton(IconType.HOME, "Dashboard", "dashboard", true));
        top.add(sectionLabel("MANAGEMENT"));
        top.add(navButton(IconType.PLANE, "Flights", "flights", false));
        top.add(navButton(IconType.USERS, "Passengers", "passengers", false));
        top.add(navButton(IconType.TICKET, "Tickets", "tickets", false));
        top.add(sectionLabel("SYSTEM"));
        top.add(navButton(IconType.BAR, "Reports", "about", false));
        top.add(navButton(IconType.GEAR, "Settings", "about", false));
        top.add(navButton(IconType.INFO, "About", "about", false));

        JPanel footer = new JPanel(new BorderLayout(10, 0));
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(16, 0, 0, 0));
        JLabel smallPlane = iconLabel(IconType.PLANE, new Color(225, 235, 255), 18, 38, 38);
        JPanel ftxt = new JPanel(new GridLayout(3, 1)); ftxt.setOpaque(false);
        JLabel f1 = new JLabel("Airport Management System"); f1.setForeground(Color.WHITE); f1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        JLabel f2 = new JLabel("Version 2.0"); f2.setForeground(new Color(190, 210, 235)); f2.setFont(new Font("Segoe UI", Font.BOLD, 11));
        JLabel f3 = new JLabel("© 2026 All rights reserved."); f3.setForeground(new Color(170, 190, 215)); f3.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        ftxt.add(f1); ftxt.add(f2); ftxt.add(f3);
        footer.add(smallPlane, BorderLayout.WEST); footer.add(ftxt, BorderLayout.CENTER);

        side.add(top, BorderLayout.NORTH);
        side.add(footer, BorderLayout.SOUTH);
        return side;
    }

    private JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(166, 187, 216));
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setBorder(new EmptyBorder(20, 3, 8, 0));
        return label;
    }

    private JButton navButton(final IconType icon, String text, final String page, boolean active) {
        JButton b = new JButton(text, new LineIcon(icon, active ? Color.WHITE : new Color(218, 230, 248), 18));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setIconTextGap(12);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setBackground(active ? BLUE : new Color(0,0,0,0));
        b.setOpaque(active);
        b.setBorder(new EmptyBorder(12, 14, 12, 14));
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(210, 45));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setOpaque(true); b.setBackground(new Color(45, 83, 145)); }
            public void mouseExited(MouseEvent e) { if (!b.getText().equals(pageTitle.getText())) { b.setOpaque(false); b.setBackground(new Color(0,0,0,0)); } }
        });
        b.addActionListener(e -> {
            if (page.equals("dashboard")) showPage(page, "Dashboard", "Welcome back, Admin! Here is what is happening at your airport today.");
            if (page.equals("flights")) showPage(page, "Flight Management", "Add, search, update, and delete flight records.");
            if (page.equals("passengers")) showPage(page, "Passenger Management", "Manage passenger profiles and travel details.");
            if (page.equals("tickets")) showPage(page, "Ticket Booking", "Book tickets, cancel reservations, and view booking status.");
            if (page.equals("about")) showPage(page, "About This System", "Project overview and usage details.");
        });
        return b;
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.add(createTopBar(), BorderLayout.NORTH);
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG);
        contentPanel.add(dashboardPanel(), "dashboard");
        contentPanel.add(flightsPanel(), "flights");
        contentPanel.add(passengersPanel(), "passengers");
        contentPanel.add(ticketsPanel(), "tickets");
        contentPanel.add(aboutPanel(), "about");
        main.add(contentPanel, BorderLayout.CENTER);
        return main;
    }

    private JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG);
        top.setBorder(new EmptyBorder(24, 28, 10, 28));

        JPanel titleBox = new JPanel(new GridLayout(2,1)); titleBox.setOpaque(false);
        pageTitle = new JLabel("Dashboard"); pageTitle.setFont(TITLE_FONT); pageTitle.setForeground(TEXT);
        pageSubtitle = new JLabel("Welcome back, Admin!"); pageSubtitle.setFont(UI_FONT); pageSubtitle.setForeground(MUTED);
        titleBox.add(pageTitle); titleBox.add(pageSubtitle);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0)); right.setOpaque(false);
        dateLabel = topPill(IconType.CALENDAR, "");
        timeLabel = topPill(IconType.CLOCK, "");
        JPanel admin = new JPanel(new BorderLayout(10, 0));
        admin.setBackground(Color.WHITE);
        admin.setBorder(new CompoundBorder(new RoundBorder(new Color(224, 232, 244), 1, 9), new EmptyBorder(8, 12, 8, 12)));
        admin.add(iconLabel(IconType.USER, TEXT, 20, 32, 32), BorderLayout.WEST);
        JPanel adminText = new JPanel(new GridLayout(2,1)); adminText.setOpaque(false);
        JLabel a1 = new JLabel("Admin"); a1.setFont(new Font("Segoe UI", Font.BOLD, 13)); a1.setForeground(TEXT);
        JLabel a2 = new JLabel("Administrator"); a2.setFont(new Font("Segoe UI", Font.PLAIN, 11)); a2.setForeground(MUTED);
        adminText.add(a1); adminText.add(a2); admin.add(adminText, BorderLayout.CENTER);
        right.add(dateLabel); right.add(timeLabel); right.add(admin);
        top.add(titleBox, BorderLayout.WEST); top.add(right, BorderLayout.EAST);
        return top;
    }

    private JLabel topPill(IconType icon, String text) {
        JLabel l = new JLabel(text, new LineIcon(icon, new Color(38, 58, 88), 15), SwingConstants.LEFT);
        l.setIconTextGap(8); l.setFont(new Font("Segoe UI", Font.BOLD, 12)); l.setForeground(TEXT);
        l.setBorder(new CompoundBorder(new RoundBorder(new Color(224, 232, 244), 1, 8), new EmptyBorder(11, 14, 11, 14)));
        l.setOpaque(true); l.setBackground(Color.WHITE);
        return l;
    }

    private void startClock() {
        Timer timer = new Timer(1000, e -> {
            Date d = new Date();
            dateLabel.setText(new SimpleDateFormat("EEE, dd MMM yyyy").format(d));
            timeLabel.setText(new SimpleDateFormat("hh:mm:ss a").format(d));
        });
        timer.start();
    }

    private void showPage(String key, String title, String subtitle) {
        pageTitle.setText(title); pageSubtitle.setText(subtitle); cardLayout.show(contentPanel, key); refreshAll();
    }

    private JPanel basePanel() {
        JPanel panel = new JPanel(); panel.setBackground(BG); panel.setBorder(new EmptyBorder(18, 28, 28, 28)); return panel;
    }

    private JPanel dashboardPanel() {
        JPanel panel = basePanel(); panel.setLayout(new BorderLayout(16,16));
        JPanel cards = new JPanel(new GridLayout(1, 4, 16, 16)); cards.setOpaque(false);
        cards.add(statCard(IconType.PLANE, "Total Flights", flightCountLabel, "+ 2 today", new Color(235, 243, 255), BLUE));
        cards.add(statCard(IconType.USERS, "Total Passengers", passengerCountLabel, "+ 3 today", new Color(235, 253, 244), GREEN));
        cards.add(statCard(IconType.TICKET, "Booked Tickets", ticketCountLabel, "+ 4 today", new Color(255, 247, 229), ORANGE));
        cards.add(statCard(IconType.CROSS, "Cancelled Tickets", cancelledCountLabel, "+ 1 today", new Color(255, 237, 237), RED));
        panel.add(cards, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1,2,16,16)); center.setOpaque(false);
        center.add(recentBookingsCard()); center.add(quickActionsCard());
        panel.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(1,3,16,16)); bottom.setOpaque(false);
        bottom.add(infoCard(IconType.STAR, "Project Highlights", "✓  Modern Java Swing dashboard\n✓  Sidebar navigation and statistics cards\n✓  File-based persistent storage\n✓  Search, update, delete, booking, cancellation\n✓  Input validation and duplicate prevention"));
        bottom.add(infoCard(IconType.BOOK, "How to Use", "1   Add flight records from Flights section\n2   Add passenger profiles from Passengers section\n3   Book tickets using Flight ID and Passenger ID\n4   Cancel using Ticket ID when needed"));
        bottom.add(infoCard(IconType.INFO, "About This System", "This Airport Management System is built using Java Swing.\nIt helps manage flights, passengers, and ticket bookings efficiently\nwith a clean and modern interface.\n\nBuilt with Java Swing"));
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel statCard(IconType icon, String title, JLabel value, String sub, Color bg, Color color) {
        RoundedPanel card = new RoundedPanel(bg, 14); card.setLayout(new BorderLayout(14, 0));
        card.setBorder(new CompoundBorder(new RoundBorder(new Color(219, 230, 246), 1, 14), new EmptyBorder(18, 18, 18, 18)));
        card.add(iconLabel(icon, color, 35, 62, 62), BorderLayout.WEST);
        JPanel txt = new JPanel(new GridLayout(3,1)); txt.setOpaque(false);
        JLabel ttl = new JLabel(title); ttl.setFont(new Font("Segoe UI", Font.BOLD, 13)); ttl.setForeground(TEXT);
        value.setFont(new Font("Segoe UI", Font.BOLD, 31)); value.setForeground(color);
        JLabel subt = new JLabel(sub); subt.setFont(new Font("Segoe UI", Font.BOLD, 12)); subt.setForeground(new Color(35, 130, 80));
        txt.add(ttl); txt.add(value); txt.add(subt); card.add(txt, BorderLayout.CENTER);
        return card;
    }

    private JPanel recentBookingsCard() {
        JPanel card = panelCard(IconType.TICKET, "Recent Bookings");
        JPanel top = (JPanel)card.getComponent(0);
        JButton view = primaryButton("View All Bookings"); view.addActionListener(e -> showPage("tickets", "Ticket Booking", "Book tickets, cancel reservations, and view booking status."));
        top.add(view, BorderLayout.EAST);
        recentBookingModel = new DefaultTableModel(new String[]{"Ticket ID", "Flight ID", "Passenger", "Seat", "Status", "Booking Date"}, 0) { public boolean isCellEditable(int r, int c){return false;} };
        JTable table = modernTable(recentBookingModel);
        table.setRowHeight(29);
        table.getColumnModel().getColumn(4).setCellRenderer(new StatusRenderer());
        card.add(new JScrollPane(table), BorderLayout.CENTER);
        return card;
    }

    private JPanel quickActionsCard() {
        JPanel card = panelCard(IconType.LIGHTNING, "Quick Actions");
        JPanel grid = new JPanel(new GridLayout(2,2,18,18)); grid.setOpaque(false); grid.setBorder(new EmptyBorder(8, 2, 2, 2));
        grid.add(actionCard(IconType.PLANE, "Add Flight", "Add a new flight record", BLUE, "flights"));
        grid.add(actionCard(IconType.USERS, "Add Passenger", "Add a new passenger", GREEN, "passengers"));
        grid.add(actionCard(IconType.TICKET, "Book Ticket", "Book a ticket for a flight", ORANGE, "tickets"));
        grid.add(actionCard(IconType.REFRESH, "Refresh Data", "Refresh all data", PURPLE, "dashboard"));
        card.add(grid, BorderLayout.CENTER);
        return card;
    }

    private JPanel actionCard(IconType icon, String title, String subtitle, Color color, final String page) {
        RoundedPanel p = new RoundedPanel(new Color(255,255,255), 13);
        p.setLayout(new BorderLayout()); p.setBorder(new CompoundBorder(new RoundBorder(new Color(223, 231, 244), 1, 12), new EmptyBorder(13, 13, 13, 13)));
        JPanel center = new JPanel(); center.setOpaque(false); center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        JLabel ico = iconLabel(icon, color, 32, 62, 62); ico.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t = new JLabel(title); t.setFont(new Font("Segoe UI", Font.BOLD, 16)); t.setForeground(TEXT); t.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel s = new JLabel(subtitle); s.setFont(new Font("Segoe UI", Font.PLAIN, 12)); s.setForeground(MUTED); s.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(Box.createVerticalGlue()); center.add(ico); center.add(Box.createVerticalStrut(8)); center.add(t); center.add(Box.createVerticalStrut(4)); center.add(s); center.add(Box.createVerticalGlue());
        JLabel arrow = new JLabel("→"); arrow.setFont(new Font("Segoe UI", Font.BOLD, 23)); arrow.setForeground(color);
        p.add(center, BorderLayout.CENTER); p.add(arrow, BorderLayout.EAST);
        p.setCursor(new Cursor(Cursor.HAND_CURSOR));
        p.addMouseListener(new MouseAdapter() { public void mouseClicked(MouseEvent e) { if(page.equals("dashboard")) refreshAll(); else if(page.equals("flights")) showPage("flights", "Flight Management", "Add, search, update, and delete flight records."); else if(page.equals("passengers")) showPage("passengers", "Passenger Management", "Manage passenger profiles and travel details."); else showPage("tickets", "Ticket Booking", "Book tickets, cancel reservations, and view booking status."); } });
        return p;
    }

    private JPanel infoCard(IconType icon, String title, String text) {
        JPanel card = panelCard(icon, title);
        JTextArea area = new JTextArea(text); area.setEditable(false); area.setOpaque(false); area.setLineWrap(true); area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13)); area.setForeground(new Color(57, 70, 95));
        card.add(area, BorderLayout.CENTER); return card;
    }

    private JPanel panelCard(IconType icon, String title) {
        RoundedPanel card = new RoundedPanel(CARD, 13); card.setLayout(new BorderLayout(12,12));
        card.setBorder(new CompoundBorder(new RoundBorder(new Color(224, 232, 244), 1, 12), new EmptyBorder(15, 15, 15, 15)));
        JPanel header = new JPanel(new BorderLayout()); header.setOpaque(false);
        JLabel label = new JLabel(title, new LineIcon(icon, icon == IconType.CROSS ? RED : (icon == IconType.LIGHTNING ? ORANGE : new Color(25, 45, 80)), 17), SwingConstants.LEFT);
        label.setIconTextGap(9); label.setFont(new Font("Segoe UI", Font.BOLD, 16)); label.setForeground(TEXT);
        header.add(label, BorderLayout.WEST); card.add(header, BorderLayout.NORTH); return card;
    }

    private JPanel flightsPanel() {
        JPanel panel = basePanel(); panel.setLayout(new BorderLayout(16,16));
        panel.add(formCard(IconType.PLANE, "Add / Update Flight", flightForm()), BorderLayout.NORTH);
        JPanel tableCard = panelCard(IconType.PLANE, "Flight Records");
        flightModel = new DefaultTableModel(new String[]{"Flight ID", "Airline", "Departure", "Arrival", "Departure Time", "Seats", "Fare (PKR)", "Status"}, 0) { public boolean isCellEditable(int r, int c){return false;} };
        JTable table = modernTable(flightModel); table.getColumnModel().getColumn(7).setCellRenderer(new StatusRenderer());
        table.addMouseListener(new MouseAdapter(){ public void mouseClicked(MouseEvent e){ loadFlightToForm(table); }});
        tableCard.add(searchBar(fSearch, e -> loadFlights(flightManager.search(fSearch.getText())), e -> loadFlights(flightManager.getAllFlights())), BorderLayout.NORTH);
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER); panel.add(tableCard, BorderLayout.CENTER); return panel;
    }

    private JPanel flightForm() {
        JPanel wrap = new JPanel(new BorderLayout(8,8)); wrap.setOpaque(false);
        JPanel form = new JPanel(new GridLayout(2,8,10,10)); form.setOpaque(false);
        addLabeled(form, "Flight ID", fId); addLabeled(form, "Airline", fAirline); addLabeled(form, "Departure", fDeparture); addLabeled(form, "Arrival", fArrival);
        addLabeled(form, "Time", fTime); addLabeled(form, "Seats", fSeats); addLabeled(form, "Fare", fFare); addLabeled(form, "Status", fStatus);
        JPanel buttons = buttonBar(); JButton add = primaryButton("Add Flight"), update = softButton("Update"), delete = dangerButton("Delete"), clear = softButton("Clear");
        add.addActionListener(e -> addFlight()); update.addActionListener(e -> updateFlight()); delete.addActionListener(e -> deleteFlight()); clear.addActionListener(e -> clearFlightFields());
        buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(clear); wrap.add(form, BorderLayout.CENTER); wrap.add(buttons, BorderLayout.SOUTH); return wrap;
    }

    private JPanel passengersPanel() {
        JPanel panel = basePanel(); panel.setLayout(new BorderLayout(16,16));
        panel.add(formCard(IconType.USERS, "Add / Update Passenger", passengerForm()), BorderLayout.NORTH);
        JPanel tableCard = panelCard(IconType.USERS, "Passenger Records");
        passengerModel = new DefaultTableModel(new String[]{"Passenger ID", "Name", "Gender", "Phone", "Passport"}, 0) { public boolean isCellEditable(int r, int c){return false;} };
        JTable table = modernTable(passengerModel); table.addMouseListener(new MouseAdapter(){ public void mouseClicked(MouseEvent e){ loadPassengerToForm(table); }});
        tableCard.add(searchBar(pSearch, e -> loadPassengers(passengerManager.search(pSearch.getText())), e -> loadPassengers(passengerManager.getAllPassengers())), BorderLayout.NORTH);
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER); panel.add(tableCard, BorderLayout.CENTER); return panel;
    }

    private JPanel passengerForm() {
        JPanel wrap = new JPanel(new BorderLayout(8,8)); wrap.setOpaque(false);
        JPanel form = new JPanel(new GridLayout(2,5,10,10)); form.setOpaque(false);
        addLabeled(form, "Passenger ID", pId); addLabeled(form, "Name", pName); addLabeled(form, "Gender", pGender); addLabeled(form, "Phone", pPhone); addLabeled(form, "Passport", pPassport);
        JPanel buttons = buttonBar(); JButton add = primaryButton("Add Passenger"), update = softButton("Update"), delete = dangerButton("Delete"), clear = softButton("Clear");
        add.addActionListener(e -> addPassenger()); update.addActionListener(e -> updatePassenger()); delete.addActionListener(e -> deletePassenger()); clear.addActionListener(e -> clearPassengerFields());
        buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(clear); wrap.add(form, BorderLayout.CENTER); wrap.add(buttons, BorderLayout.SOUTH); return wrap;
    }

    private JPanel ticketsPanel() {
        JPanel panel = basePanel(); panel.setLayout(new BorderLayout(16,16));
        panel.add(formCard(IconType.TICKET, "Book / Cancel Ticket", ticketForm()), BorderLayout.NORTH);
        JPanel tableCard = panelCard(IconType.TICKET, "Ticket Records");
        ticketModel = new DefaultTableModel(new String[]{"Ticket ID", "Flight ID", "Passenger", "Seat", "Date", "Status"}, 0) { public boolean isCellEditable(int r, int c){return false;} };
        JTable table = modernTable(ticketModel); table.getColumnModel().getColumn(5).setCellRenderer(new StatusRenderer());
        tableCard.add(new JScrollPane(table), BorderLayout.CENTER); panel.add(tableCard, BorderLayout.CENTER); return panel;
    }

    private JPanel ticketForm() {
        JPanel wrap = new JPanel(new BorderLayout(8,8)); wrap.setOpaque(false);
        JPanel form = new JPanel(new GridLayout(2,4,10,10)); form.setOpaque(false);
        addLabeled(form, "Flight ID", tFlightId); addLabeled(form, "Passenger ID", tPassengerId); addLabeled(form, "Seat No", tSeatNo); addLabeled(form, "Cancel Ticket ID", tCancelId);
        JPanel buttons = buttonBar(); JButton book = primaryButton("Book Ticket"), cancel = dangerButton("Cancel Ticket"), clear = softButton("Clear");
        book.addActionListener(e -> bookTicket()); cancel.addActionListener(e -> cancelTicket()); clear.addActionListener(e -> clearTicketFields());
        buttons.add(book); buttons.add(cancel); buttons.add(clear); wrap.add(form, BorderLayout.CENTER); wrap.add(buttons, BorderLayout.SOUTH); return wrap;
    }

    private JPanel aboutPanel() {
        JPanel panel = basePanel(); panel.setLayout(new BorderLayout());
        panel.add(infoCard(IconType.INFO, "About This System", "Airport Management System\n\nA Java Swing portfolio project designed to manage flights, passengers, and ticket bookings.\n\nKey Features:\n✓ Modern dashboard UI\n✓ Sidebar navigation\n✓ Statistics cards\n✓ Flight, passenger, and ticket management\n✓ File-based persistent storage\n✓ Search, update, delete, booking, and cancellation\n\nTechnologies: Java, Swing, OOP, File Handling"), BorderLayout.CENTER);
        return panel;
    }

    private JPanel formCard(IconType icon, String title, JPanel form) { JPanel card = panelCard(icon, title); card.add(form, BorderLayout.CENTER); return card; }
    private JPanel buttonBar() { JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,0)); buttons.setOpaque(false); return buttons; }

    private void addLabeled(JPanel panel, String label, JComponent field) {
        JPanel box = new JPanel(new BorderLayout(4,4)); box.setOpaque(false);
        JLabel l = new JLabel(label); l.setFont(new Font("Segoe UI", Font.BOLD, 12)); l.setForeground(new Color(65, 80, 105));
        styleField(field); box.add(l, BorderLayout.NORTH); box.add(field, BorderLayout.CENTER); panel.add(box);
    }

    private void styleField(JComponent c) {
        c.setFont(UI_FONT); c.setBorder(new CompoundBorder(new RoundBorder(new Color(215, 225, 239), 1, 8), new EmptyBorder(8,10,8,10)));
        if (c instanceof JTextField) ((JTextField)c).setBackground(Color.WHITE);
    }

    private JPanel searchBar(JTextField search, ActionListener searchAction, ActionListener showAllAction) {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0)); bar.setOpaque(false); bar.setBorder(new EmptyBorder(0,0,12,0));
        search.setPreferredSize(new Dimension(260,36)); styleField(search);
        JButton s = primaryButton("Search"), show = softButton("Show All"); s.addActionListener(searchAction); show.addActionListener(showAllAction);
        JLabel icon = new JLabel("Search", new LineIcon(IconType.SEARCH, MUTED, 15), SwingConstants.LEFT); icon.setIconTextGap(7); icon.setFont(new Font("Segoe UI", Font.BOLD, 12)); icon.setForeground(MUTED);
        bar.add(icon); bar.add(search); bar.add(s); bar.add(show); return bar;
    }

    private JTable modernTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12)); table.setRowHeight(32); table.setGridColor(new Color(232, 238, 248));
        table.setSelectionBackground(new Color(225, 237, 255)); table.setSelectionForeground(TEXT); table.setShowVerticalLines(true);
        JTableHeader header = table.getTableHeader(); header.setFont(new Font("Segoe UI", Font.BOLD, 12)); header.setBackground(new Color(242, 246, 252)); header.setForeground(TEXT); header.setPreferredSize(new Dimension(10,34));
        table.setDefaultRenderer(Object.class, new ZebraRenderer());
        return table;
    }

    private JButton primaryButton(String text){ return styledButton(text, BLUE, Color.WHITE); }
    private JButton dangerButton(String text){ return styledButton(text, RED, Color.WHITE); }
    private JButton softButton(String text){ return styledButton(text, new Color(236, 242, 252), TEXT); }
    private JButton styledButton(String text, Color bg, Color fg) { JButton b = new JButton(text); b.setFocusPainted(false); b.setBackground(bg); b.setForeground(fg); b.setBorder(new EmptyBorder(9,15,9,15)); b.setFont(new Font("Segoe UI", Font.BOLD, 12)); b.setCursor(new Cursor(Cursor.HAND_CURSOR)); return b; }

    private JLabel iconLabel(IconType type, Color color, int size, int w, int h) { JLabel l = new JLabel(new LineIcon(type, color, size)); l.setHorizontalAlignment(SwingConstants.CENTER); l.setOpaque(true); l.setBackground(tint(color)); l.setBorder(new RoundBorder(new Color(color.getRed(), color.getGreen(), color.getBlue(), 55), 1, Math.min(w,h)/2)); l.setPreferredSize(new Dimension(w,h)); return l; }
    private Color tint(Color c) { return new Color(Math.min(255, c.getRed()+175), Math.min(255, c.getGreen()+175), Math.min(255, c.getBlue()+175)); }

    private void addFlight() { try { if (empty(fId,fAirline,fDeparture,fArrival,fTime,fSeats,fFare)) { msg("Please fill all flight fields."); return; } int seats = Integer.parseInt(fSeats.getText().trim()); double fare = Double.parseDouble(fFare.getText().trim()); if (seats <= 0 || fare <= 0) { msg("Seats and fare must be positive."); return; } Flight flight = new Flight(fId.getText().trim(), fAirline.getText().trim(), fDeparture.getText().trim(), fArrival.getText().trim(), fTime.getText().trim(), seats, fare, fStatus.getSelectedItem().toString()); if (!flightManager.addFlight(flight)) msg("Flight ID already exists."); else { msg("Flight added successfully."); clearFlightFields(); refreshAll(); } } catch(NumberFormatException ex){ msg("Seats must be a whole number and fare must be numeric."); } }
    private void updateFlight() { try { if (empty(fId,fAirline,fDeparture,fArrival,fTime,fSeats,fFare)) { msg("Please fill all flight fields."); return; } Flight flight = new Flight(fId.getText().trim(), fAirline.getText().trim(), fDeparture.getText().trim(), fArrival.getText().trim(), fTime.getText().trim(), Integer.parseInt(fSeats.getText().trim()), Double.parseDouble(fFare.getText().trim()), fStatus.getSelectedItem().toString()); if (!flightManager.updateFlight(flight)) msg("Flight not found."); else { msg("Flight updated."); refreshAll(); } } catch(NumberFormatException ex){ msg("Invalid seats or fare."); } }
    private void deleteFlight() { if (fId.getText().trim().isEmpty()) { msg("Enter/select Flight ID to delete."); return; } if (flightManager.deleteFlight(fId.getText().trim())) { msg("Flight deleted."); clearFlightFields(); refreshAll(); } else msg("Flight not found."); }
    private void addPassenger() { if (empty(pId,pName,pPhone,pPassport)) { msg("Please fill all passenger fields."); return; } Passenger passenger = new Passenger(pId.getText().trim(), pName.getText().trim(), pGender.getSelectedItem().toString(), pPhone.getText().trim(), pPassport.getText().trim()); if (!passengerManager.addPassenger(passenger)) msg("Passenger ID already exists."); else { msg("Passenger added successfully."); clearPassengerFields(); refreshAll(); } }
    private void updatePassenger() { if (empty(pId,pName,pPhone,pPassport)) { msg("Please fill all passenger fields."); return; } Passenger passenger = new Passenger(pId.getText().trim(), pName.getText().trim(), pGender.getSelectedItem().toString(), pPhone.getText().trim(), pPassport.getText().trim()); if (!passengerManager.updatePassenger(passenger)) msg("Passenger not found."); else { msg("Passenger updated."); refreshAll(); } }
    private void deletePassenger() { if (pId.getText().trim().isEmpty()) { msg("Enter/select Passenger ID to delete."); return; } if (passengerManager.deletePassenger(pId.getText().trim())) { msg("Passenger deleted."); clearPassengerFields(); refreshAll(); } else msg("Passenger not found."); }
    private void bookTicket() { String flightId=tFlightId.getText().trim(), passengerId=tPassengerId.getText().trim(), seat=tSeatNo.getText().trim(); if(flightId.isEmpty()||passengerId.isEmpty()||seat.isEmpty()){ msg("Enter flight ID, passenger ID and seat number."); return; } Flight flight=flightManager.findById(flightId); Passenger passenger=passengerManager.findById(passengerId); if(flight==null){ msg("Flight ID does not exist."); return; } if(passenger==null){ msg("Passenger ID does not exist."); return; } if(flight.getStatus().equalsIgnoreCase("Cancelled")){ msg("Ticket cannot be booked because this flight is cancelled."); return; } if(ticketManager.countBookedForFlight(flightId)>=flight.getTotalSeats()){ msg("No seats available on this flight."); return; } Ticket ticket=new Ticket(ticketManager.generateTicketId(), flightId, passengerId, seat, new SimpleDateFormat("yyyy-MM-dd hh:mm a").format(new Date()), "Booked"); if(!ticketManager.bookTicket(ticket)) msg("This seat is already booked on this flight."); else { msg("Ticket booked. ID: "+ticket.getTicketId()); clearTicketFields(); refreshAll(); } }
    private void cancelTicket() { if(tCancelId.getText().trim().isEmpty()){ msg("Enter Ticket ID to cancel."); return; } if(ticketManager.cancelTicket(tCancelId.getText().trim())){ msg("Ticket cancelled."); tCancelId.setText(""); refreshAll(); } else msg("Ticket not found."); }

    private void refreshAll() { loadFlights(flightManager.getAllFlights()); loadPassengers(passengerManager.getAllPassengers()); loadTickets(); loadRecentBookings(); updateDashboard(); }
    private void updateDashboard() { flightCountLabel.setText(String.valueOf(flightManager.getAllFlights().size())); passengerCountLabel.setText(String.valueOf(passengerManager.getAllPassengers().size())); int booked=0,cancelled=0; for(Ticket t:ticketManager.getAllTickets()){ if(t.getStatus().equalsIgnoreCase("Cancelled")) cancelled++; else booked++; } ticketCountLabel.setText(String.valueOf(booked)); cancelledCountLabel.setText(String.valueOf(cancelled)); }
    private void loadFlights(List<Flight> list) { if(flightModel==null)return; flightModel.setRowCount(0); for(Flight f:list) flightModel.addRow(new Object[]{f.getFlightId(),f.getAirline(),f.getSource(),f.getDestination(),f.getDepartureTime(),f.getTotalSeats(),String.format("%,.0f", f.getFare()),f.getStatus()}); }
    private void loadPassengers(List<Passenger> list) { if(passengerModel==null)return; passengerModel.setRowCount(0); for(Passenger p:list) passengerModel.addRow(new Object[]{p.getPassengerId(),p.getName(),p.getGender(),p.getPhone(),p.getPassportNo()}); }
    private void loadTickets() { if(ticketModel==null)return; ticketModel.setRowCount(0); for(Ticket t:ticketManager.getAllTickets()){ Passenger p=passengerManager.findById(t.getPassengerId()); ticketModel.addRow(new Object[]{t.getTicketId(),t.getFlightId(),p==null?t.getPassengerId():p.getName(),t.getSeatNo(),t.getBookingDate(), statusText(t.getStatus())}); } }
    private void loadRecentBookings() { if(recentBookingModel==null)return; recentBookingModel.setRowCount(0); List<Ticket> tickets=ticketManager.getAllTickets(); int added=0; for(int i=tickets.size()-1;i>=0 && added<10;i--){ Ticket t=tickets.get(i); Passenger p=passengerManager.findById(t.getPassengerId()); recentBookingModel.addRow(new Object[]{t.getTicketId(),t.getFlightId(),p==null?t.getPassengerId():p.getName(),t.getSeatNo(),statusText(t.getStatus()),t.getBookingDate()}); added++; } }
    private String statusText(String s){ return s.equalsIgnoreCase("Booked") ? "Confirmed" : s; }
    private void loadFlightToForm(JTable table){ int r=table.getSelectedRow(); if(r<0)return; fId.setText(table.getValueAt(r,0).toString()); fAirline.setText(table.getValueAt(r,1).toString()); fDeparture.setText(table.getValueAt(r,2).toString()); fArrival.setText(table.getValueAt(r,3).toString()); fTime.setText(table.getValueAt(r,4).toString()); fSeats.setText(table.getValueAt(r,5).toString()); fFare.setText(table.getValueAt(r,6).toString().replace(",", "")); fStatus.setSelectedItem(table.getValueAt(r,7).toString()); }
    private void loadPassengerToForm(JTable table){ int r=table.getSelectedRow(); if(r<0)return; pId.setText(table.getValueAt(r,0).toString()); pName.setText(table.getValueAt(r,1).toString()); pGender.setSelectedItem(table.getValueAt(r,2).toString()); pPhone.setText(table.getValueAt(r,3).toString()); pPassport.setText(table.getValueAt(r,4).toString()); }
    private void clearFlightFields(){ fId.setText(""); fAirline.setText(""); fDeparture.setText(""); fArrival.setText(""); fTime.setText(""); fSeats.setText(""); fFare.setText(""); fSearch.setText(""); fStatus.setSelectedIndex(0); }
    private void clearPassengerFields(){ pId.setText(""); pName.setText(""); pPhone.setText(""); pPassport.setText(""); pSearch.setText(""); pGender.setSelectedIndex(0); }
    private void clearTicketFields(){ tFlightId.setText(""); tPassengerId.setText(""); tSeatNo.setText(""); }
    private boolean empty(JTextField... fields){ for(JTextField f:fields) if(f.getText().trim().isEmpty()) return true; return false; }
    private void msg(String text){ JOptionPane.showMessageDialog(this, text); }

    static class GradientPanel extends JPanel { private Color c1,c2; GradientPanel(Color c1, Color c2){this.c1=c1;this.c2=c2;} protected void paintComponent(Graphics g){ Graphics2D g2=(Graphics2D)g; g2.setPaint(new GradientPaint(0,0,c1,0,getHeight(),c2)); g2.fillRect(0,0,getWidth(),getHeight()); super.paintComponent(g); } public boolean isOpaque(){return false;} }
    static class RoundedPanel extends JPanel { private Color bg; private int radius; RoundedPanel(Color bg, int radius){this.bg=bg;this.radius=radius;setOpaque(false);} protected void paintComponent(Graphics g){ Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g2.setColor(bg); g2.fillRoundRect(0,0,getWidth()-1,getHeight()-1,radius,radius); g2.dispose(); super.paintComponent(g); } }
    static class RoundBorder extends AbstractBorder { private Color color; private int thickness, radius; RoundBorder(Color c,int t,int r){color=c;thickness=t;radius=r;} public void paintBorder(Component c, Graphics g, int x, int y, int w, int h){ Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g2.setColor(color); g2.setStroke(new BasicStroke(thickness)); g2.drawRoundRect(x,y,w-1,h-1,radius,radius); g2.dispose(); } public Insets getBorderInsets(Component c){return new Insets(thickness,thickness,thickness,thickness);} }
    enum IconType { PLANE, USERS, TICKET, CROSS, HOME, CALENDAR, CLOCK, USER, BAR, GEAR, INFO, STAR, BOOK, LIGHTNING, REFRESH, SEARCH }
    static class LineIcon implements Icon { private IconType type; private Color color; private int size; LineIcon(IconType t,Color c,int s){type=t;color=c;size=s;} public int getIconWidth(){return size;} public int getIconHeight(){return size;} public void paintIcon(Component c, Graphics g, int x, int y){ Graphics2D g2=(Graphics2D)g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); g2.setColor(color); g2.setStroke(new BasicStroke(Math.max(2, size/8), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); double s=size; g2.translate(x,y); switch(type){ case PLANE: g2.draw(new Line2D.Double(s*.12,s*.50,s*.88,s*.22)); g2.draw(new Line2D.Double(s*.42,s*.39,s*.18,s*.18)); g2.draw(new Line2D.Double(s*.42,s*.39,s*.18,s*.82)); g2.draw(new Line2D.Double(s*.55,s*.34,s*.74,s*.53)); g2.draw(new Line2D.Double(s*.45,s*.48,s*.63,s*.72)); break; case USERS: g2.fill(new Ellipse2D.Double(s*.15,s*.18,s*.25,s*.25)); g2.fill(new Ellipse2D.Double(s*.55,s*.18,s*.25,s*.25)); g2.fill(new RoundRectangle2D.Double(s*.05,s*.52,s*.42,s*.28,8,8)); g2.fill(new RoundRectangle2D.Double(s*.50,s*.52,s*.42,s*.28,8,8)); break; case TICKET: g2.draw(new RoundRectangle2D.Double(s*.12,s*.25,s*.76,s*.50,6,6)); g2.draw(new Line2D.Double(s*.35,s*.25,s*.35,s*.75)); g2.draw(new Line2D.Double(s*.52,s*.40,s*.78,s*.40)); g2.draw(new Line2D.Double(s*.52,s*.58,s*.72,s*.58)); break; case CROSS: g2.draw(new Line2D.Double(s*.22,s*.22,s*.78,s*.78)); g2.draw(new Line2D.Double(s*.78,s*.22,s*.22,s*.78)); break; case HOME: g2.draw(new Line2D.Double(s*.15,s*.48,s*.50,s*.18)); g2.draw(new Line2D.Double(s*.85,s*.48,s*.50,s*.18)); g2.draw(new Rectangle2D.Double(s*.28,s*.48,s*.44,s*.36)); break; case CALENDAR: g2.draw(new RoundRectangle2D.Double(s*.18,s*.22,s*.64,s*.60,5,5)); g2.draw(new Line2D.Double(s*.18,s*.38,s*.82,s*.38)); break; case CLOCK: g2.draw(new Ellipse2D.Double(s*.18,s*.18,s*.64,s*.64)); g2.draw(new Line2D.Double(s*.50,s*.50,s*.50,s*.30)); g2.draw(new Line2D.Double(s*.50,s*.50,s*.65,s*.58)); break; case USER: g2.fill(new Ellipse2D.Double(s*.34,s*.18,s*.32,s*.32)); g2.fill(new RoundRectangle2D.Double(s*.22,s*.56,s*.56,s*.26,8,8)); break; case BAR: g2.fill(new Rectangle2D.Double(s*.18,s*.55,s*.13,s*.27)); g2.fill(new Rectangle2D.Double(s*.43,s*.35,s*.13,s*.47)); g2.fill(new Rectangle2D.Double(s*.68,s*.20,s*.13,s*.62)); break; case GEAR: g2.draw(new Ellipse2D.Double(s*.25,s*.25,s*.50,s*.50)); g2.fill(new Ellipse2D.Double(s*.43,s*.43,s*.14,s*.14)); break; case INFO: g2.draw(new Ellipse2D.Double(s*.18,s*.18,s*.64,s*.64)); g2.draw(new Line2D.Double(s*.50,s*.45,s*.50,s*.68)); g2.fill(new Ellipse2D.Double(s*.47,s*.28,s*.06,s*.06)); break; case STAR: Path2D p=new Path2D.Double(); for(int i=0;i<10;i++){ double a=-Math.PI/2+i*Math.PI/5; double r=(i%2==0)?s*.38:s*.17; double px=s*.5+Math.cos(a)*r, py=s*.5+Math.sin(a)*r; if(i==0)p.moveTo(px,py);else p.lineTo(px,py);} p.closePath(); g2.fill(p); break; case BOOK: g2.draw(new Rectangle2D.Double(s*.18,s*.22,s*.28,s*.58)); g2.draw(new Rectangle2D.Double(s*.54,s*.22,s*.28,s*.58)); break; case LIGHTNING: Path2D z=new Path2D.Double(); z.moveTo(s*.55,s*.08);z.lineTo(s*.28,s*.55);z.lineTo(s*.48,s*.55);z.lineTo(s*.37,s*.92);z.lineTo(s*.72,s*.42);z.lineTo(s*.52,s*.42);z.closePath(); g2.fill(z); break; case REFRESH: g2.draw(new Arc2D.Double(s*.20,s*.20,s*.60,s*.60,40,250,Arc2D.OPEN)); g2.draw(new Line2D.Double(s*.72,s*.20,s*.80,s*.42)); g2.draw(new Line2D.Double(s*.72,s*.20,s*.52,s*.22)); break; case SEARCH: g2.draw(new Ellipse2D.Double(s*.18,s*.18,s*.48,s*.48)); g2.draw(new Line2D.Double(s*.58,s*.58,s*.82,s*.82)); break; } g2.dispose(); } }
    static class ZebraRenderer extends DefaultTableCellRenderer { public Component getTableCellRendererComponent(JTable table,Object value,boolean selected,boolean focus,int row,int col){ Component comp=super.getTableCellRendererComponent(table,value,selected,focus,row,col); comp.setFont(new Font("Segoe UI", Font.PLAIN, 12)); if(!selected) comp.setBackground(row%2==0?Color.WHITE:new Color(249,251,255)); setBorder(new EmptyBorder(0,9,0,9)); return comp; } }
    static class StatusRenderer extends DefaultTableCellRenderer { public Component getTableCellRendererComponent(JTable table,Object value,boolean selected,boolean focus,int row,int col){ JLabel l=(JLabel)super.getTableCellRendererComponent(table,value,selected,focus,row,col); String v=value==null?"":value.toString(); l.setHorizontalAlignment(SwingConstants.CENTER); l.setFont(new Font("Segoe UI", Font.BOLD, 11)); if(!selected){ if(v.equalsIgnoreCase("Cancelled")){ l.setForeground(new Color(220,60,60)); l.setBackground(new Color(255,235,235)); } else { l.setForeground(new Color(30,145,90)); l.setBackground(new Color(225,250,238)); } } l.setBorder(new EmptyBorder(0,5,0,5)); return l; } }
}
