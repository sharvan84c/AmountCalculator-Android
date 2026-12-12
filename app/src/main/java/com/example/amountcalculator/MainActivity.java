
package com.example.amountcalculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 40, 28, 28);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("Amount Calculator");
        title.setTextSize(26);
        title.setTypeface(null, Typeface.BOLD);
        layout.addView(title);

        EditText amountInput = new EditText(this);
        amountInput.setHint("Enter Amount (₹)");
        amountInput.setInputType(8194);
        layout.addView(amountInput);

        Button calculate = new Button(this);
        calculate.setText("Calculate");
        layout.addView(calculate);

        TextView result = new TextView(this);
        result.setTextSize(23);
        result.setPadding(0, 25, 0, 0);
        layout.addView(result);

        calculate.setOnClickListener(v -> {
            String value = amountInput.getText().toString().trim();

            if (value.isEmpty()) {
                amountInput.setError("Please enter amount");
                return;
            }

            try {
                double amount = Double.parseDouble(value);

                if (!Double.isFinite(amount) || amount < 0) {
                    amountInput.setError("Enter a valid amount");
                    return;
                }

                double total = Math.round(amount * 1.0155 * 100.0) / 100.0;

                DecimalFormat df = new DecimalFormat(
                    "0.00",
                    DecimalFormatSymbols.getInstance(Locale.US)
                );

                result.setText("Final Amount: ₹" + df.format(total));

            } catch (NumberFormatException e) {
                amountInput.setError("Enter a valid number");
            }
        });

        setContentView(layout);
    }
}
