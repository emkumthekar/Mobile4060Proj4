package edu.cs.uga.project4;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AllResultsPage extends Fragment {
    private RecyclerView recyclerView;

    private AllResultsAdapter recyclerAdapter;
    private List<AllResults> resultList;
   // private SearchFragmentMenuProvider searchFragmentMenuProvider;
    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        recyclerView = view.findViewById(R.id.recVeiw);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(layoutManager);

        recyclerAdapter = new AllResultsAdapter(getContext(), resultList);
        recyclerView.setAdapter( recyclerAdapter );

        // Once we have the RecyclerAdapter, provide it to our MenuProvider
        // We will be filtering JobLeads on the RecyclerAdapter while searching in it.
        //searchFragmentMenuProvider.setRecyclerAdapter( recyclerAdapter );
// create the RecyclerAdapter and set it for the RecyclerView
    }
}