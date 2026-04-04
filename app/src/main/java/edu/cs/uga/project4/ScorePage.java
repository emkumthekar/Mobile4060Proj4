package edu.cs.uga.project4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class ScorePage extends Fragment {

    public  ScorePage() {


    }

    public static ScorePage newInstace(){
       return new ScorePage();

    }//

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState ) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.scorepage_frag, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState ) {
        super.onViewCreated( view, savedInstanceState );

        Button resButton2 = view.findViewById(R.id.resButton2);
        resButton2.setOnClickListener(v -> {
            Fragment resFrag = new AllResultsPage();
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.mainFrag, resFrag)
                    .addToBackStack(null)
                    .commit();
        });

        TextView scoreText = getView().findViewById(R.id.scoreText);
        scoreText.setText("Your score is");

    }


}
