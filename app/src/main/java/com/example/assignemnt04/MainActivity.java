package com.example.assignemnt04;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity  {
    double firstNumber = 0;
    String operator = "";
    Button button_1, button_2, button_3, button_4, button_5, button_6, button_7, button_8, button_9, button_0;
    Button button_c, button_open_bracket, button_close_bracket, button_divide, button_add, button_sub, button_equal;
    Button button_dot, button_ac, button_multiply;
    TextView textview_1,  edit_text1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        textview_1 = findViewById(R.id.textview_1);

        button_0 = findViewById(R.id.button_0);
        button_0 = findViewById(R.id.button_0);
        button_1 = findViewById(R.id.button_1);
        button_2 = findViewById(R.id.button_2);
        button_3 = findViewById(R.id.button_3);
        button_4 = findViewById(R.id.button_4);
        button_5 = findViewById(R.id.button_5);
        button_6 = findViewById(R.id.button_6);
        button_7 = findViewById(R.id.button_7);
        button_8 = findViewById(R.id.button_8);
        button_9 = findViewById(R.id.button_9);
        button_sub = findViewById(R.id.button_sub);
        button_add = findViewById(R.id.button_add);
        button_divide = findViewById(R.id.button_divide);
        button_multiply = findViewById(R.id.button_multiply);
        button_ac = findViewById(R.id.button_ac);
        button_dot = findViewById(R.id.button_dot);
        button_equal = findViewById(R.id.button_equal);
        button_open_bracket = findViewById(R.id.button_open_bracket);
        button_close_bracket = findViewById(R.id.button_close_bracket);
        button_c = findViewById(R.id.button_c);

        buttonclick(button_0);
        buttonclick(button_1);
        buttonclick(button_2);
        buttonclick(button_3);
        buttonclick(button_4);
        buttonclick(button_5);
        buttonclick(button_6);
        buttonclick(button_7);
        buttonclick(button_8);
        buttonclick(button_9);
        buttonclick(button_sub);
        buttonclick(button_ac);
        buttonclick(button_add);
        buttonclick(button_c);
        buttonclick(button_open_bracket);
        buttonclick(button_close_bracket);
        buttonclick(button_divide);
        buttonclick(button_multiply);
        buttonclick(button_equal);
        buttonclick(button_dot);
    }

    void buttonclick(Button id) {

        id.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String buttontext = id.getText().toString();
                String store = textview_1.getText().toString();

                if (buttontext.equals("Ac")) {
                    textview_1.setText("");
                    return;
                }

                if (buttontext.equals("C")) {

                    if (!store.isEmpty()) {
                        String store2 = store.substring(0, store.length() - 1);
                        textview_1.setText(store2);
                    }

                    return;
                }

                if (id == button_add) {
                    store = textview_1.getText().toString();

                    if (!store.isEmpty()) {
                        firstNumber = Double.parseDouble(store);
                        operator = "+";
                        textview_1.setText("");
                    }

                    return;
                }

                if (id == button_sub) {

                    store = textview_1.getText().toString();

                    if (!store.isEmpty()) {
                        firstNumber = Double.parseDouble(store);
                        operator = "-";
                        textview_1.setText("");
                    }

                    return;
                }

                if (id == button_multiply) {

                    store = textview_1.getText().toString();

                    if (!store.isEmpty()) {
                        firstNumber = Double.parseDouble(store);
                        operator = "*";
                        textview_1.setText("");
                    }

                    return;
                }

                if (id == button_divide) {

                    store = textview_1.getText().toString();

                    if (!store.isEmpty()) {
                        firstNumber = Double.parseDouble(store);
                        operator = "/";
                        textview_1.setText("");
                    }

                    return;
                }

                if (id == button_equal) {

                    store = textview_1.getText().toString();

                    if (!store.isEmpty()) {

                        double secondNumber = Double.parseDouble(store);

                        if (operator.equals("+")) {
                            double result = firstNumber + secondNumber;
                            textview_1.setText(String.valueOf(result));
                        }


                        if (operator.equals("-")) {
                            double result = firstNumber - secondNumber;
                            textview_1.setText(String.valueOf(result));
                        }

                        if (operator.equals("*")) {
                            double result = firstNumber * secondNumber;
                            textview_1.setText(String.valueOf(result));
                        }

                        if (operator.equals("/")) {
                            double result = firstNumber / secondNumber;
                            textview_1.setText(String.valueOf(result));
                        }
                    }
                    return;
                }
                store = store + buttontext;
                textview_1.setText(store);
            }
        });

    }}