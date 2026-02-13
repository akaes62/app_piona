package com.app.piona;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.util.Scanner;

public class JsonReader extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- LAYOUT SEDERHANA: LinearLayout + ListView ---
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 30, 20, 20);

        TextView tvHeader = new TextView(this);
        tvHeader.setText("📚 POHON MATERI CATUR U10");
        tvHeader.setTextSize(22);
        tvHeader.setTextColor(0xFFFFFFFF); // putih
        tvHeader.setPadding(0, 20, 0, 30);
        layout.addView(tvHeader);

        ListView listView = new ListView(this);
        listView.setBackgroundColor(0xFF2C3E50); // biru tua
        listView.setDivider(null);
        listView.setDividerHeight(0);
        layout.addView(listView);

        setContentView(layout);
        // ------------------------------------------------

        // --- BACA FILE JSON DARI assets ---
        try {
            InputStream is = getAssets().open("mate.json");
            Scanner scanner = new Scanner(is).useDelimiter("\\A");
            String jsonString = scanner.hasNext() ? scanner.next() : "";

            JSONObject root = new JSONObject(jsonString);
            JSONArray modules = root.getJSONArray("modules");

            // Simpan data ke array
            String[] titles = new String[modules.length()];
            String[] htmlFiles = new String[modules.length()];
            String[] icons = new String[modules.length()];
            String[] descriptions = new String[modules.length()];

            for (int i = 0; i < modules.length(); i++) {
                JSONObject mod = modules.getJSONObject(i);
                icons[i] = mod.getString("icon");
                titles[i] = mod.getString("title");
                htmlFiles[i] = mod.getString("file");
                descriptions[i] = mod.optString("desc", "");
            }

            // --- ADAPTER KUSTOM (biar ada icon + deskripsi) ---
            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, 
                android.R.layout.simple_list_item_2, 
                android.R.id.text1, 
                titles) {

                @Override
                public View getView(int position, View convertView, ViewGroup parent) {
                    View view = super.getView(position, convertView, parent);
                    TextView text1 = view.findViewById(android.R.id.text1);
                    TextView text2 = view.findViewById(android.R.id.text2);

                    text1.setText(icons[position] + "  " + titles[position]);
                    text1.setTextSize(18);
                    text1.setTextColor(0xFFFFFFFF);

                    text2.setText(descriptions[position]);
                    text2.setTextSize(14);
                    text2.setTextColor(0xFFCCCCCC);

                    view.setPadding(20, 20, 20, 20);
                    view.setBackgroundResource(android.R.drawable.list_selector_background);
                    return view;
                }
            };

            listView.setAdapter(adapter);

            // --- SAAT ITEM DIKLIK, BUKA WEBVIEW DENGAN HTML TERKAIT ---
            listView.setOnItemClickListener((parent, view, position, id) -> {
                Intent intent = new Intent(JsonReader.this, WebViewActivity.class);
                intent.putExtra("htmlFile", htmlFiles[position]); // kirim nama file
                startActivity(intent);
            });

        } catch (Exception e) {
            e.printStackTrace();
            // Tampilkan error di ListView
            String[] error = {"Gagal load JSON: " + e.getMessage()};
            ArrayAdapter<String> errAdapter = new ArrayAdapter<>(this, 
                android.R.layout.simple_list_item_1, error);
            listView.setAdapter(errAdapter);
        }
    }
}