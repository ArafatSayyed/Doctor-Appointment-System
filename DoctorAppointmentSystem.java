import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.util.ArrayList;

public class DoctorAppointmentSystem extends JFrame
{

    private int tokenCounter = 1;

    class Appointment
    {
        int token;
        String doctor, specialization, patient;
        int age;
        LocalDate date;

        Appointment(int token, String doctor, String specialization,
                    String patient, int age, LocalDate date)
        {
            this.token = token;
            this.doctor = doctor;
            this.specialization = specialization;
            this.patient = patient;
            this.age = age;
            this.date = date;
        }
    }

    ArrayList<Appointment> appointments = new ArrayList<>();
    DefaultTableModel tableModel;

    public DoctorAppointmentSystem()
    {
        try
        {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception ignored) {}
        setTitle("Doctor Appointment Management System");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Doctor Appointment Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Token No", "Doctor", "Specialization", "Patient", "Age", "Date"}, 0
        );
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(2, 6, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Add Appointment"));

        JTextField doctorField = new JTextField();
        JTextField specField = new JTextField();
        JTextField patientField = new JTextField();
        JTextField ageField = new JTextField();

        JTextField dateField = new JTextField("YYYY-MM-DD");

        dateField.addFocusListener(new FocusAdapter()
        {
            @Override
            public void focusGained(FocusEvent e)
            {
                if (dateField.getText().equals("YYYY-MM-DD"))
                {
                    dateField.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e)
            {
                if (dateField.getText().trim().isEmpty())
                {
                    dateField.setText("YYYY-MM-DD");
                }
            }
        });

        JButton addBtn = new JButton("Add Appointment");
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        form.add(new JLabel("Doctor"));
        form.add(new JLabel("Specialization"));
        form.add(new JLabel("Patient"));
        form.add(new JLabel("Age"));
        form.add(new JLabel("Date"));
        form.add(new JLabel(""));

        form.add(doctorField);
        form.add(specField);
        form.add(patientField);
        form.add(ageField);
        form.add(dateField);
        form.add(addBtn);

        add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e ->
        {
            try
            {
                String doctor = doctorField.getText().trim();
                String spec = specField.getText().trim();
                String patient = patientField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String dateText = dateField.getText().trim();

                if (doctor.isEmpty() || spec.isEmpty() || patient.isEmpty()
                        || dateText.equals("YYYY-MM-DD"))
                {
                    throw new Exception();
                }

                LocalDate date = LocalDate.parse(dateText);

                Appointment ap = new Appointment(
                        tokenCounter++, doctor, spec, patient, age, date
                );
                appointments.add(ap);

                tableModel.addRow(new Object[]{
                        ap.token, ap.doctor, ap.specialization,
                        ap.patient, ap.age, ap.date
                });

                doctorField.setText("");
                specField.setText("");
                patientField.setText("");
                ageField.setText("");
                dateField.setText("YYYY-MM-DD");

            } catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                        "Invalid Input!\nDate format: YYYY-MM-DD",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public static void main(String[] args)
    {
        new DoctorAppointmentSystem().setVisible(true);
    }
}
