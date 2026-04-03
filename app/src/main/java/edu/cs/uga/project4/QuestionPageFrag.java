package edu.cs.uga.project4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class QuestionPageFrag extends Fragment {

    private int qNum =0;

    public QuestionPageFrag() {

    }

    public void setqNum(int qNum){

        this.qNum = qNum;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState ) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.question_frag, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState ) {
        //super.onViewCreated( view, savedInstanceState );
        TextView qText = view.findViewById(R.id.qText);

        switch (qNum) {
            case 0:
                qText.setText("Question 1: ");
                break;
            case 1:
                qText.setText("Question 2: ");
                break;
            case 2:
                qText.setText("Question 3: ");
                break;
            case 3:
                qText.setText("Question 4: ");
                break;
            case 4:
                qText.setText("Question 5: ");
                break;
            case 5:
                qText.setText("Question 6: ");
                break;
        }

    }
    }


