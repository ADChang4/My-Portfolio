package com.example.portfolioshowcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.example.portfolioshowcase.databinding.FragmentMadLibsBinding;

public class MadLibsFragment extends Fragment {
    private FragmentMadLibsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMadLibsBinding.inflate(inflater, container, false);
        binding.generate.setOnClickListener(v -> makeStory());
        return binding.getRoot();
    }
    private void makeStory() {
        String person = binding.person.getText().toString().trim();
        String adjective = binding.adjective.getText().toString().trim();
        String animal = binding.animal.getText().toString().trim();
        String place = binding.place.getText().toString().trim();
        String verb = binding.verb.getText().toString().trim();
        // Make sure every word was entered.
        if (person.isEmpty() || adjective.isEmpty() || animal.isEmpty() || place.isEmpty() || verb.isEmpty()) {
            binding.result.setText("Please fill in every box.");
        } else {
            binding.result.setText("One day, " + person + " went to " + place + " and found a " + adjective + " " + animal + ". They decided to " + verb + " together until sunset.");
        }
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
