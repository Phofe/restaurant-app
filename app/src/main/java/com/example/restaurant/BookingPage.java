package com.example.restaurant;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class BookingPage extends AppCompatActivity implements View.OnClickListener {

    private SeekBar seekBar;
    private TextView textView;
    private Button button;
    private Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_page);
        initializeVariables();

        addListenerOnSpinnerItemSelection();

        textView.setText(Integer.toString(seekBar.getProgress()));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progress = 0;

            @Override
            public void onProgressChanged(SeekBar seekBar, int progressValue, boolean fromUser) {
                progress = progressValue;
                Toast.makeText(getApplicationContext(), "Sélection du nombre de sièges", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                Toast.makeText(getApplicationContext(), "Barre de recherche de suivi démarrée", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                textView.setText(Integer.toString(progress));
                Toast.makeText(getApplicationContext(), "Barre de recherche de suivi arrêtée", Toast.LENGTH_SHORT).show();
            }
        });

        button.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.book_button) {
            EditText personName = (EditText) findViewById(R.id.person_name);
            String name = personName.getText().toString();
            String time = String.valueOf(spinner.getSelectedItem());
            String seatCount = textView.getText().toString();
            alertDialog(name, time, seatCount);

        }

    }

    public void addListenerOnSpinnerItemSelection() {
        spinner = (Spinner) findViewById(R.id.input_time);
        spinner.setOnItemSelectedListener(new CustomOnItemSelectedListener());
    }

    private void alertDialog(String name, String time, String seatCount) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(name + ", ceci est pour confirmer que vous avez effectué une réservation à " + time + " pour une table pour " + seatCount + ".");
        dialog.setTitle("Booking Details");
        dialog.setPositiveButton("CONFIRMER", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(), "Réservation confirmée", Toast.LENGTH_LONG).show();
                sendEmail(name, time, seatCount);  // Call the sendEmail method here
            }
        });
        dialog.setNegativeButton("ANNULER", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(), "Réservation annulée", Toast.LENGTH_LONG).show();
            }
        });
        AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }

    private void sendEmail(String name, String time, String seatCount) {
        String subject = "Confirmation de réservation de table";
        String message = name + ",\n\nVotre réservation est confirmée.\nDétails de la réservation:\n" +
                "Heure: " + time + "\nNombre de sièges: " + seatCount + "\n\nMerci pour votre réservation !";

        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("text/plain");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"dossouyovogaitan6@gmail.com"}); // Replace with your restaurant's email
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, message);

        try {
            startActivity(Intent.createChooser(emailIntent, "Envoyer l'email de réservation..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(BookingPage.this, "Aucune application de messagerie installée.", Toast.LENGTH_SHORT).show();
        }
    }

    private void initializeVariables() {
        seekBar = (SeekBar) findViewById(R.id.seatcount_bar);
        textView = (TextView) findViewById(R.id.seatcount);
        button = (Button) findViewById(R.id.book_button);
    }
}
