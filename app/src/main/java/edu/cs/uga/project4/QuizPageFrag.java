package edu.cs.uga.project4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class QuizPageFrag extends Fragment {

    public  QuizPageFrag() {
        // Required empty public constructor
    }

    public static QuizPageFrag newInstance() {
        QuizPageFrag fragment = new QuizPageFrag();
        return fragment;
    }

    @Override
    public void onCreate( Bundle savedInstanceState ) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState ) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_question, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState ) {
        super.onViewCreated( view, savedInstanceState );


        View questionView = getView().findViewById(R.id.text_question);

    }

        public void finishQuiz(int questionNum) {
        if (questionNum>6 ) {
            System.out.println("quiz done");

        }
        }
}
