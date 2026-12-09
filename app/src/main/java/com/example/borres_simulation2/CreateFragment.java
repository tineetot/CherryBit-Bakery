package com.example.borres_simulation2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // Alert or message that appears after clicking
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Log;
import android.widget.ImageView;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    private final int[] spongeImages = {R.drawable.sponge_vanilla, R.drawable.sponge_berry, R.drawable.sponge_choco};
    private final int[] frostImages = {R.drawable.frost_cream, R.drawable.frost_berry, R.drawable.frost_choco};
    private final int[] toppingImages = {R.drawable.top_cherry, R.drawable.top_stars, 0}; // 0 = no topping

    public CreateFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment CreateFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static CreateFragment newInstance(String param1, String param2) {
        CreateFragment fragment = new CreateFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_create, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Explicit Intent
        Button button1 = view.findViewById(R.id.explicitBtn);
        EditText edtText = view.findViewById(R.id.cakeName);
        button1.setOnClickListener(v -> {
            String txtField = edtText.getText().toString();
            Intent intent = new Intent(requireContext(), CakePreview.class);
            intent.putExtra("value", txtField);
            startActivity(intent);
        });

        ImageView imgSponge = view.findViewById(R.id.imgSponge);
        ImageView imgFrost = view.findViewById(R.id.imgFrost);
        ImageView imgTop = view.findViewById(R.id.imgTop);

        Button[] spongeBtns = {view.findViewById(R.id.button2), view.findViewById(R.id.button8), view.findViewById(R.id.button9)};
        for (int i = 0; i < spongeBtns.length; i++) {
            final int index = i;
            spongeBtns[i].setOnClickListener(v -> {
                choose(spongeBtns, index);
                showLayer(imgSponge, spongeImages[index]);
                Log.d("CreateFragment", "Sponge picked: " + index);
            });
        }

        // Frosting
        Button[] frostBtns = {view.findViewById(R.id.button10), view.findViewById(R.id.button11), view.findViewById(R.id.button12)};
        for (int i = 0; i < frostBtns.length; i++) {
            final int index = i;
            frostBtns[i].setOnClickListener(v -> {
                choose(frostBtns, index);
                showLayer(imgFrost, frostImages[index]);
                Log.d("CreateFragment", "Frosting picked: " + index);
            });
        }
        choose(frostBtns, 0);

        // Topping
        Button[] toppingBtns = {view.findViewById(R.id.button13), view.findViewById(R.id.button14), view.findViewById(R.id.button15)};
        for (int i = 0; i < toppingBtns.length; i++) {
            final int index = i;
            toppingBtns[i].setOnClickListener(v -> {
                choose(toppingBtns, index);
                showLayer(imgTop, toppingImages[index]);
                Log.d("CreateFragment", "Topping picked: " + index);
            });
        }

        choose(toppingBtns, 0);
        choose(spongeBtns, 0);

        // Implicit Intent
        Button button2 = view.findViewById(R.id.implicitBtn);
        button2.setOnClickListener(v -> {
            Intent openWeb = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/search?q=cherry+cake+recipe")
            );
            Toast.makeText(requireContext(), "Cherry Cake Recipe link opened!", Toast.LENGTH_SHORT).show();
            startActivity(openWeb);
        });
    }
    private void choose(Button[] group, int picked) {
        for (int i = 0; i < group.length; i++) {
            int color = (i == picked) ? Color.parseColor("#FFD6DF") : Color.WHITE;
            group[i].setBackgroundTintList(ColorStateList.valueOf(color));
        }
    }

    private void showLayer(ImageView layer, int imageId) {
        if (imageId == 0) layer.setImageDrawable(null);
        else layer.setImageResource(imageId);
    }
}