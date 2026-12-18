import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VotingSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(VotingSystem::start);
    }

    private static void start() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }
        UIManager.put("TabbedPane.selected", new Color(0xFDE68A));

        VoterData voters = new VoterData();
        CandidateList candidates = new CandidateList();
        ActivityStack log = new ActivityStack();

        candidates.add(1, "Ali");
        candidates.add(2, "Sara");
        candidates.add(3, "Ahmed");

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(Theme.BOLD);
        tabs.addTab("Voters", new VoterPanel(voters, log));
        tabs.addTab("Voting Booth", new BoothPanel(voters, candidates, log));
        tabs.addTab("Admin & Results", new AdminPanel(candidates, log));

        JLabel title = new JLabel("Online Voting System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(Theme.NAVY);
        title.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, new Color(0xFBBF24)));
        title.setPreferredSize(new Dimension(0, 65));

        JFrame frame = new JFrame("Online Voting System");
        frame.add(title, BorderLayout.NORTH);
        frame.add(tabs, BorderLayout.CENTER);
        frame.setSize(760, 620);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

class Theme {
    static final Color NAVY = new Color(0x1E1B4B);
    static final Color TEAL = new Color(0x0F766E);
    static final Color PURPLE = new Color(0x6D28D9);
    static final Color ORANGE = new Color(0xC2410C);
    static final Color RED = new Color(0xBE123C);
    static final Font BOLD = new Font("SansSerif", Font.BOLD, 14);
    static final Font PLAIN = new Font("SansSerif", Font.PLAIN, 14);

    static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setOpaque(true);
        b.setFont(BOLD);
        b.setBorder(BorderFactory.createEmptyBorder(9, 14, 9, 14));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    static JTextField field() {
        JTextField f = new JTextField();
        f.setFont(PLAIN);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0x94A3B8)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return f;
    }

    static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(BOLD);
        l.setForeground(NAVY);
        return l;
    }

    static JTextArea output(Color accent) {
        JTextArea a = new JTextArea();
        a.setEditable(false);
        a.setFont(new Font("Monospaced", Font.PLAIN, 14));
        a.setForeground(NAVY);
        a.setBackground(Color.WHITE);
        a.setBorder(BorderFactory.createMatteBorder(0, 6, 0, 0, accent));
        a.setMargin(new Insets(10, 10, 10, 10));
        return a;
    }

    static void style(JPanel p, Color background) {
        p.setLayout(new BorderLayout(10, 10));
        p.setBackground(background);
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
    }

    static JPanel grid(int rows) {
        JPanel g = new JPanel(new GridLayout(rows, 2, 10, 10));
        g.setOpaque(false);
        return g;
    }
}

class InvalidInputException extends Exception {
    InvalidInputException(String message) { super(message); }
}

class Check {
    static int number(String text, String what, int min, int max) throws InvalidInputException {
        text = text.trim();
        if (text.isEmpty()) throw new InvalidInputException(what + " is empty.");
        String error = what + " must be a whole number from " + min + " to " + max + ".";
        try {
            int value = Integer.parseInt(text);
            if (value < min || value > max) throw new InvalidInputException(error);
            return value;
        } catch (NumberFormatException ex) {
            throw new InvalidInputException(error);
        }
    }

    static String name(String text) throws InvalidInputException {
        text = text.trim();
        if (!text.matches("\\p{L}[\\p{L} .'-]{1,29}"))
            throw new InvalidInputException("Name must be 2 to 30 letters (no digits).");
        return text;
    }
}

// MEMBER 1: Hash table (quadratic probing) and binary search tree
class VoterData {
    static class Voter {
        int id;
        String name;
        int age;
        boolean inQueue, hasVoted;
        Voter left, right;

        Voter(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return name + " (ID: " + id + ")";
        }
    }

    private final int SIZE = 101;
    private final int MAX = 50;
    private final Voter[] table = new Voter[SIZE];
    private Voter root = null;
    private int count = 0;
    private int nextId = 1001; // IDs are assigned automatically by the system

