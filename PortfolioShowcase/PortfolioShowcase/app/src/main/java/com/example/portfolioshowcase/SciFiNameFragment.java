package com.example.portfolioshowcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.example.portfolioshowcase.databinding.FragmentSciFiNameBinding;

public class SciFiNameFragment extends Fragment {
    private FragmentSciFiNameBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSciFiNameBinding.inflate(inflater, container, false);
        binding.generate.setOnClickListener(v -> makeName());
        return binding.getRoot();
    }
    private void makeName() {
        String first = binding.first.getText().toString().trim();
        String last = binding.last.getText().toString().trim();
        String planet = binding.planet.getText().toString().trim();
        if (first.length() < 2 || last.length() < 2 || planet.isEmpty()) {
            binding.result.setText("Enter at least two letters for each name and a planet.");
        } else {
            // Combine the first two letters of each name.
            String name = first.substring(0, 2) + last.substring(0, 2);
            binding.result.setText("Captain " + name + " of " + planet);
        }
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
