import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class CinemaGUI extends JFrame {
    // Soft light color palette
    private static final Color BG_COLOR = new Color(244, 246, 249);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color BORDER_COLOR = new Color(218, 226, 235);
    private static final Color HEADER_COLOR = new Color(51, 78, 104);
    private static final Color TEXT_DARK = new Color(36, 48, 60);
    private static final Color TEXT_MUTED = new Color(102, 117, 132);

    private static final Color BLUE_MAIN = new Color(47, 102, 144);
    private static final Color BLUE_LIGHT = new Color(232, 241, 248);
    private static final Color TEAL_MAIN = new Color(42, 127, 98);
    private static final Color TEAL_LIGHT = new Color(230, 244, 239);
    private static final Color ROSE_MAIN = new Color(184, 74, 82);
    private static final Color ROSE_LIGHT = new Color(252, 238, 238);
    private static final Color AMBER_MAIN = new Color(196, 125, 22);
    private static final Color AMBER_LIGHT = new Color(254, 245, 224);

    private static final String[] MOVIES = {
        "Interstellar", "Inception", "Dune: Part Two",
        "The Matrix", "Oppenheimer", "The Dark Knight"
    };
    private static final String[] SHOW_TIMES = {
        "09:30", "11:00", "13:00", "14:15", "16:20", "18:45", "20:00", "21:30", "22:15"
    };
    private static final String[] SEAT_ROWS = {"A", "B", "C", "D"};
    private static final int SEAT_COLS = 8;

    private final CinemaSystem cinema = new CinemaSystem();
    private boolean sortedView = false;
    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

    // Summary labels
    private JLabel ticketCountLabel;
    private JLabel queueCountLabel;
    private JLabel cancelCountLabel;
    private JLabel processedCountLabel;
    private JLabel statusLabel;

    // Ticket tab components
    private JTextField customerField;
    private JComboBox<String> movieBox;
    private JTextField seatField;
    private JComboBox<String> showTimeBox;
    private JTextField searchIdField;
    private DefaultTableModel ticketTableModel;
    private JTable ticketTable;
    private JLabel ticketModeLabel;

    // Queue tab components
    private JComboBox<String> queueMovieBox;
    private JTextField assignSeatField;
    private JComboBox<String> assignTimeBox;
    private DefaultTableModel queueTableModel;

    // Cancellation tab components
    private DefaultTableModel cancelTableModel;

    // Seat map tab components
    private JComboBox<String> mapMovieBox;
    private JComboBox<String> mapTimeBox;
    private JPanel seatGridPanel;
    private JLabel seatInfoLabel;

    public CinemaGUI() {
        super("Cinema Ticket & Seat Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 680);
        setMinimumSize(new Dimension(860, 580));
        setLocationRelativeTo(null);

        getContentPane().setBackground(BG_COLOR);
        setLayout(new BorderLayout(0, 0));

        add(createHeaderPanel(), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(12, 12));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setBorder(new EmptyBorder(14, 16, 10, 16));
        centerPanel.add(createSummaryPanel(), BorderLayout.NORTH);
        centerPanel.add(createTabs(), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        add(createStatusBar(), BorderLayout.SOUTH);

        refreshAll();
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(HEADER_COLOR);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Cinema Ticket & Seat Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Linked List  •  Waiting Queue (FIFO)  •  Cancellation Stack (LIFO)  •  Insertion Sort");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(new Color(208, 222, 236));

        titleBox.add(title);
        titleBox.add(Box.createVerticalStrut(3));
        titleBox.add(subtitle);

        JButton demoBtn = makeButton("Load Demo Data", new Color(82, 128, 166), Color.WHITE);
        demoBtn.addActionListener(e -> loadDemoData());

        header.add(titleBox, BorderLayout.WEST);
        header.add(demoBtn, BorderLayout.EAST);
        return header;
    }

    private JPanel createSummaryPanel() {
        JPanel row = new JPanel(new GridLayout(1, 4, 12, 0));
        row.setOpaque(false);

        ticketCountLabel = new JLabel("0");
        queueCountLabel = new JLabel("0");
        cancelCountLabel = new JLabel("0");
        processedCountLabel = new JLabel("0");

        row.add(makeStatCard("Active Tickets", ticketCountLabel, BLUE_MAIN, BLUE_LIGHT));
        row.add(makeStatCard("Waiting Queue", queueCountLabel, TEAL_MAIN, TEAL_LIGHT));
        row.add(makeStatCard("Cancelled Stack", cancelCountLabel, ROSE_MAIN, ROSE_LIGHT));
        row.add(makeStatCard("Processed Requests", processedCountLabel, AMBER_MAIN, AMBER_LIGHT));
        return row;
    }

    private JPanel makeStatCard(String label, JLabel valueLabel, Color accent, Color tint) {
        JPanel card = new JPanel(new BorderLayout(8, 4));
        card.setBackground(CARD_COLOR);
        card.setBorder(new CompoundBorder(
                new MatteBorder(0, 4, 0, 0, accent),
                new CompoundBorder(
                        new LineBorder(BORDER_COLOR, 1),
                        new EmptyBorder(10, 14, 10, 14)
                )
        ));

        JLabel title = new JLabel(label);
        title.setFont(new Font("SansSerif", Font.PLAIN, 12));
        title.setForeground(TEXT_MUTED);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        valueLabel.setForeground(accent);

        JPanel badge = new JPanel();
        badge.setBackground(tint);
        badge.setPreferredSize(new Dimension(10, 10));

        card.add(title, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JTabbedPane createTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.setBackground(CARD_COLOR);

        tabs.addTab("  Tickets (List)  ", createTicketsTab());
        tabs.addTab("  Waiting Queue (FIFO)  ", createQueueTab());
        tabs.addTab("  Cancellations (LIFO)  ", createCancellationsTab());
        tabs.addTab("  Seat Map  ", createSeatMapTab());
        return tabs;
    }

    private JPanel createTicketsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Top input card
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BLUE_LIGHT);
        formPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(196, 214, 230), 1),
                new EmptyBorder(10, 12, 10, 12)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 6, 3, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        customerField = new JTextField(13);
        movieBox = new JComboBox<>(MOVIES);
        movieBox.setEditable(true);
        seatField = new JTextField("A01", 6);
        showTimeBox = new JComboBox<>(SHOW_TIMES);
        showTimeBox.setEditable(true);
        showTimeBox.setSelectedItem("18:45");

        addFormItem(formPanel, gbc, 0, 0, "Customer Name", customerField);
        addFormItem(formPanel, gbc, 1, 0, "Movie", movieBox);
        addFormItem(formPanel, gbc, 2, 0, "Seat (e.g. A01)", seatField);
        addFormItem(formPanel, gbc, 3, 0, "Show Time", showTimeBox);

        JButton addBtn = makeButton("Add Ticket", BLUE_MAIN, Color.WHITE);
        addBtn.addActionListener(e -> handleAddTicket());
        gbc.gridx = 4;
        gbc.gridy = 1;
        gbc.weightx = 0;
        formPanel.add(addBtn, gbc);

        // Table
        ticketTableModel = new DefaultTableModel(
                new String[]{"ID", "Customer", "Movie", "Seat", "Show Time"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ticketTable = new JTable(ticketTableModel);
        styleTable(ticketTable, BLUE_LIGHT);

        ticketTable.getSelectionModel().addListSelectionListener(e -> {
            int row = ticketTable.getSelectedRow();
            if (row >= 0) {
                searchIdField.setText(String.valueOf(ticketTableModel.getValueAt(row, 0)));
            }
        });

        // Bottom actions
        JPanel actionBar = new JPanel(new BorderLayout(8, 0));
        actionBar.setOpaque(false);

        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        leftActions.setOpaque(false);
        leftActions.add(new JLabel("Ticket ID:"));
        searchIdField = new JTextField(6);
        leftActions.add(searchIdField);

        JButton findBtn = makeButton("Find", new Color(226, 232, 240), TEXT_DARK);
        findBtn.addActionListener(e -> handleFindTicket());
        JButton cancelBtn = makeButton("Cancel Ticket", ROSE_MAIN, Color.WHITE);
        cancelBtn.addActionListener(e -> handleCancelTicket());
        leftActions.add(findBtn);
        leftActions.add(cancelBtn);

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        rightActions.setOpaque(false);
        ticketModeLabel = new JLabel("Order: List order");
        ticketModeLabel.setForeground(TEXT_MUTED);
        ticketModeLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));

        JButton sortBtn = makeButton("Sort by Show Time", AMBER_MAIN, Color.WHITE);
        sortBtn.addActionListener(e -> {
            sortedView = true;
            refreshTicketsTable();
            setStatus("Tickets sorted by show time using Insertion Sort.");
        });
        JButton listOrderBtn = makeButton("Original Order", new Color(226, 232, 240), TEXT_DARK);
        listOrderBtn.addActionListener(e -> {
            sortedView = false;
            refreshTicketsTable();
            setStatus("Showing tickets in original linked list order.");
        });

        rightActions.add(ticketModeLabel);
        rightActions.add(sortBtn);
        rightActions.add(listOrderBtn);

        actionBar.add(leftActions, BorderLayout.WEST);
        actionBar.add(rightActions, BorderLayout.EAST);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(ticketTable), BorderLayout.CENTER);
        panel.add(actionBar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createQueueTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        topBar.setBackground(TEAL_LIGHT);
        topBar.setBorder(new LineBorder(new Color(188, 224, 211), 1));

        queueMovieBox = new JComboBox<>(MOVIES);
        queueMovieBox.setEditable(true);
        JButton enqueueBtn = makeButton("Add Waiting Request", TEAL_MAIN, Color.WHITE);
        enqueueBtn.addActionListener(e -> handleEnqueue());

        JButton peekBtn = makeButton("Peek Front", new Color(226, 232, 240), TEXT_DARK);
        peekBtn.addActionListener(e -> handlePeekQueue());

        JButton dequeueOnlyBtn = makeButton("Dequeue Only", new Color(110, 128, 145), Color.WHITE);
        dequeueOnlyBtn.addActionListener(e -> handleDequeueOnly());

        topBar.add(new JLabel("Movie:"));
        topBar.add(queueMovieBox);
        topBar.add(enqueueBtn);
        topBar.add(Box.createHorizontalStrut(8));
        topBar.add(peekBtn);
        topBar.add(dequeueOnlyBtn);

        queueTableModel = new DefaultTableModel(
                new String[]{"Position", "Customer ID", "Movie", "Request Time"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable queueTable = new JTable(queueTableModel);
        styleTable(queueTable, TEAL_LIGHT);

        // Assign seat to next waiting customer
        JPanel assignBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        assignBar.setBackground(new Color(248, 250, 252));
        assignBar.setBorder(new LineBorder(BORDER_COLOR, 1));

        assignSeatField = new JTextField("B05", 6);
        assignTimeBox = new JComboBox<>(SHOW_TIMES);
        assignTimeBox.setEditable(true);
        assignTimeBox.setSelectedItem("20:00");
        JButton seatNextBtn = makeButton("Assign Seat & Issue Ticket (FIFO)", TEAL_MAIN, Color.WHITE);
        seatNextBtn.addActionListener(e -> handleSeatNextCustomer());

        assignBar.add(new JLabel("Next Customer Seat:"));
        assignBar.add(assignSeatField);
        assignBar.add(new JLabel("Show Time:"));
        assignBar.add(assignTimeBox);
        assignBar.add(seatNextBtn);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(queueTable), BorderLayout.CENTER);
        panel.add(assignBar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createCancellationsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        topBar.setBackground(ROSE_LIGHT);
        topBar.setBorder(new LineBorder(new Color(235, 198, 200), 1));

        JLabel info = new JLabel("Most recently cancelled ticket appears at the TOP (LIFO).");
        info.setForeground(ROSE_MAIN);
        info.setFont(new Font("SansSerif", Font.BOLD, 12));

        JButton peekBtn = makeButton("Peek Top", new Color(226, 232, 240), TEXT_DARK);
        peekBtn.addActionListener(e -> handlePeekStack());

        JButton popBtn = makeButton("Pop Top Record", ROSE_MAIN, Color.WHITE);
        popBtn.addActionListener(e -> handlePopStack());

        topBar.add(info);
        topBar.add(Box.createHorizontalStrut(12));
        topBar.add(peekBtn);
        topBar.add(popBtn);

        cancelTableModel = new DefaultTableModel(
                new String[]{"Stack Order", "Ticket ID", "Customer", "Cancellation Time"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable cancelTable = new JTable(cancelTableModel);
        styleTable(cancelTable, ROSE_LIGHT);

        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(cancelTable), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSeatMapTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        controls.setBackground(AMBER_LIGHT);
        controls.setBorder(new LineBorder(new Color(238, 218, 178), 1));

        mapMovieBox = new JComboBox<>(MOVIES);
        mapTimeBox = new JComboBox<>(SHOW_TIMES);
        mapTimeBox.setSelectedItem("21:30");
        JButton refreshMapBtn = makeButton("Refresh Map", AMBER_MAIN, Color.WHITE);
        refreshMapBtn.addActionListener(e -> refreshSeatMap());
        mapMovieBox.addActionListener(e -> refreshSeatMap());
        mapTimeBox.addActionListener(e -> refreshSeatMap());

        controls.add(new JLabel("Movie:"));
        controls.add(mapMovieBox);
        controls.add(new JLabel("Show Time:"));
        controls.add(mapTimeBox);
        controls.add(refreshMapBtn);

        seatGridPanel = new JPanel(new GridLayout(SEAT_ROWS.length, SEAT_COLS, 8, 8));
        seatGridPanel.setBackground(CARD_COLOR);
        seatGridPanel.setBorder(new EmptyBorder(18, 30, 18, 30));

        JPanel screenWrapper = new JPanel(new BorderLayout(0, 10));
        screenWrapper.setBackground(CARD_COLOR);
        JLabel screen = new JLabel("SCREEN", SwingConstants.CENTER);
        screen.setOpaque(true);
        screen.setBackground(new Color(226, 232, 240));
        screen.setForeground(TEXT_DARK);
        screen.setFont(new Font("SansSerif", Font.BOLD, 12));
        screen.setBorder(new EmptyBorder(6, 0, 6, 0));
        screenWrapper.add(screen, BorderLayout.NORTH);
        screenWrapper.add(seatGridPanel, BorderLayout.CENTER);

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 4));
        legend.setOpaque(false);
        legend.add(makeLegendDot("Available (click to fill Ticket tab)", TEAL_LIGHT, TEAL_MAIN));
        legend.add(makeLegendDot("Occupied", ROSE_LIGHT, ROSE_MAIN));
        seatInfoLabel = new JLabel(" ");
        seatInfoLabel.setForeground(TEXT_MUTED);
        legend.add(seatInfoLabel);

        panel.add(controls, BorderLayout.NORTH);
        panel.add(screenWrapper, BorderLayout.CENTER);
        panel.add(legend, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel makeLegendDot(String text, Color bg, Color border) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        p.setOpaque(false);
        JLabel box = new JLabel("  ");
        box.setOpaque(true);
        box.setBackground(bg);
        box.setBorder(new LineBorder(border, 1));
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.PLAIN, 12));
        label.setForeground(TEXT_DARK);
        p.add(box);
        p.add(label);
        return p;
    }

    private JPanel createStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(235, 240, 246));
        bar.setBorder(new CompoundBorder(
                new MatteBorder(1, 0, 0, 0, BORDER_COLOR),
                new EmptyBorder(6, 16, 6, 16)
        ));
        statusLabel = new JLabel("Ready. Add a ticket or click 'Load Demo Data' to test.");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(TEXT_DARK);
        bar.add(statusLabel, BorderLayout.WEST);
        return bar;
    }

    // --- Event handlers ---

    private void handleAddTicket() {
        String customer = customerField.getText().trim();
        String movie = String.valueOf(movieBox.getSelectedItem()).trim();
        String seat = seatField.getText().trim().toUpperCase();
        String showTime = String.valueOf(showTimeBox.getSelectedItem()).trim();

        if (customer.isEmpty() || movie.isEmpty() || seat.isEmpty() || showTime.isEmpty()) {
            showWarn("Please fill in customer name, movie, seat number, and show time.");
            return;
        }
        if (cinema.isSeatTaken(movie, seat, showTime)) {
            showWarn("Seat " + seat + " is already taken for " + movie + " at " + showTime + ".");
            return;
        }

        int newId = cinema.getNextTicketId();
        Ticket ticket = new Ticket(newId, customer, movie, seat, showTime);
        if (cinema.addTicket(ticket)) {
            customerField.setText("");
            refreshAll();
            setStatus("Added ticket #" + newId + " for " + customer + " (" + movie + ", " + seat + " at " + showTime + ").");
        } else {
            showWarn("Could not add ticket (duplicate ID).");
        }
    }

    private void handleFindTicket() {
        Integer id = parseId(searchIdField.getText());
        if (id == null) {
            return;
        }
        Ticket found = cinema.findTicket(id);
        if (found == null) {
            setStatus("Ticket ID " + id + " not found.");
            JOptionPane.showMessageDialog(this, "No ticket found with ID: " + id,
                    "Not Found", JOptionPane.INFORMATION_MESSAGE);
        } else {
            setStatus("Found -> " + found);
            JOptionPane.showMessageDialog(this, found.toString(),
                    "Ticket Found", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleCancelTicket() {
        Integer id = parseId(searchIdField.getText());
        if (id == null) {
            return;
        }
        CancellationRecord record = cinema.cancelTicket(id);
        if (record == null) {
            showWarn("No active ticket found with ID: " + id);
            return;
        }
        searchIdField.setText("");
        refreshAll();
        setStatus("Cancelled ticket #" + record.getTicketId() + " (" + record.getCustomerName() + ") and pushed to stack.");
    }

    private void handleEnqueue() {
        String movie = String.valueOf(queueMovieBox.getSelectedItem()).trim();
        if (movie.isEmpty()) {
            showWarn("Please select or enter a movie name.");
            return;
        }
        int customerId = cinema.getNextCustomerId();
        SeatRequest req = new SeatRequest(customerId, movie, System.currentTimeMillis());
        cinema.addSeatRequest(req);
        refreshAll();
        setStatus("Added waiting request for Customer " + customerId + " (" + movie + ").");
    }

    private void handlePeekQueue() {
        SeatRequest next = cinema.peekNextRequest();
        if (next == null) {
            setStatus("Waiting queue is empty.");
            JOptionPane.showMessageDialog(this, "Waiting queue is empty.",
                    "Queue Front", JOptionPane.INFORMATION_MESSAGE);
        } else {
            setStatus("Front of queue -> " + next);
            JOptionPane.showMessageDialog(this, next.toString(),
                    "Queue Front (Next to Serve)", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleDequeueOnly() {
        SeatRequest processed = cinema.processWaitingCustomer();
        if (processed == null) {
            showWarn("Waiting queue is empty.");
            return;
        }
        refreshAll();
        setStatus("Dequeued Customer " + processed.getCustomerId() + " (" + processed.getMovieName() + ").");
    }

    private void handleSeatNextCustomer() {
        SeatRequest next = cinema.peekNextRequest();
        if (next == null) {
            showWarn("Waiting queue is empty.");
            return;
        }
        String seat = assignSeatField.getText().trim().toUpperCase();
        String time = String.valueOf(assignTimeBox.getSelectedItem()).trim();
        if (seat.isEmpty() || time.isEmpty()) {
            showWarn("Please enter a seat number and show time.");
            return;
        }
        if (cinema.isSeatTaken(next.getMovieName(), seat, time)) {
            showWarn("Seat " + seat + " is already taken for " + next.getMovieName() + " at " + time + ".");
            return;
        }
        Ticket ticket = cinema.processWaitingCustomer(seat, time);
        if (ticket != null) {
            refreshAll();
            setStatus("Assigned seat " + seat + " to waiting customer -> " + ticket);
        }
    }

    private void handlePeekStack() {
        CancellationRecord top = cinema.peekLastCancellation();
        if (top == null) {
            setStatus("Cancellation stack is empty.");
            JOptionPane.showMessageDialog(this, "Cancellation stack is empty.",
                    "Stack Top", JOptionPane.INFORMATION_MESSAGE);
        } else {
            setStatus("Top of stack -> " + top);
            JOptionPane.showMessageDialog(this, top.toString(),
                    "Most Recent Cancellation", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handlePopStack() {
        CancellationRecord popped = cinema.popLastCancellation();
        if (popped == null) {
            showWarn("Cancellation stack is empty.");
            return;
        }
        refreshAll();
        setStatus("Popped cancellation record for Ticket #" + popped.getTicketId() + " (" + popped.getCustomerName() + ").");
    }

    private void loadDemoData() {
        cinema.addTicket(new Ticket(101, "Deniz Kaya", "Interstellar", "A04", "21:30"));
        cinema.addTicket(new Ticket(102, "Mert Demir", "Inception", "B04", "14:15"));
        cinema.addTicket(new Ticket(103, "Ece Aydin", "Dune: Part Two", "C07", "09:30"));
        cinema.addTicket(new Ticket(104, "Kerem Yilmaz", "The Matrix", "A05", "18:45"));
        cinema.addTicket(new Ticket(105, "Selin Arslan", "Oppenheimer", "D02", "11:00"));
        cinema.addTicket(new Ticket(106, "Emre Sahin", "Interstellar", "B06", "21:30"));

        cinema.addSeatRequest(new SeatRequest(201, "Interstellar", System.currentTimeMillis() - 50000));
        cinema.addSeatRequest(new SeatRequest(202, "Inception", System.currentTimeMillis() - 35000));
        cinema.addSeatRequest(new SeatRequest(203, "Dune: Part Two", System.currentTimeMillis() - 20000));

        cinema.addCancellationRecord(new CancellationRecord(98, "Ayse Yildiz", System.currentTimeMillis() - 80000));
        cinema.addCancellationRecord(new CancellationRecord(99, "Can Aksoy", System.currentTimeMillis() - 15000));

        refreshAll();
        setStatus("Demo data loaded: tickets, waiting requests, and cancellation records added.");
    }

    // --- Refresh helpers ---

    private void refreshAll() {
        ticketCountLabel.setText(String.valueOf(cinema.getTicketCount()));
        queueCountLabel.setText(String.valueOf(cinema.getQueueSize()));
        cancelCountLabel.setText(String.valueOf(cinema.getCancellationCount()));
        processedCountLabel.setText(String.valueOf(cinema.getProcessedRequestCount()));

        refreshTicketsTable();
        refreshQueueTable();
        refreshCancelTable();
        refreshSeatMap();
    }

    private void refreshTicketsTable() {
        ticketTableModel.setRowCount(0);
        Ticket[] tickets = sortedView ? cinema.sortTickets() : cinema.getAllTickets();
        ticketModeLabel.setText(sortedView ? "Order: Sorted by show time" : "Order: List order");
        for (Ticket t : tickets) {
            ticketTableModel.addRow(new Object[]{
                t.getTicketId(), t.getCustomer(), t.getMovieName(), t.getSeatNumber(), t.getShowTime()
            });
        }
    }

    private void refreshQueueTable() {
        queueTableModel.setRowCount(0);
        SeatRequest[] requests = cinema.getAllSeatRequests();
        for (int i = 0; i < requests.length; i++) {
            SeatRequest r = requests[i];
            String pos = (i == 0) ? "1 (FRONT)" : String.valueOf(i + 1);
            queueTableModel.addRow(new Object[]{
                pos, r.getCustomerId(), r.getMovieName(), formatTime(r.getRequestTime())
            });
        }
    }

    private void refreshCancelTable() {
        cancelTableModel.setRowCount(0);
        CancellationRecord[] records = cinema.getAllCancellations();
        for (int i = 0; i < records.length; i++) {
            CancellationRecord c = records[i];
            String pos = (i == 0) ? "TOP" : "#" + (i + 1);
            cancelTableModel.addRow(new Object[]{
                pos, c.getTicketId(), c.getCustomerName(), formatTime(c.getCancellationTime())
            });
        }
    }

    private void refreshSeatMap() {
        if (seatGridPanel == null) {
            return;
        }
        String movie = String.valueOf(mapMovieBox.getSelectedItem());
        String time = String.valueOf(mapTimeBox.getSelectedItem());
        seatGridPanel.removeAll();

        int takenCount = 0;
        for (String row : SEAT_ROWS) {
            for (int col = 1; col <= SEAT_COLS; col++) {
                String seat = String.format("%s%02d", row, col);
                boolean taken = cinema.isSeatTaken(movie, seat, time);
                if (taken) {
                    takenCount++;
                }

                JButton seatBtn = new JButton(seat);
                seatBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
                seatBtn.setFocusPainted(false);
                seatBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                if (taken) {
                    seatBtn.setBackground(ROSE_LIGHT);
                    seatBtn.setForeground(ROSE_MAIN);
                    seatBtn.setBorder(new LineBorder(ROSE_MAIN, 1));
                    seatBtn.setToolTipText("Occupied for " + movie + " at " + time);
                    seatBtn.addActionListener(e -> setStatus("Seat " + seat + " is occupied for " + movie + " at " + time + "."));
                } else {
                    seatBtn.setBackground(TEAL_LIGHT);
                    seatBtn.setForeground(TEAL_MAIN);
                    seatBtn.setBorder(new LineBorder(TEAL_MAIN, 1));
                    seatBtn.setToolTipText("Available - click to select");
                    seatBtn.addActionListener(e -> {
                        seatField.setText(seat);
                        movieBox.setSelectedItem(movie);
                        showTimeBox.setSelectedItem(time);
                        assignSeatField.setText(seat);
                        assignTimeBox.setSelectedItem(time);
                        setStatus("Selected seat " + seat + " (" + movie + " at " + time + ") in form.");
                    });
                }
                seatGridPanel.add(seatBtn);
            }
        }
        seatInfoLabel.setText("  |  Occupied: " + takenCount + " / " + (SEAT_ROWS.length * SEAT_COLS));
        seatGridPanel.revalidate();
        seatGridPanel.repaint();
    }

    // --- UI helper methods ---

    private void addFormItem(JPanel panel, GridBagConstraints gbc, int col, int row, String label, JComponent comp) {
        gbc.gridx = col;
        gbc.gridy = row;
        gbc.weightx = 1.0;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setForeground(TEXT_DARK);
        panel.add(lbl, gbc);

        gbc.gridy = row + 1;
        panel.add(comp, gbc);
    }

    private JButton makeButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(7, 13, 7, 13));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private void styleTable(JTable table, Color selectionBg) {
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setSelectionBackground(selectionBg);
        table.setSelectionForeground(TEXT_DARK);
        table.setGridColor(new Color(230, 236, 242));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setBackground(new Color(237, 242, 247));
        header.setForeground(TEXT_DARK);
        header.setPreferredSize(new Dimension(0, 32));
    }

    private Integer parseId(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            showWarn("Please enter a valid numeric Ticket ID.");
            return null;
        }
    }

    private String formatTime(long millis) {
        return timeFormat.format(new Date(millis));
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private void showWarn(String message) {
        setStatus(message);
        JOptionPane.showMessageDialog(this, message, "Notice", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new CinemaGUI().setVisible(true));
    }
}