    public Voter search(int id) {
        if (id <= 0) return null;
        for (int i = 0; i < SIZE; i++) {
            int index = (id % SIZE + i * i) % SIZE;
            if (table[index] == null) return null;
            if (table[index].id == id) return table[index];
        }
        return null;
    }

    public boolean isFull() { return count == MAX; }

    // Returns the newly registered voter, including their automatically assigned ID.
    public Voter register(String name, int age) {
        if (count == MAX) return null;

        int id = nextId++;
        Voter v = new Voter(id, name, age);
        boolean inserted = false;
        for (int i = 0; i < SIZE; i++) {
            int index = (id % SIZE + i * i) % SIZE;
            if (table[index] == null) {
                table[index] = v;
                inserted = true;
                break;
            }
        }
        if (!inserted) return null;

        root = insert(root, v);
        count++;
        return v;
    }

    private Voter insert(Voter node, Voter v) {
        if (node == null) return v;
        if (v.id < node.id) node.left = insert(node.left, v);
        else node.right = insert(node.right, v);
        return node;
    }

    public List<Voter> allVoters() {
        List<Voter> result = new ArrayList<>();
        collectInOrder(root, result);
        return result;
    }

    private void collectInOrder(Voter node, List<Voter> result) {
        if (node == null) return;
        collectInOrder(node.left, result);
        result.add(node);
        collectInOrder(node.right, result);
    }

    public String sortedList() {
        if (count == 0) return "No voters registered.";
        StringBuilder text = new StringBuilder("REGISTERED VOTERS (sorted by ID)\n\n");
        for (Voter v : allVoters()) {
            text.append("ID: ").append(v.id)
                    .append("   Name: ").append(v.name)
                    .append("   Age: ").append(v.age)
                    .append(v.hasVoted ? "   - Voted" : "   - Not voted")
                    .append(v.inQueue ? "   - In queue" : "")
                    .append('\n');
        }
        return text.toString();
    }
}

// MEMBER 1: Voter registration screen
class VoterPanel extends JPanel {
    public VoterPanel(VoterData voters, ActivityStack log) {
        Theme.style(this, new Color(0xCCFBF1));
        JTextField nameField = Theme.field();
        JTextField ageField = Theme.field();
        JButton register = Theme.button("Register Voter", Theme.TEAL);
        JButton showAll = Theme.button("Show All Voters", Theme.NAVY);
        JTextArea output = Theme.output(Theme.TEAL);

        JPanel form = Theme.grid(3);
        form.add(Theme.label("Voter name:"));
        form.add(nameField);
        form.add(Theme.label("Age (18+):"));
        form.add(ageField);
        form.add(register);
        form.add(showAll);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        register.addActionListener(e -> {
            try {
                String name = Check.name(nameField.getText());
                int age = Check.number(ageField.getText(), "Age", 18, 120);
                if (voters.isFull()) throw new InvalidInputException("The voter list is full.");

                VoterData.Voter newVoter = voters.register(name, age);
                if (newVoter == null) throw new InvalidInputException("Could not register voter. Please try again.");

                log.push("Registered " + newVoter.name + " with ID " + newVoter.id);
                output.setText("VOTER REGISTERED SUCCESSFULLY!\n\n"
                        + "Name: " + newVoter.name + "\n"
                        + "Age: " + newVoter.age + "\n"
                        + "Assigned Voter ID: " + newVoter.id
                        + "\n\nPlease remember this ID for your records.");
                nameField.setText("");
                ageField.setText("");
            } catch (InvalidInputException ex) {
                output.setText(ex.getMessage());
            }
        });

        showAll.addActionListener(e -> output.setText(voters.sortedList()));
    }
}

// MEMBER 2: Queue of voters waiting to vote (FIFO)
class VoterQueue {
    private static class Node {
        VoterData.Voter voter;
        Node next;
        Node(VoterData.Voter voter) { this.voter = voter; }
    }

