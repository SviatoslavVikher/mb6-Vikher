package com.example.android.droidcafeinput;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import android.app.AlertDialog;
import android.view.View;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_MESSAGE = "com.example.android.droidcafeinput.extra.MESSAGE";
    private String mOrderMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_order) {
            Intent intent = new Intent(this, OrderActivity.class);
            intent.putExtra(EXTRA_MESSAGE, mOrderMessage);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_status) {
            displayToast("Статус замовлення");
            return true;
        } else if (id == R.id.action_favorites) {
            displayToast("Вибране");
            return true;
        } else if (id == R.id.action_contact) {
            displayToast("Контакти");
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void displayToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // Методи для вибору замовлення
    public void showDonutOrder(View view) {
        mOrderMessage = "Ви замовили пончик";
        displayToast(mOrderMessage);
    }

    public void showIceCreamOrder(View view) {
        mOrderMessage = "Ви замовили морозиво";
        displayToast(mOrderMessage);
    }

    public void showFroyoOrder(View view) {
        mOrderMessage = "Ви замовили фруктовий йогурт";
        displayToast(mOrderMessage);
    }

    // Метод для показу AlertDialog
    public void onClickShowAlert(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Сповіщення")
                .setMessage("Ви впевнені, що хочете продовжити?")
                .setPositiveButton("OK", (dialog, which) ->
                        Toast.makeText(this, "Натиснуто OK", Toast.LENGTH_SHORT).show()
                )
                .setNegativeButton("Скасувати", (dialog, which) ->
                        Toast.makeText(this, "Натиснуто Скасувати", Toast.LENGTH_SHORT).show()
                )
                .show();
    }

    // Дата-пікер
    public void showDatePicker(View view) {
        DialogFragment newFragment = new DatePickerFragment();
        newFragment.show(getSupportFragmentManager(), "datePicker");
    }

    public void processDatePickerResult(int year, int month, int day) {
        String dateMessage = (month + 1) + "/" + day + "/" + year;
        Toast.makeText(this, "Вибрана дата: " + dateMessage, Toast.LENGTH_SHORT).show();
    }
} // закриваємо клас MainActivity

