package com.example.myc;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    // workings = "2+2"
// results = "4"
// 2/2 = eval = 1
// ^ - operator
// 2^3 XoR op
// ^ - Math.pow
// 2^3 = Math.pow(2,3) = 8
// "2+2-4"
// 01234
    /*
     * 1. Convert 2^3 to Math.pow(2, 3)
     * 1.a. 2+3-4^2*2 => 2+3-Math.pow(4, 2)*2
     * 2. Evaluate
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private void checkforPowerof() {
        // "2+3^2-2^6" - 3,7
        ArrayList<Integer> indexOfPowers = new ArrayList<>(); //3,7
        for (int i = 0; i < workings.length(); i++) {
            if (workings.charAt(i) == '^') {
                indexOfPowers.add(i);
            }
        }
         formula = workings;
         tempFormula = workings;
         for (int i=0; i<indexOfPowers.length(); i++){
            changeFormula(indexOfPowers.get(i));//3, 7
        }
             formula = tempFormula;

    }
    private void changeFormula(int index) {
        String numberLeft = "";
        String numberRight = "";
        //Left
        for (int i = index - 1; i >= 0; i--) {
            if (isNumeric(workings.charAt(i))) {
            // "1" + "2" = "12"
            // "2" + "1" = "21"
                numberLeft = workings.charAt(i) + numberLeft; //23
            } else
                break;
        }
        String original = numberLeft + "^" + numberRight;
        String changed = "Math.pow("+numberLeft+","+numberRight+')';
        tempFormula = tempFormula.replace(original, changed);
    }

}