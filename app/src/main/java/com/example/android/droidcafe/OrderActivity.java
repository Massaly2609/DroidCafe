/*
 * Copyright (C) 2016 Google Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.android.droidcafe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

/**
 * Écran de commande : affiche la commande reçue de MainActivity, le formulaire
 * (nom, adresse, téléphone, note) et le choix du mode de livraison.
 */
public class OrderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        // Récupère la commande transmise par MainActivity et l'affiche
        Intent intent = getIntent();
        String message = intent.getStringExtra(MainActivity.EXTRA_MESSAGE);
        TextView textView = findViewById(R.id.order_textview);
        textView.setText(message);
    }

    /**
     * Affiche un message court à l'écran.
     */
    public void displayToast(String message) {
        Toast.makeText(getApplicationContext(), message,
                Toast.LENGTH_SHORT).show();
    }

    /**
     * Appelée au clic sur un bouton radio : affiche le mode de livraison choisi.
     * Depuis AGP 8, les identifiants R.id ne sont plus des constantes :
     * on utilise if / else if au lieu d'un switch.
     */
    public void onRadioButtonClicked(View view) {
        boolean checked = ((RadioButton) view).isChecked();
        int id = view.getId();
        if (id == R.id.sameday) {
            if (checked) {
                displayToast(getString(R.string.same_day_messenger_service));
            }
        } else if (id == R.id.nextday) {
            if (checked) {
                displayToast(getString(R.string.next_day_ground_delivery));
            }
        } else if (id == R.id.pickup) {
            if (checked) {
                displayToast(getString(R.string.pick_up));
            }
        }
    }

    /**
     * Gestionnaire de clic du bouton Date : affiche le sélecteur de date.
     */
    public void showDatePicker(View view) {
        // Crée le Fragment du sélecteur et l'affiche via le FragmentManager
        DialogFragment newFragment = new DatePickerFragment();
        newFragment.show(getSupportFragmentManager(), getString(R.string.datepicker));
    }

    /**
     * Reçoit la date choisie (appelée par DatePickerFragment) et l'affiche dans un Toast.
     */
    public void processDatePickerResult(int year, int month, int day) {
        String month_string = Integer.toString(month + 1);   // +1 : janvier vaut 0
        String day_string = Integer.toString(day);
        String year_string = Integer.toString(year);
        String dateMessage = (month_string +
                "/" + day_string + "/" + year_string);

        Toast.makeText(this, getString(R.string.date) + dateMessage,
                Toast.LENGTH_SHORT).show();
    }
}
