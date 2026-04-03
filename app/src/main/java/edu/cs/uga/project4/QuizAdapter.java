package edu.cs.uga.project4;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class QuizAdapter extends FragmentStateAdapter {


    public QuizAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }

    @Override
    public Fragment createFragment(int qNum) {
        QuestionPageFrag fragment = new QuestionPageFrag();
        fragment.setqNum(qNum);
        return fragment;
    }


    @Override
    public int getItemCount() {
        return 6;
    }
}