    private Node front, rear;
    private int size = 0;

    public void enqueue(VoterData.Voter v) {
        Node node = new Node(v);
        if (rear == null) front = rear = node;
        else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    public VoterData.Voter peek() {
        return front == null ? null : front.voter;
    }

    public void dequeue() {
        if (front == null) return;
        front = front.next;
        size--;
        if (front == null) rear = null;
    }

    public boolean isEmpty() { return front == null; }

    public String show() {
        if (front == null) return "THE QUEUE IS EMPTY.\nNo voters are waiting.";
        StringBuilder text = new StringBuilder("VOTING QUEUE (FIRST IN, FIRST OUT)\n\n");
        int position = 1;
        for (Node n = front; n != null; n = n.next) {
            text.append(position == 1 ? "FRONT -> " : "         ")
                    .append(position).append(". ")
                    .append(n.voter.name).append(" (ID: ").append(n.voter.id).append(")");
            if (n == rear) text.append(" <- REAR");
            text.append('\n');
            position++;
        }
        text.append("\nTotal waiting: ").append(size);
        return text.toString();
    }
}

// MEMBER 2: Voting booth screen
class BoothPanel extends JPanel {
    private final JComboBox<VoterData.Voter> voterSelector = new JComboBox<>();

    public BoothPanel(VoterData voters, CandidateList candidates, ActivityStack log) {
        Theme.style(this, new Color(0xEDE9FE));
        JTextField choiceField = Theme.field();
        JButton join = Theme.button("Join Queue", Theme.PURPLE);
        JButton vote = Theme.button("Cast Vote (Front Voter Only)", Theme.TEAL);
        JButton ballot = Theme.button("Show Ballot", Theme.NAVY);
        JButton showQueue = Theme.button("Refresh Queue", Theme.ORANGE);
        JTextArea output = Theme.output(Theme.PURPLE);
        JLabel turn = Theme.label("Now voting: nobody in queue");

        voterSelector.setFont(Theme.PLAIN);
        voterSelector.setPreferredSize(new Dimension(250, 32));
        JPanel form = Theme.grid(4);
        form.add(Theme.label("Select registered voter:"));
        form.add(voterSelector);
        form.add(join);
        form.add(ballot);
        form.add(Theme.label("Candidate number:"));
        form.add(choiceField);
        form.add(turn);
        form.add(showQueue);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(vote, BorderLayout.SOUTH);

        VoterQueue line = new VoterQueue();
        refreshVoterChoices(voters);

        // Refresh the voter dropdown whenever this tab is opened, including after new registrations.
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent e) {
                refreshVoterChoices(voters);
                showTurn(turn, line);
            }
        });

        join.addActionListener(e -> {
            VoterData.Voter v = (VoterData.Voter) voterSelector.getSelectedItem();
            if (v == null) {
                output.setText("No registered voters available. Register a voter first.");
            } else if (v.hasVoted) {
                output.setText(v.name + " has already voted and cannot join the queue again.");
            } else if (v.inQueue) {
                output.setText(v.name + " is already in the queue.");
            } else {
                v.inQueue = true;
                line.enqueue(v);
                log.push(v.name + " (ID " + v.id + ") joined the voting queue");
                showTurn(turn, line);
                output.setText(v.name + " successfully joined the queue.\n\n" + line.show());
                refreshVoterChoices(voters);
            }
        });

        ballot.addActionListener(e -> output.setText(candidates.ballot()));
        showQueue.addActionListener(e -> {
            showTurn(turn, line);
            output.setText(line.show());
        });

        vote.addActionListener(e -> {
            VoterData.Voter v = line.peek();
            if (v == null) {
                output.setText("Queue is empty. No one is available to vote.");
                showTurn(turn, line);
                return;
            }
            try {
                int candidateNumber = Check.number(choiceField.getText(), "Candidate number", 1, 99);
                CandidateList.Candidate c = candidates.search(candidateNumber);
                if (c == null) {
                    output.setText("No such candidate. Please select a valid candidate number.\n\n" + candidates.ballot());
                    return; // Invalid candidate: do not remove the front voter.
                }

                // Only the voter at the FRONT of the queue can cast a vote.
                c.votes++;
                v.hasVoted = true;
                v.inQueue = false;
                line.dequeue();
                log.push("Voter " + v.id + " cast a vote"); // Candidate choice remains secret.
                choiceField.setText("");
                showTurn(turn, line);
                output.setText("VOTE RECORDED SUCCESSFULLY!\n\n"
                        + "Voter: " + v.name + " (ID: " + v.id + ")\n"
                        + "The voter has been removed from the front of the queue.\n\n"
                        + line.show());
                refreshVoterChoices(voters);
            } catch (InvalidInputException ex) {
                output.setText(ex.getMessage() + "\n\n" + candidates.ballot());
            }
        });
    }

    private void refreshVoterChoices(VoterData voters) {
        voterSelector.removeAllItems();
        for (VoterData.Voter v : voters.allVoters()) {
            if (!v.hasVoted && !v.inQueue) voterSelector.addItem(v);
        }
        if (voterSelector.getItemCount() == 0) voterSelector.setToolTipText("No eligible voters available");
        else voterSelector.setToolTipText("Choose a registered voter who has not voted or joined the queue");
    }

    private void showTurn(JLabel turn, VoterQueue line) {
        VoterData.Voter v = line.peek();
        turn.setText("Now voting: " + (v == null ? "nobody in queue" : v.name + " (ID " + v.id + ")"));
    }
}

