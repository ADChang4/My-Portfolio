package com.example.portfolioshowcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.example.portfolioshowcase.databinding.FragmentGuessNumberBinding;
import android.content.Context;
import android.content.SharedPreferences;
public class GuessNumberFragment extends Fragment {
    private FragmentGuessNumberBinding binding;
    private int secret, strikes, score, highScore;
    private SharedPreferences preferences;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGuessNumberBinding.inflate(inflater, container, false);
        preferences = requireContext().getSharedPreferences("scores", Context.MODE_PRIVATE);
        highScore = preferences.getInt("highScore", 0);
        score = 0;
        startRound();
        binding.submit.setOnClickListener(v -> checkGuess());
        binding.newGame.setOnClickListener(v -> {
            score = 0;
            startRound();
        });
        return binding.getRoot();
    }
    private void startRound() {
        secret = (int)(Math.random() * 100) + 1;
        strikes = 10;
        binding.submit.setEnabled(true);
        binding.guess.setText("");
        binding.feedback.setText("Make a guess!");
        binding.resultImage.setVisibility(View.GONE);
        updateLabels();
    }

    private void checkGuess() {
        String input = binding.guess.getText().toString().trim();
        int guess;
        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            binding.feedback.setText("Enter a number from 1 to 100.");
            return;
        }
        if (guess < 1 || guess > 100) {
            binding.feedback.setText("Enter a number from 1 to 100.");
            return;
        }
        binding.resultImage.setVisibility(View.GONE);
        if (guess == secret) {
            // Correct guesses do not cost a strike.
            score = 50 + 5 * strikes;
            if (score > highScore) {
                highScore = score;
                preferences.edit().putInt("highScore", highScore).apply();
            }
            startRound();
            binding.feedback.setText("You got it! Round score: " + score + ". New round started!");
            binding.resultImage.setImageResource(R.drawable.win_art);
            binding.resultImage.setContentDescription("You won");
            binding.resultImage.setVisibility(View.VISIBLE);
        } else {
            strikes--;
            if (guess > secret) {
                binding.feedback.setText("Too high!");
            } else {
                binding.feedback.setText("Too low!");
            }
            if (strikes == 0) {
                binding.feedback.setText(binding.feedback.getText() + " Game Over! The number was " + secret);
                binding.submit.setEnabled(false);
                binding.resultImage.setImageResource(R.drawable.lose_art);
                binding.resultImage.setContentDescription("Game over");
                binding.resultImage.setVisibility(View.VISIBLE);
            }
        }
        binding.guess.setText("");
        updateLabels();
    }

    private void updateLabels() {
        binding.strikes.setText("Strikes: " + strikes);
        binding.score.setText("Score: " + score);
        binding.highScore.setText("High score: " + highScore);
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
