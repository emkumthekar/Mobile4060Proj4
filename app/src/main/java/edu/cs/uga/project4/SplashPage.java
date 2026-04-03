package edu.cs.uga.project4;

import static android.app.PendingIntent.getActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class SplashPage extends Fragment {

    public SplashPage() {
    }//splash

    public static SplashPage newInstance() {
        SplashPage splashFrag = new SplashPage();
        return splashFrag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState ) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.splash_frag, container, false);
        return view;

    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState ) {
        super.onViewCreated( view, savedInstanceState );
        Button startQuiz = view.findViewById(R.id.startQuiz);
        Button resButton = view.findViewById(R.id.resButton);

        startQuiz.setOnClickListener(v -> {
            Fragment quizFrag = new QuizPageFrag();
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mainFrag, quizFrag)
                    .addToBackStack(null)
                    .commit();
        });

        resButton.setOnClickListener(v -> {
            Fragment resFrag = new AllResultsPage();
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mainFrag, resFrag)
                    .addToBackStack(null)
                    .commit();
        });


    }



}