// MEMBER 3: Linked list, linear search and selection sort
class CandidateList {
    static class Candidate {
        int number, votes;
        String name;
        Candidate next;
        Candidate(int number, String name) {
            this.number = number;
            this.name = name;
        }
    }

    private Candidate head;
    private int size = 0;

    public Candidate search(int number) {
        for (Candidate c = head; c != null; c = c.next) {
            if (c.number == number) return c;
        }
        return null;
    }

    public boolean add(int number, String name) {
        if (search(number) != null) return false;
        Candidate node = new Candidate(number, name);
        if (head == null) head = node;
        else {
            Candidate temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = node;
        }
        size++;
        return true;
    }

    public boolean remove(int number) {
        Candidate previous = null;
        for (Candidate c = head; c != null; c = c.next) {
            if (c.number == number) {
                if (previous == null) head = c.next;
                else previous.next = c.next;
                size--;
                return true;
            }
            previous = c;
        }
        return false;
    }

    public boolean votingStarted() {
        for (Candidate c = head; c != null; c = c.next) {
            if (c.votes > 0) return true;
        }
        return false;
    }

    public String ballot() {
        if (head == null) return "No candidates available.";
        StringBuilder text = new StringBuilder("BALLOT - CANDIDATES\n\n");
        for (Candidate c = head; c != null; c = c.next)
            text.append(c.number).append(". ").append(c.name).append('\n');
        return text.toString();
    }

    public String results() {
        if (!votingStarted()) return "No votes cast yet.";
        if (size == 0) return "No candidates available.";
        Candidate[] list = new Candidate[size];
        Candidate temp = head;
        for (int i = 0; i < size; i++) {
            list[i] = temp;
            temp = temp.next;
        }
        // Selection sort: highest vote count first.
        for (int i = 0; i < size - 1; i++) {
            int max = i;
            for (int j = i + 1; j < size; j++) {
                if (list[j].votes > list[max].votes) max = j;
            }
            Candidate swap = list[i];
            list[i] = list[max];
            list[max] = swap;
        }
        StringBuilder text = new StringBuilder("ELECTION RESULTS\n\n");
        for (Candidate c : list)
            text.append(c.name).append(" : ").append(c.votes).append(" votes\n");
        if (size > 1 && list[0].votes == list[1].votes) return text + "\nIt is a tie at the top!";
        return text + "\nLeading: " + list[0].name;
    }
}

