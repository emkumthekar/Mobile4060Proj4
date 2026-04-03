package edu.cs.uga.project4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

public class QuizPageFrag extends Fragment {
private ViewPager2 viewPager;

    public  QuizPageFrag() {
        // Required empty public constructor
    }

    public static QuizPageFrag newInstance() {
        QuizPageFrag quizPageFrag = new QuizPageFrag();
        return quizPageFrag;
    }

    @Override
    public void onCreate( Bundle savedInstanceState ) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState ) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.quiz_frag, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState ) {
        super.onViewCreated( view, savedInstanceState );


        viewPager = view.findViewById(R.id.viewPager);
        QuizAdapter quizAdapter = new QuizAdapter(this);
        viewPager.setAdapter(quizAdapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int qNum){
                System.out.print("QNUM  " + qNum);
                if (qNum==5 ) {
           System.out.println("quiz done");

                    Fragment scoreFrag = new ScorePage();
                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.mainFrag, scoreFrag)
                            .addToBackStack(null)
                            .commit();

            }
        }
    });

//        public void finishQuiz(int questionNum) {
//
//
//        }
        }
}