// MEMBER 3: Stack of activities, newest on top
class ActivityStack {
    private static class Node {
        String text;
        Node next;
        Node(String text) { this.text = text; }
    }

    private Node top;

    public void push(String text) {
        Node node = new Node(text);
        node.next = top;
        top = node;
    }

    public String show() {
        if (top == null) return "No activity yet.";
        StringBuilder result = new StringBuilder("RECENT ACTIVITY (NEWEST FIRST)\n\n");
        for (Node n = top; n != null; n = n.next) result.append(n.text).append('\n');
        return result.toString();
    }
}

// MEMBER 3: Admin and results screen
class AdminPanel extends JPanel {
    private static final String PASSWORD = "admin123";
    private boolean unlocked = false;

    public AdminPanel(CandidateList candidates, ActivityStack log) {
        Theme.style(this, new Color(0xFFEDD5));
        JTextField numberField = Theme.field();
        JTextField nameField = Theme.field();
        JButton add = Theme.button("Add Candidate", Theme.ORANGE);
        JButton remove = Theme.button("Remove Candidate", Theme.RED);
        JButton results = Theme.button("Show Results", Theme.TEAL);
        JButton history = Theme.button("Activity Log", Theme.NAVY);
        JTextArea output = Theme.output(Theme.ORANGE);

        JPanel form = Theme.grid(4);
        form.add(Theme.label("Candidate number:"));
        form.add(numberField);
        form.add(Theme.label("Candidate name:"));
        form.add(nameField);
        form.add(add);
        form.add(remove);
        form.add(results);
        form.add(history);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        add.addActionListener(e -> {
            if (allowed()) change(true, candidates, log, numberField, nameField, output);
        });
        remove.addActionListener(e -> {
            if (allowed()) change(false, candidates, log, numberField, nameField, output);
        });
        results.addActionListener(e -> {
            if (allowed()) output.setText(candidates.results());
        });
        history.addActionListener(e -> {
            if (allowed()) output.setText(log.show());
        });

        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentHidden(java.awt.event.ComponentEvent e) {
                unlocked = false;
                output.setText("");
            }
        });
    }

    private boolean allowed() {
        if (unlocked) return true;
        JPasswordField pass = new JPasswordField(15);
        pass.addHierarchyListener(e -> {
            if (pass.isShowing()) SwingUtilities.invokeLater(pass::requestFocusInWindow);
        });
        int choice = JOptionPane.showConfirmDialog(this, pass, "Enter admin password",
                JOptionPane.OK_CANCEL_OPTION);
        if (choice != JOptionPane.OK_OPTION) return false;
        unlocked = PASSWORD.equals(new String(pass.getPassword()).trim());
        if (!unlocked) JOptionPane.showMessageDialog(this, "Wrong password.");
        return unlocked;
    }

    private void change(boolean adding, CandidateList candidates, ActivityStack log,
                        JTextField numberField, JTextField nameField, JTextArea output) {
        if (candidates.votingStarted()) {
            output.setText("Voting has started, the ballot is locked.");
            return;
        }
        try {
            int number = Check.number(numberField.getText(), "Candidate number", 1, 99);
            String name = adding ? Check.name(nameField.getText()) : "";
            boolean done = adding ? candidates.add(number, name) : candidates.remove(number);
            if (done) log.push((adding ? "Added" : "Removed") + " candidate " + number);
            output.setText((done ? "Done.\n" : adding ? "This number is already taken.\n" : "No candidate has this number.\n") + candidates.ballot());
            if (done) {
                numberField.setText("");
                nameField.setText("");
            }
        } catch (InvalidInputException ex) {
            output.setText(ex.getMessage());
        }
    }
}
